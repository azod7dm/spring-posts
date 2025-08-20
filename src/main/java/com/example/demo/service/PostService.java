package com.example.demo.service;

import com.example.demo.model.Post;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PostService {
    private final List<Post> posts = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Post> all() {
        return posts;
    }

    public Post getById(long id) {
        return posts.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            long newId = idGenerator.getAndIncrement();
            post.setId(newId);
        }
        posts.removeIf(p -> p.getId() == post.getId());
        posts.add(post);
        return post;
    }

    public void removeById(long id) {
        posts.removeIf(p -> p.getId() == id);
    }
}