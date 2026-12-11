package com.rafaelqueiroz.socialnetwork.repositories;

import com.rafaelqueiroz.socialnetwork.domain.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PostRepository extends MongoRepository<Post, String> {
}
