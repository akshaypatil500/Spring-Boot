package com.tca.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class MyRunner implements ApplicationRunner {

	@Autowired
	JdbcTemplate jd;
	
	@Override
	public void run(ApplicationArguments args) throws Exception {

	 BCryptPasswordEncoder bcrypt=new BCryptPasswordEncoder();
		
      String  insert_user_qry ="INSERT INTO USERS(username, password, enabled) VALUES(?,?,?)";
      String insert_role_query="INSERT INTO authorities (username, authority) VALUES(?,?)";
      
      jd.update(insert_user_qry,"rutik",bcrypt.encode("rutik@007"),true);
      jd.update(insert_user_qry,"sachin",bcrypt.encode("sac@123"),true);
      jd.update(insert_user_qry,"Akshay",bcrypt.encode("akki@089"),true);
      
      jd.update(insert_role_query,"rutik","ROLE_MANAGER");
      jd.update(insert_role_query,"sachin","ROLE_ADMIN");
      jd.update(insert_role_query,"Akshay","ROLE_MANAGER");
      
      System.out.println("User Data with Role Created");


		
	}

}
