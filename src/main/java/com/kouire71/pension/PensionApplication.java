package com.kouire71.pension;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication/*(exclude = {
        DataSourceAutoConfiguration.class
})*/
public class PensionApplication {

	public static void main(String[] args) {

//        ApplicationContext ac  =
        SpringApplication.run(PensionApplication.class, args);
    }
}
