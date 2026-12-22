package com.cooksys.social_media.entities;

import com.cooksys.social_media.embeddables.Credentials;
//import com.cooksys.social_media.embeddables.Profile;
//import com.cooksys.social_media.entities.Tweet;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;
import java.util.Set;

@Entity
@Table(name = "user_table") // user is a reserved word in SQL
@NoArgsConstructor
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue
    private Long id;

    @Embedded
    private Credentials credentials;

//    @Embedded
//    private Profile profile;

    @CreationTimestamp
    private Timestamp joined;

    private boolean deleted;

//    @OneToMany(mappedBy = "author")
//    private List<Tweet> tweets;

//    @ManyToMany
//    @JoinTable(
//            name = "user_likes",
//            joinColumns = @JoinColumn(name = "user_id"),
//            inverseJoinColumns = @JoinColumn(name = "tweet_id"))
//    private Set<Tweet> likedTweets;

    @ManyToMany
    @JoinTable(
            name = "followers_following",
            joinColumns = @JoinColumn(name = "following_id"),
            inverseJoinColumns = @JoinColumn(name = "follower_id"))
    private Set<User> followers;

    @ManyToMany (mappedBy = "followers")
    private Set<User> following;

//    @ManyToMany (mappedBy = "mentionedTweets")
//    private Set<Tweet> mentionedTweets;
    }
