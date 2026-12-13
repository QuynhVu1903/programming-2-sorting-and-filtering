package exercise;

import java.util.List;

import model.Post;
import model.User;

public class Filtering {

    public static List<Post> filterOutDeletedPosts(List<Post> posts) {
        return posts.stream()
                .filter(post -> post.deletedAt() == null)
                .toList();
    }

    public static List<Post> filterPostsByUser(User user, List<Post> posts) {
        return posts.stream()
                .filter(post -> post.userId() == user.id())
                .toList();
    }
}