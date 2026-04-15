package com.backend.affecttrace.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "moods")
public class Mood {

    @Id
    private String id;

    private String userId;
    private String text;
    private String moodType;
    private int intensity;
    private LocalDateTime timestamp;
}
