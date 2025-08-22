package com.vcube.app05;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MobileConfig {
	
	@Bean(name="mob")
    Mobile  getMobile(){
    //	  return new Mobile;
		
	Mobile m = new Mobile();
		m.setBrand("oppo");
		m.setModel("f21pro");
		m.setPrice(50000.00);
		
		
		return m;
      }
}
