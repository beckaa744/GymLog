package com.becca.gymlog;

import com.becca.gymlog.model.Usuario;
import com.becca.gymlog.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GymlogApplication {
	public static void main(String[] args) {
        SpringApplication.run(GymlogApplication.class, args);
	}
    @Bean
    CommandLineRunner testarBanco(UsuarioRepository usuarioRepository){
        return args -> {
            if(!usuarioRepository.existsByEmail("paulo@gmail.com")){
                usuarioRepository.save(new Usuario("Paulo", "paulo@gmail.com",
                        "12345678"));
            }
            System.out.println("Total de usuarios: " +
                    usuarioRepository.count());
            usuarioRepository.findAll().forEach(u -> System.out.println(
                    u.getNome()));
        };
    }
}
