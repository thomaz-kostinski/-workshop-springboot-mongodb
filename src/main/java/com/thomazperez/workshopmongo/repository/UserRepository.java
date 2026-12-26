package com.thomazperez.workshopmongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.thomazperez.workshopmongo.domain.User;

/**
 * UserRepository
 */
@Repository
public interface UserRepository extends MongoRepository<User, String> {

}
