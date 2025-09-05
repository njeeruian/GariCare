package com.example.garicare.models

data class Car(
    var id: String? = null,
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val userId: String = "",
    var make: String = "",
    var model: String = "",
    var chassisNo: String = "",
    var noPlate: String = "",
    var year: String = "",
    var ownerName: String = "",
    var transmission: String = "",
    var imageUrl: String? = null
)
