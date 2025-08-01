package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.validation

class NetPrizeInputValidator (
    private val fieldPrize: String,
    private val minPrize: Int = 0,
    private val maxPrize: Int = 10_000_000,
) : FieldStringIntValidator<String, Int> {

    override fun validate(value: String, value2: Int): ValidationResult {
        return when{
            value.isBlank() -> ValidationResult.Error("$fieldPrize nem lehet üres")
            value2 < minPrize -> ValidationResult.Error("$fieldPrize legalább $minPrize kell legyen")
            value2 > maxPrize -> ValidationResult.Error("$fieldPrize legfeljebb $minPrize lehet")
            else -> ValidationResult.Success
        }
    }
}