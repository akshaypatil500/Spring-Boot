package com.tca.security;





import org.springframework.beans.factory.annotation.Autowired;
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
				
				authorize -> authorize.requestMatchers(HttpMethod.GET,"/{id}","/books").authenticated()
				                      .requestMatchers(HttpMethod.DELETE,"/{id}").hasAnyRole("ADMIN")
				                      .requestMatchers("/add").hasAnyRole("MANAGER")
				
				)
		       .httpBasic(Customizer.withDefaults()); //TO Produce Login Dailog Box
				http.csrf(csrf ->csrf.disable());
				return http.build();
				
				
	}
	
	
	@Bean
	public UserDetailsService getUserDetails()
	{
		UserDetails admin =User.builder()           //Interface
				                .username("sachin")
				                .password(getEncoder().encode("sac@123"))
				                .roles("ADMIN")
				                .build();
		
		UserDetails manager = User.builder()
                .username("akshay")
                .password(getEncoder().encode("akki@123"))
                .roles("MANAGER")
                .build();
		
		return new InMemoryUserDetailsManager(admin,manager); //Implementation
		
	}
	
	@Bean
	public PasswordEncoder getEncoder() {
		
		return new BCryptPasswordEncoder();

	}
}
