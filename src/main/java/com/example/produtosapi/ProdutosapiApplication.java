package com.example.produtosapi;

import org.springframework.boot.Banner.Mode;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

@SpringBootApplication
public class ProdutosapiApplication {
	public static void main(String[] args) {
		// SpringApplication.run(ProdutosapiApplication.class, args);
		SpringApplicationBuilder builder = new SpringApplicationBuilder(ProdutosapiApplication.class);
		builder.bannerMode(Mode.OFF);

		// Obtém o contexto da aplicação
		ConfigurableApplicationContext applicationContext = builder.context();

		// Obtém o bean do repositório de produtos
		// var produtoRepository = applicationContext.getBean("produtoRepository");
		
		// Ativa o perfil de produção
		// builder.profiles("producao")

		// Ativa o perfil de produção
		// builder.properties("spring.profiles.active=producao");

		ConfigurableEnvironment environment = applicationContext.getEnvironment();
		String applicationName = environment.getProperty("spring.application.name");
		System.out.println("Nome da aplicação: " + applicationName);

		// headless(false) permite que componentes GUI (AWT/Swing) funcionem em ambientes que podem não ter um display
		builder.headless(false).run(args);
	}

}
