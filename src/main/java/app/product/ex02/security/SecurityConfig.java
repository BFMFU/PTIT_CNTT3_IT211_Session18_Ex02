package app.product.ex02.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http
			.csrf(csrf -> csrf.disable())
			.authorizeHttpRequests(authorize -> authorize
				.requestMatchers(HttpMethod.GET, "/api/v1/products")
					.authenticated()
				.requestMatchers(HttpMethod.GET, "/api/v1/products/**")
					.authenticated()
				.requestMatchers(HttpMethod.POST, "/api/v1/products")
					.hasAnyRole("ADMIN", "STAFF")
				.requestMatchers(HttpMethod.PUT, "/api/v1/products/**")
					.hasAnyRole("ADMIN", "STAFF")
				.requestMatchers(HttpMethod.DELETE, "/api/v1/products/**")
					.hasAnyRole("ADMIN", "STAFF")
				.anyRequest().authenticated()
			)
			.httpBasic(Customizer.withDefaults());

		return http.build();
	}
}
