package br.com.springboot.userservice.utils.validator

import br.com.springboot.userservice.utils.CpfCnpjUtil
import br.com.springboot.userservice.utils.StringUtil
import br.com.springboot.userservice.utils.annotations.Cpf
import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext
import java.util.Objects.isNull

class CpfValidator : ConstraintValidator<Cpf, String> {
    override fun isValid(
        value: String?,
        context: ConstraintValidatorContext,
    ): Boolean {
        if (isNull(value)) return true
        return CpfCnpjUtil.isValidCpf(StringUtil.removeSpecialCharacter(value!!))
    }
}