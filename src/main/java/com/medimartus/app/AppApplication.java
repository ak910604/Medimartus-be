package com.medimartus.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AppApplication {

	public static void main(String[] args) {

        System.out.println("LOADED FROM: " + com.medimartus.app.entity.MobileLoginEntity.class.getProtectionDomain().getCodeSource().getLocation());
        System.out.println("ANNOTATIONS: " + java.util.Arrays.toString(com.medimartus.app.entity.MobileLoginEntity.class.getDeclaredFields()[0].getAnnotations()));

        SpringApplication.run(AppApplication.class, args);
	}

}
