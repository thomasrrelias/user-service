package br.com.springboot.userservice.adapter.logs

import org.slf4j.LoggerFactory

typealias Logger = org.slf4j.Logger

inline fun <reified T : Any> T.logProvider(): Lazy<Logger> =
    lazy(LazyThreadSafetyMode.PUBLICATION) { LoggerFactory.getLogger(T::class.java) }
