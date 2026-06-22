package com.htc.bms.config;

import org.springframework.beans.factory.annotation.Autowired;

/*  import org.springframework.beans.factory.annotation.Autowired; import
  org.springframework.context.annotation.Bean; import
  org.springframework.context.annotation.Configuration; import
  org.springframework.security.authentication.AuthenticationManager; import
  org.springframework.security.authentication.AuthenticationProvider; import
  org.springframework.security.authentication.dao.DaoAuthenticationProvider;
  import org.springframework.security.config.Customizer; import
  org.springframework.security.config.annotation.authentication.configuration.
  AuthenticationConfiguration; import
  org.springframework.security.config.annotation.web.builders.HttpSecurity;
  import org.springframework.security.config.annotation.web.configuration.
  EnableWebSecurity; import
  org.springframework.security.config.http.SessionCreationPolicy; import
  org.springframework.security.core.userdetails.User; import
  org.springframework.security.core.userdetails.UserDetails; import
  org.springframework.security.core.userdetails.UserDetailsService; import
  org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import
  org.springframework.security.crypto.password.NoOpPasswordEncoder; import
  org.springframework.security.provisioning.InMemoryUserDetailsManager; import
  org.springframework.security.web.SecurityFilterChain;
  
  import com.htc.bms.service.impl.CustomUserDetailService;
 

  @Configuration
  
  @EnableWebSecurity 
  
  public class AppSecurityConfig {
  
  @Autowired CustomUserDetailService userdetail;
  
  @Bean public SecurityFilterChain securityFilterChan(HttpSecurity http) {
  http.csrf(customizer -> customizer.disable()) .authorizeHttpRequests(request
  -> request.anyRequest().authenticated())
  .httpBasic(Customizer.withDefaults()) .sessionManagement(session ->
  session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); return
  http.build(); }
  
  @Bean public UserDetailsService userDetailsService() { UserDetails user1 =
  User.withDefaultPasswordEncoder().username("shyam").password("s@123").roles(
  "trainee") .build();
  
  UserDetails user2 =
  User.withDefaultPasswordEncoder().username("user").password("u@123").roles(
  "user").build();
  
  return new InMemoryUserDetailsManager(user1, user2);
  
  }
  
  @Bean public AuthenticationManager
  authenticationManager(AuthenticationConfiguration config) { return
  config.getAuthenticationManager(); }
  
  @Bean public AuthenticationProvider authenticationProvider() {
  DaoAuthenticationProvider provider = new
  DaoAuthenticationProvider(userdetail);
  provider.setPasswordEncoder(bCryptPasswordEncoder()); return provider; }
  
  
  @Bean public BCryptPasswordEncoder bCryptPasswordEncoder() { return new
  BCryptPasswordEncoder(); }
  
  }
  }*/

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.htc.bms.security.JwtFilter;
import com.htc.bms.service.impl.CustomUserDetailService;
import com.htc.bms.service.impl.LogoutService;

@Configuration
@EnableMethodSecurity
public class AppSecurityConfig {

	@Autowired
	private CustomUserDetailService customUserDetailService;

	@Autowired
	private JwtFilter jwtFilter;

	@Autowired
	private LogoutService logoutService;

	private static final String[] SWAGGER_WHITELIST = { "/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html",
			"/swagger-resources/**", "/webjars/**", "/actuator/**" };

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
				// Disable CSRF
				.csrf(csrf -> csrf.disable()).cors(cors -> {
				})

				// Allow all requests
//				.authorizeHttpRequests(auth -> auth.anyRequest().permitAll());

				// State-less session
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

