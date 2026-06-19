package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static model.ReactionType.HAHA;
import static model.ReactionType.LIKE;
import static org.junit.jupiter.api.Assertions.*;

class PostTest {
    private User user;
    private Post post;

    @BeforeEach
    void setUp() {
        user = new User(1, "Soa", "Mariaka", "soa@mariaka.com");
        post = new Post(1, "First post ! Hello!", user);
    }

    @Test
    void countByReactionType_withNoReaction_shouldReturn0() {
        var likeCount = post.countReactionByType(LIKE);

        assertEquals(0, likeCount);
    }

    @Test
    void countByReactionType_withMixedReaction_ok() {
        var secondUser = new User(2, "Mahefa", "Razafitsialonina", "mahefa@hei.mail.com");
        var thirdUser = new User(3, "Ny Hasina", "Vagno", "vagno@mail.hei.school");
        post.addReaction(1, LIKE, secondUser);
        post.addReaction(2, HAHA, thirdUser);

        var hahaCount = post.countReactionByType(HAHA);

        assertEquals(1, hahaCount);
    }
}