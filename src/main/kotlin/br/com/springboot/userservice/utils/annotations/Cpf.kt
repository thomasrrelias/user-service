package br.com.springboot.userservice.utils.annotations

import br.com.springboot.userservice.utils.validator.CpfValidator
import jakarta.validation.Constraint
import jakarta.validation.Payload
import kotlin.reflect.KClass

@MustBeDocumented
@Constraint(validatedBy = [CpfValidator::class])
@Target(allowedTargets = [AnnotationTarget.FIELD])
@Retention(AnnotationRetention.RUNTIME)
annotation class Cpf(
    val message: String = "Documento inválido",
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<Payload>> = [],
)