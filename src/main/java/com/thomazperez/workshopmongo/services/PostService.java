package com.thomazperez.workshopmongo.services;

import java.util.Date;
import java.util.List;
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
  private PostRepository postRepository;

  public Post findById(String id) {
    Optional<Post> obj = postRepository.findById(id);
    return obj.orElseThrow(() -> new ObjectNotFoundException("Objecto não encontrado"));
  }

  public List<Post> findByTitle(String text) {
    return postRepository.findByTitle(text);
  }

  public List<Post> fullSearch(String text, Date minDate, Date maxDate) {
    maxDate = new Date(maxDate.getTime() + 24 * 60 * 60 * 1000);
    return postRepository.fullSearch(text, minDate, maxDate);
  }
}
