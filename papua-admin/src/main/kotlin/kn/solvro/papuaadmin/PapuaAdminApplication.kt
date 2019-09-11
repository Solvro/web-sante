package kn.solvro.papuaadmin

import kn.solvro.papuaadmin.external.UserEntity
import kn.solvro.papuaadmin.security.UserDetailsStorage
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean
import org.springframework.security.crypto.password.PasswordEncoder

@SpringBootApplication
class PapuaAdminApplication {
	private val logger by logger()

	@Bean
	fun init(
		userDetailsStorage: UserDetailsStorage,
		passwordEncoder: PasswordEncoder
	) = CommandLineRunner {
		userDetailsStorage.save(UserEntity(
			usernameVal = "user",
			passwordVal = passwordEncoder.encode("password"),
			roles = listOf("ROLE_USER")
		))
		userDetailsStorage.save(UserEntity(
			usernameVal = "admin",
			passwordVal = passwordEncoder.encode("password"),
			roles = listOf("ROLE_USER", "ROLE_ADMIN")
		))
		logger.debug("Added user and admin")
	}
}

fun main(args: Array<String>) {
	runApplication<PapuaAdminApplication>(*args)
}
