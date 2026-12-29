package com.cooksys.social_media.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.entities.User;

import java.util.Optional;

@Repository
public interface TweetRepository extends JpaRepository<Tweet, Long> {

    Optional<Tweet> findByIdAndDeletedFalse(Long id);
    List<Tweet> findAllByAuthorAndDeletedFalseOrderByPostedDesc(User author);

    List<Tweet> findAllByMentionedUsersAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(User user);

}