				.authorizeHttpRequests(auth -> auth

						// API Authorization (public API)
						.requestMatchers("/api/v1/auth/**").permitAll()

						.requestMatchers(SWAGGER_WHITELIST).permitAll()

						// .requestMatchers("/api/v1/**").hasRole("ADMIN")

						// Roles
						.requestMatchers("/api/v1/roles/**").hasRole("ADMIN")

						// Role Assignment API
						.requestMatchers("/api/v1/users/*/roles/*").hasRole("ADMIN")

						// USER MANAGEMENT
						.requestMatchers("/api/v1/users/**").hasAnyRole("ADMIN", "EMPLOYEE")

						// Branch
						.requestMatchers(HttpMethod.POST, "/api/v1/branches/**").hasRole("ADMIN")
						.requestMatchers(HttpMethod.PUT, "/api/v1/branches/**").hasRole("ADMIN")
						.requestMatchers(HttpMethod.DELETE, "/api/v1/branches/**").hasRole("ADMIN")
						.requestMatchers(HttpMethod.GET, "/api/v1/branches/**")
						.hasAnyRole("EMPLOYEE", "MANAGER", "ADMIN")

						// Accounts
						.requestMatchers(HttpMethod.POST, "/api/v1/accounts/create").hasAnyRole("EMPLOYEE", "MANAGER", "ADMIN")
						.requestMatchers(HttpMethod.GET, "/api/v1/accounts/**").hasAnyRole("CUSTOMER", "EMPLOYEE", "MANAGER", "ADMIN")
						.requestMatchers(HttpMethod.DELETE, "/api/v1/accounts/**").hasRole("ADMIN")
						.requestMatchers(HttpMethod.GET, "/api/v1/accounts/branch/**")
						.hasAnyRole("EMPLOYEE", "MANAGER", "ADMIN")

						// Transactions
						.requestMatchers("/api/v1/transactions/**").hasAnyRole("CUSTOMER", "MANAGER", "ADMIN")

						// Statements
						.requestMatchers("/api/v1/statements/**").hasAnyRole("CUSTOMER", "EMPLOYEE", "MANAGER", "ADMIN")

						// Beneficiaries
						.requestMatchers("/api/v1/beneficiaries/**").hasRole("CUSTOMER")

						// Loans
						// apply loan // View loans // Delete Loans // approve/reject
						.requestMatchers(HttpMethod.POST, "/api/v1/loans").hasRole("CUSTOMER")
						.requestMatchers(HttpMethod.PUT, "/api/v1/loans/*/status").hasAnyRole("MANAGER", "ADMIN")
//						.requestMatchers(HttpMethod.GET, "/api/v1/loans/**").hasAnyRole("EMPLOYEE", "MANAGER", "ADMIN")
						.requestMatchers(HttpMethod.DELETE, "/api/v1/loans/**").hasRole("ADMIN")
					
						.requestMatchers(HttpMethod.GET, "/api/v1/profiles/me").hasRole("CUSTOMER")
						.requestMatchers(HttpMethod.GET, "/api/v1/profiles/**").hasAnyRole("EMPLOYEE", "MANAGER", "ADMIN")

						// Profile
						.requestMatchers(HttpMethod.POST, "/api/v1/profiles/**").hasRole("CUSTOMER")
						.requestMatchers(HttpMethod.GET, "/api/v1/profiles/**")
						.hasAnyRole("EMPLOYEE", "MANAGER", "ADMIN")
						.requestMatchers(HttpMethod.PUT, "/api/v1/profiles/**").hasAnyRole("CUSTOMER", "ADMIN")
						.requestMatchers(HttpMethod.DELETE, "/api/v1/profiles/**").hasRole("ADMIN")

						// Remaining authenticated
						.anyRequest().authenticated())

				// add Filter
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

				// logout
				.logout(logout -> logout.logoutUrl("/api/v1/auth/logout").addLogoutHandler(logoutService)
						.logoutSuccessHandler((req, res, authentication) -> SecurityContextHolder.clearContext()));

		return http.build();
	}

	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

	@Bean
	public AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(customUserDetailService);
		authenticationProvider.setPasswordEncoder(bCryptPasswordEncoder());
		return authenticationProvider;
	}
}