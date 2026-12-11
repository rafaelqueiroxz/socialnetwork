package com.rafaelqueiroz.socialnetwork.config;

import com.rafaelqueiroz.socialnetwork.domain.Post;
import com.rafaelqueiroz.socialnetwork.domain.User;
import com.rafaelqueiroz.socialnetwork.dto.AuthorDTO;
import com.rafaelqueiroz.socialnetwork.repositories.PostRepository;
import com.rafaelqueiroz.socialnetwork.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

@Configuration
public class Instantiation implements CommandLineRunner {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PostRepository postRepository;

    @Override
    public void run(String... args) throws Exception {

        repository.deleteAll();
        postRepository.deleteAll();

        User beatriz = new User(null, "Beatriz Oliveira", "beatriz@gmail.com");
        User luiz = new User(null, "Luiz Felipe", "luizfelipe1@gmail.com");
        User matheus = new User(null, "Matheus Olegario", "matheusolegario@gmail.com");

        repository.saveAll(Arrays.asList(beatriz, luiz, matheus));

        Post post1 = new Post(null, LocalDate.parse("01/12/2026", DateTimeFormatter.ofPattern("dd/MM/yyyy")), "Partiu viagem!", "Vou viajar para praia!", new AuthorDTO(beatriz));
        Post post2 = new Post(null, LocalDate.parse("11/02/2026", DateTimeFormatter.ofPattern("dd/MM/yyyy")), "Jogando FreeFire!", "Pegando mestre na CS ranqueada!", new AuthorDTO(luiz));

        postRepository.saveAll(Arrays.asList(post1, post2));

        beatriz.getPosts().add(post1);
        luiz.getPosts().add(post2);

        repository.save(beatriz);
        repository.save(luiz);

    }
}
