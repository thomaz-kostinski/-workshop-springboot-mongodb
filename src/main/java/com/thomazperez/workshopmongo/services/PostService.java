package com.thomazperez.workshopmongo.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.thomazperez.workshopmongo.domain.Post;
import com.thomazperez.workshopmongo.repository.PostRepository;
import com.thomazperez.workshopmongo.services.exception.ObjectNotFoundException;

/**
 * PostService
 */
@Service
public class PostService {

  @Autowired
  private PostRepository userRepository;

  public Post findById(String id) {
    Optional<Post> obj = userRepository.findById(id);
    return obj.orElseThrow(() -> new ObjectNotFoundException("Objecto não encontrado"));
  }
}
