package com.example.garicare.data

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.garicare.models.Service
import com.example.garicare.navigation.ROUTE_DASHBOARD_B
import com.google.firebase.database.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class ServiceViewModel : ViewModel() {

    private val _services = mutableStateListOf<Service>()
    val services: List<Service> = _services

    private val ref: DatabaseReference =
        FirebaseDatabase.getInstance().getReference("Services")

    init {
        // Automatically fetch services when ViewModel is created
        fetchServices()
    }

    // Save a new service
    fun saveService(
        dateOfService: String,
        serviceType: String,
        mileage: String,
        engineWork: String,
        brakeWork: String,
        suspension: String,
        tyres: String,
        electrical: String,
        notes: String,
        nextServiceDate: String,
        nextServiceReason: String,
        mechanic: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val newRef = ref.push()
                val serviceData = Service(
                    id = newRef.key ?: "",
                    dateOfService = dateOfService,
                    serviceType = serviceType,
                    mileage = mileage,
                    engineWork = engineWork,
                    brakeWork = brakeWork,
                    suspension = suspension,
                    tyres = tyres,
                    electrical = electrical,
                    notes = notes,
                    nextServiceDate = nextServiceDate,
                    nextServiceReason = nextServiceReason,
                    mechanic = mechanic
                )
                newRef.setValue(serviceData).await()

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Service saved successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_DASHBOARD_B)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Service not saved: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    // Fetch all services (Realtime listener)
    private fun fetchServices() {
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                _services.clear()
                for (child in snapshot.children) {
                    val service = child.getValue(Service::class.java)
                    service?.let {
                        it.id = child.key ?: ""
                        _services.add(it)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Debugging feedback
                println("❌ Firebase fetch failed: ${error.message}")
            }
        })
    }

    // Delete service
    fun deleteService(serviceId: String, context: Context) {
        ref.child(serviceId).removeValue().addOnSuccessListener {
            _services.removeAll { it.id == serviceId }
            Toast.makeText(context, "Service deleted successfully", Toast.LENGTH_SHORT).show()
        }.addOnFailureListener {
            Toast.makeText(context, "Service not deleted: ${it.message}", Toast.LENGTH_LONG).show()
        }
    }

    // Update service
    fun updateService(
        serviceId: String,
        dateOfService: String,
        serviceType: String,
        mileage: String,
        engineWork: String,
        brakeWork: String,
        suspension: String,
        tyres: String,
        electrical: String,
        notes: String,
        nextServiceDate: String,
        nextServiceReason: String,
        mechanic: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val updatedService = Service(
                    id = serviceId,
                    dateOfService = dateOfService,
                    serviceType = serviceType,
                    mileage = mileage,
                    engineWork = engineWork,
                    brakeWork = brakeWork,
                    suspension = suspension,
                    tyres = tyres,
                    electrical = electrical,
                    notes = notes,
                    nextServiceDate = nextServiceDate,
                    nextServiceReason = nextServiceReason,
                    mechanic = mechanic
                )

                ref.child(serviceId).setValue(updatedService).await()

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Service updated successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_DASHBOARD_B)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Update failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
