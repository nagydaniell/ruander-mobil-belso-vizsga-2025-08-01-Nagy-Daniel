package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.validation

class ManufacturerInputValidator (
    private val fieldManufacturer: String,
    private val minLength: Int = 2
) : FieldStringValidator<String> {

    override fun validate(value: String): ValidationResult {
        return when{
            value.isBlank() -> ValidationResult.Error("$fieldManufacturer nem lehet üres")
            value.length < minLength -> ValidationResult.Error("$fieldManufacturer legalább $minLength karakter kell legyen")
            else -> ValidationResult.Success
        }
    }

}