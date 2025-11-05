package com.santiagomurciarodriguez.imc.model

data class ImcResult(
    val imc: Double,
    val classification: String,
    val color: Long
)