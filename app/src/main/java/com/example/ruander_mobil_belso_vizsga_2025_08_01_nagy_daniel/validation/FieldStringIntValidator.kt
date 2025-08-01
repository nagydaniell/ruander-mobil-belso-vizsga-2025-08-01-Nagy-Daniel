package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.validation

interface FieldStringIntValidator<String, Int> {
    fun validate(value: String, value2: Int): ValidationResult
}