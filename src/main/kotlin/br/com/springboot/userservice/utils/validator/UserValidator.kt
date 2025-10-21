package br.com.springboot.userservice.utils.validator

import java.util.regex.Pattern

object UserValidator {
    private const val REGEX_PATTERN = "^(?=.{8,32}\$)(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!\"#\$%&()*+./:;<=>?@\\[\\]^_{|}~]).*"

    fun String.validatePassword(): Boolean {
        return Pattern.compile(REGEX_PATTERN)
            .matcher(this)
            .matches()
    }

    fun String.samePassword(passwordConfirmation: String): Boolean {
        return this == passwordConfirmation
    }

    fun String.validatePhoneNumber(): Boolean {
        return this.length == 10 || this.length == 11
    }
}