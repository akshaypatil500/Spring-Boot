package com.tca.security;





import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class MyApplicationSecurity {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
	{
		http.authorizeHttpRequests(
				
				authorize -> authorize.requestMatchers(HttpMethod.GET,"/{id}","/books").permitAll()
				                      .requestMatchers(HttpMethod.DELETE,"/{id}").hasAnyRole("ADMIN")
				                      .requestMatchers("/create").hasAnyRole("MANAGER")
				
				)
		       .httpBasic(Customizer.withDefaults()); //TO Produce Login Dailog Box
				;
				return http.build();
				
				
	}
	
	
	@Bean
	public UserDetailsService getUserDetails()
	{
		PasswordEncoder encoder =new BCryptPasswordEncoder();
		UserDetails admin =User.builder()           //Interface
				                .username("sachin")
				                .password(encoder.encode("sac@123"))
				                .roles("ADMIN")
				                .build();
		
		UserDetails manager = User.builder()
                .username("akshay")
                .password(encoder.encode("akki@123"))
                .roles("MANAGER")
                .build();
		
		return new InMemoryUserDetailsManager(admin,manager); //Implementation
		
	}
}
