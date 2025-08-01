package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.validation

interface FieldStringValidator<T> {
    fun validate(value: T): ValidationResult
}