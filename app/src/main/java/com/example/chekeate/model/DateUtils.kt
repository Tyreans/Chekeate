package com.example.chekeate.model

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

object DateUtils {
    private val isoFormatter: DateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE
    private val slashFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    private val dashFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")

    fun hoyIso(): String = LocalDate.now().format(isoFormatter)

    fun isoToDisplaySlash(iso: String): String =
        runCatching { LocalDate.parse(iso, isoFormatter).format(slashFormatter) }.getOrDefault(iso)

    fun isoToDisplayDash(iso: String): String =
        runCatching { LocalDate.parse(iso, isoFormatter).format(dashFormatter) }.getOrDefault(iso)

    fun utcMillisToIso(millis: Long): String =
        Instant.ofEpochMilli(millis).atZone(ZoneOffset.UTC).toLocalDate().format(isoFormatter)

    fun isoToUtcMillis(iso: String): Long =
        runCatching {
            LocalDate.parse(iso, isoFormatter)
                .atStartOfDay(ZoneOffset.UTC)
                .toInstant()
                .toEpochMilli()
        }.getOrElse {
            LocalDate.now().atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
        }
}
