package com.rafaelqueiroz.socialnetwork.services;

import com.rafaelqueiroz.socialnetwork.domain.Post;
import com.rafaelqueiroz.socialnetwork.repositories.PostRepository;
import com.rafaelqueiroz.socialnetwork.services.exception.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    @Autowired
    private PostRepository repository;

    public Post findById(String id) {
        Optional<Post> post = repository.findById(id);
        return post.orElseThrow(() -> new ObjectNotFoundException("Post não encontrado!"));
    }

    public List<Post> findByTitle(String text) {
        return repository.findByTitleContaining(text);
    }

}
