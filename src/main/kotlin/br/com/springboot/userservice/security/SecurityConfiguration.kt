package br.com.springboot.userservice.security

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.web.configurers.CorsConfigurer
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.servlet.util.matcher.MvcRequestMatcher
import org.springframework.web.servlet.handler.HandlerMappingIntrospector

@Configuration
@EnableWebSecurity
class SecurityConfiguration {
    companion object {
        private val PERMIT_ALL_API_KEY =
            arrayOf(
                "/users/**",
                "/locations/**",
            )
        private val PERMIT_ALL_APPLICATION =
            arrayOf(
                "/actuator/**",
                "/v3/api-docs/**",
                "/swagger",
                "/swagger-resources/**",
                "/swagger-ui/**",
                "/swagger.yaml",
            )
    }

    @Bean
    fun mvc(introspector: HandlerMappingIntrospector?): MvcRequestMatcher.Builder = MvcRequestMatcher.Builder(introspector)

    @Bean
    @Throws(Exception::class)
    fun securityFilterChain(
        http: HttpSecurity,
        mvc: MvcRequestMatcher.Builder,
    ): SecurityFilterChain {
        http.cors { cors: CorsConfigurer<HttpSecurity> -> cors.disable() }
        http.csrf { csrf: CsrfConfigurer<HttpSecurity> -> csrf.disable() }

        http.authorizeHttpRequests { authorize ->
            for (pattern in PERMIT_ALL_APPLICATION) {
                authorize.requestMatchers(mvc.pattern(pattern)).permitAll()
            }

            for (pattern in PERMIT_ALL_API_KEY) {
                authorize.requestMatchers(mvc.pattern(pattern)).permitAll()
            }

            authorize.anyRequest().authenticated()
        }

        http.exceptionHandling { exh ->
            exh.authenticationEntryPoint { _, response, authException ->
                response.sendError(response.status, authException.message)
            }
        }

        return http.build()
    }
}
