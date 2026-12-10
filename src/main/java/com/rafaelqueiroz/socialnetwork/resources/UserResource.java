package com.rafaelqueiroz.socialnetwork.resources;

import com.rafaelqueiroz.socialnetwork.domain.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping(value = "/users")
public class UserResource {

    @GetMapping
    public ResponseEntity<List<User>> findAll() {
        User bia = new User("1", "Beatriz Oliveira", "beatriz@gmail.com");
        User luiz = new User("2", "Luiz Felipe", "luizfelipe@gmail.com");

        List<User> list = new ArrayList<>();
        list.addAll(Arrays.asList(bia, luiz));

        return ResponseEntity.ok().body(list);
    }

}
