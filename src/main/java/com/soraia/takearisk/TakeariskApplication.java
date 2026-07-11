package com.soraia.takearisk;

import com.soraia.takearisk.models.Menu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@SpringBootApplication
public class TakeariskApplication {

	public static void main(String[] args) throws IOException, InterruptedException {
		SpringApplication.run(TakeariskApplication.class, args);
		Menu menu = new Menu();
		menu.exibirMenu();
	}

}
