package com.example.garicare.data

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.garicare.models.Car
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class CarViewModel : ViewModel() {

    private val _cars = mutableStateListOf<Car>()
    val cars: List<Car> = _cars

    // --- Save car ---
    fun saveCar(
        car: Car,
        context: Context,
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val ref = FirebaseDatabase.getInstance().getReference("cars").push()
                car.id = ref.key
                ref.setValue(car).await()

                fetchCars(context)

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Car saved successfully", Toast.LENGTH_LONG).show()
                    onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Car not saved: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    // --- Fetch all cars ---
    fun fetchCars(context: Context) {
        val ref = FirebaseDatabase.getInstance().getReference("cars")
        ref.get().addOnSuccessListener { snapshot ->
            _cars.clear()
            for (child in snapshot.children) {
                val car = child.getValue(Car::class.java)
                car?.let {
                    it.id = child.key
                    _cars.add(it)
                }
            }
        }.addOnFailureListener {
            Toast.makeText(context, "Failed to load cars", Toast.LENGTH_LONG).show()
        }
    }

    // --- Fetch single car by ID ---
    fun getCarById(carId: String, onResult: (Car?) -> Unit) {
        val ref = FirebaseDatabase.getInstance().getReference("cars").child(carId)
        ref.get().addOnSuccessListener { snapshot ->
            val car = snapshot.getValue(Car::class.java)?.apply { id = snapshot.key }
            onResult(car)
        }.addOnFailureListener {
            onResult(null)
        }
    }

    // --- Delete car ---
    fun deleteCar(
        carId: String,
        context: Context,
        onSuccess: () -> Unit = {}
    ) {
        val ref = FirebaseDatabase.getInstance().getReference("cars").child(carId)
        ref.removeValue().addOnSuccessListener {
            _cars.removeAll { it.id == carId }
            Toast.makeText(context, "Car deleted", Toast.LENGTH_LONG).show()
            onSuccess()
        }.addOnFailureListener {
            Toast.makeText(context, "Car not deleted", Toast.LENGTH_LONG).show()
        }
    }

    // --- Update car ---
    fun updateCar(
        car: Car,
        context: Context,
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                if (car.id == null) throw Exception("Car ID is missing")

                val ref = FirebaseDatabase.getInstance().getReference("cars").child(car.id!!)
                ref.setValue(car).await()

                fetchCars(context)

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Car updated successfully", Toast.LENGTH_LONG).show()
                    onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Update failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
