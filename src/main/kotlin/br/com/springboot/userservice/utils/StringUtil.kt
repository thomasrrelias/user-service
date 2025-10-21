package br.com.springboot.userservice.utils

import br.com.springboot.userservice.utils.constants.BAR
import br.com.springboot.userservice.utils.constants.DOT
import br.com.springboot.userservice.utils.constants.HYPHEN
import br.com.springboot.userservice.utils.constants.PARENTHESES_LEFT
import br.com.springboot.userservice.utils.constants.PARENTHESES_RIGHT
import org.apache.commons.lang3.CharUtils
import org.apache.commons.lang3.StringUtils

object StringUtil {
    fun removeSpecialCharacter(string: String): String = removeCommonCharacter(string)

    fun removeSpecialCharacterAndSpace(string: String): String =
        removeCommonCharacter(string)
            .replace(StringUtils.SPACE, StringUtils.EMPTY)

    private fun removeCommonCharacter(string: String): String =
        string
            .replace(DOT, StringUtils.EMPTY)
            .replace(HYPHEN, StringUtils.EMPTY)
            .replace(BAR, StringUtils.EMPTY)
            .replace(PARENTHESES_LEFT, StringUtils.EMPTY)
            .replace(PARENTHESES_RIGHT, StringUtils.EMPTY)

    fun String?.toChar(): Char? {
        if (this.isNullOrEmpty()) return null
        require(this.length == 1)
        return CharUtils.toChar(this)
    }
}