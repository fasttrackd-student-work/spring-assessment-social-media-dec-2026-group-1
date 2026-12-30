package com.cooksys.social_media.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cooksys.social_media.entities.Hashtag;
import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.entities.User;

@Repository
public interface TweetRepository extends JpaRepository<Tweet, Long> {

    List<Tweet> findAllByHashtagsAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(Hashtag hashtag);

    List<Tweet> findAllByAuthorAndDeletedFalseOrderByPostedDesc(User author);
    List<Tweet> findAllByDeletedFalseOrderByPostedDesc();

    List<Tweet> findAllByMentionedUsersAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(User user);

    List<Tweet> findAllByAuthorInAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(List<User> authors);

    List<Tweet> findAllByInReplyToAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(Tweet tweet);

    Optional<Tweet> findByIdAndDeletedFalse(Long id);
    List<Tweet> findAllByRepostOfAndDeletedFalseAndAuthorDeletedFalseOrderByPostedDesc(Tweet tweet);





}
