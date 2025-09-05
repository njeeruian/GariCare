package com.example.garicare.models

data class Service(
    var id: String = "",
    var dateOfService: String = "",
    var serviceType: String = "",
    var mileage: String = "",
    var engineWork: String = "",
    var brakeWork: String = "",
    var suspension: String = "",
    var tyres: String = "",
    var electrical: String = "",
    var notes: String = "",
    var nextServiceDate: String = "",
    var nextServiceReason: String = "",
    var mechanic: String = ""
)
