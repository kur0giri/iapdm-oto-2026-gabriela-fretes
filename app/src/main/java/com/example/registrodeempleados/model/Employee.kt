package com.example.registrodeempleados.model

import java.util.UUID

data class Employee(
    val id: String = UUID.randomUUID().toString(),
    val fullName: String,
    val role: String,
    val department: String,
    val salary: Double,
    val hireDate: String
)