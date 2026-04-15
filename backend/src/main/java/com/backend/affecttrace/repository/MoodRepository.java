package com.backend.affecttrace.repository;

import com.backend.affecttrace.model.Mood;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MoodRepository extends MongoRepository<Mood, String> {
    List<Mood> findByUserId(String userId);
}
