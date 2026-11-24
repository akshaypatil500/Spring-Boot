package com.tca.api;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
		  info=@Info(
				  title="Employee Rest End-points",
				  version="1.0.0",
				  description="Rest End-Points for Emloyee CRUD Operation",
				  contact=@Contact(name="Support",email="info@akshaypatil.com"),
				  license = @License(name="Techno Comp Academy", url = "http://akshaypatil.com")
				  ),
		  
		  
		  servers=@Server(url="http://localhost;8080/",description="Local Server")
		)
public class AppConfig {
	
	///No Code

}
