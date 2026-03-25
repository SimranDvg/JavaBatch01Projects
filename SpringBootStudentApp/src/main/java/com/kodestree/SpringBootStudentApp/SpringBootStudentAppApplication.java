package com.kodestree.SpringBootStudentApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// it enables auto configuration , components scanning, configuration support
//SpringApplication.run() -> start your application in the tomcat server and loads all the  beans into IOC container

//layers controller -> service->repositary->database

@SpringBootApplication
public class SpringBootStudentAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootStudentAppApplication.class, args);
	}

}
