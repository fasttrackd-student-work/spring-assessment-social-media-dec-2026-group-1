package com.cooksys.social_media.entities;

//import com.cooksys.social_media.entities.Tweet;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Hashtag {

    @Id
    @GeneratedValue
    private Long id;

    // Label needs to be unique (no duplicates)
    @Column(unique = true, nullable = false)
    private String label;

    @CreationTimestamp
    private Timestamp firstUsed;

    @CreationTimestamp
    private Timestamp lastUsed;

//    @ManyToMany(mappedBy = "hashtags")
//    private Set<Tweet> tweets;
}
