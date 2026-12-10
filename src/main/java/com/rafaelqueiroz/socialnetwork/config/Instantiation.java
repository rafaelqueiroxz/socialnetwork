package com.rafaelqueiroz.socialnetwork.config;

import com.rafaelqueiroz.socialnetwork.domain.User;
import com.rafaelqueiroz.socialnetwork.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class Instantiation implements CommandLineRunner {

    @Autowired
    private UserRepository repository;

    @Override
    public void run(String... args) throws Exception {

        repository.deleteAll();

        User beatriz = new User(null, "Beatriz Oliveira", "beatriz@gmail.com");
        User luiz = new User(null, "Luiz Felipe", "luizfelipe1@gmail.com");
        User matheus = new User(null, "Matheus Olegario", "matheusolegario@gmail.com");

        repository.saveAll(Arrays.asList(beatriz, luiz, matheus));

    }
}
