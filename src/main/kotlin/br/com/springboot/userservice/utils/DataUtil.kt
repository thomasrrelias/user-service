package br.com.springboot.userservice.utils

import br.com.springboot.userservice.utils.constants.AMERICA_SAO_PAULO_TIMEZONE
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime

class DataUtil {
    companion object {
        fun dateTimeNow(): LocalDateTime = ZonedDateTime.now(ZoneId.of(AMERICA_SAO_PAULO_TIMEZONE)).toLocalDateTime()

        fun dateNow(): LocalDate = ZonedDateTime.now(ZoneId.of(AMERICA_SAO_PAULO_TIMEZONE)).toLocalDate()
    }
}