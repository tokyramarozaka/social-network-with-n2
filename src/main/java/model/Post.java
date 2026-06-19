package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@AllArgsConstructor
@Getter
@Setter
public class Post {
    private int id;
    private String content;
    private User user;
    private Instant createdAt; // Instant: avec un fuseau horaire universel (UTC) sans ambiguité
    private Set<Reaction> reactions;

    public Post(int id, String content, User user) {
        this.id = id;
        this.content = content;
        this.user = user;
        this.createdAt = Instant.now();
        this.reactions = new HashSet<>();
    }

    public long countReactionByType(ReactionType type) {
        long count = 0;
        for (Reaction reaction : reactions) {
           if (reaction.getType() == type) {
               count++;
           }
        }
        return count;
    }

    public long countReactionByType2(ReactionType type) {
        return reactions.stream()
                .filter(reaction -> reaction.getType() == type)
                .count();
    }

    public void addReaction(int id, ReactionType reactionType, User secondUser) {
        this.reactions.add(new Reaction(id, reactionType, secondUser));
    }
}
