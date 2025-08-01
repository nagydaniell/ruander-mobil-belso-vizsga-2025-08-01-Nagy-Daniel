package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.validation

class ModelInputValidator (
    private val fieldModel: String,
    private val minLength: Int = 3
) : FieldStringValidator<String> {

    override fun validate(value: String): ValidationResult {
        return when{
            value.isBlank() -> ValidationResult.Error("$fieldModel nem lehet üres")
            value.length < minLength -> ValidationResult.Error("$fieldModel legalább $minLength karakter kell legyen")
            else -> ValidationResult.Success
        }
    }

}