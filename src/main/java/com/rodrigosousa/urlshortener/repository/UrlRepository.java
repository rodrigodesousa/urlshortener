package com.rodrigosousa.urlshortener.repository;

import com.rodrigosousa.urlshortener.entity.UrlEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UrlRepository extends MongoRepository<UrlEntity, String> {
}
