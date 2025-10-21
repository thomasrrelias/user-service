package br.com.springboot.userservice.utils
import br.com.caelum.stella.format.CNPJFormatter
import br.com.caelum.stella.format.CPFFormatter
import br.com.caelum.stella.validation.CNPJValidator
import br.com.caelum.stella.validation.CPFValidator

class CpfCnpjUtil {
    companion object {
        fun removeFormat(document: String?): String? = document?.let { StringUtil.removeSpecialCharacter(document) }

        fun formatCpfOrCnpj(document: String?): String? {
            return document?.let {
                when {
                    isValidCpf(it) -> formatCpf(it)
                    isValidCnpj(it) -> formatCnpj(it)
                    else -> it
                }
            }
        }

        fun isValidCpf(document: String) = isValid(document, Companion::validateCpf)

        fun isValidCnpj(document: String) = isValid(document, Companion::validateCnpj)

        private fun validateCpf(document: String) = CPFValidator().assertValid(document)

        private fun validateCnpj(document: String) = CNPJValidator().assertValid(document)

        private fun isValid(
            document: String,
            validator: (String) -> Unit,
        ): Boolean {
            try {
                validator(document)
                return true
            } catch (e: Exception) {
                return false
            }
        }

        private fun formatCpf(cpf: String) = CPFFormatter().format(cpf)

        private fun formatCnpj(cnpj: String) = CNPJFormatter().format(cnpj)
    }
}