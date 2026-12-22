package com.cooksys.social_media.entities;

//import com.cooksys.social_media.entities.User;
//import com.cooksys.social_media.entities.Hashtag;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;
import java.util.List;
//import java.util.Set;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Tweet {

    @Id
    @GeneratedValue
    private Long id;

//    @ManyToOne
//    @JoinColumn(name = "author")
//    private User author;

    @CreationTimestamp
    private Timestamp posted;

    private boolean deleted;

    private String content;

    @OneToMany(mappedBy = "in_reply_to")
    private List<Tweet> replies;

    @OneToMany(mappedBy = "repost_of")
    private List<Tweet> reposts;

    @ManyToOne
    @JoinColumn(name = "in_reply_to")
    private Tweet inReplyTo;

    @ManyToOne
    @JoinColumn(name = "repost_of")
    private Tweet repostOf;

//    @ManyToMany
//    @JoinTable(
//            name = "tweet_hashtags",
//            joinColumns = @JoinColumn(name = "tweet_id"),
//            inverseJoinColumns = @JoinColumn(name = "hashtag_id"))
//    private Set<Hashtag> hashtags;

    // From User class
//    @ManyToMany
//    @JoinTable(
//            name = "user_mentions",
//            joinColumns = @JoinColumn(name = "user_id"),
//            inverseJoinColumns = @JoinColumn(name = "tweet_id"))
//    private Set<User> mentionedUsers;
//
//    @ManyToMany(mappedBy = "likedTweets")
//    private Set<User> likedByUsers;
}
