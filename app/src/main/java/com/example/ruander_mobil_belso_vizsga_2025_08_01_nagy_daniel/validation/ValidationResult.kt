package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.validation

sealed class ValidationResult {
    object Success : ValidationResult()
    data class Error(val message: String) : ValidationResult()
}

val ValidationResult.errorMessage: String?
    get() = if (this is ValidationResult.Error) this.message else null

val ValidationResult.isValid: Boolean
    get() = this is ValidationResult.Success