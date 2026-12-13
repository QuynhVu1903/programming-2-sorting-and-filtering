package exercise;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import model.Post;
import model.User;

public class Sorting {

    public static List<Post> sortPostsByPublishedDate(List<Post> posts) {
        return mergeSort(posts, Comparator.comparing((Post post) -> post.publishedAt()));
    }

    public static List<User> sortUsersByRegistrationDate(List<User> users) {
        return mergeSort(users, Comparator.comparing((User user) -> toInstant(user.registeredAt())));
    }

    // Đổi cả hai định dạng thời gian về Instant
    private static Instant toInstant(String value) {
        if (value.matches("\\d+")) {
            return Instant.ofEpochSecond(Long.parseLong(value));
        }
        return Instant.parse(value);
    }

    // Merge sort: chia đôi, sắp xếp từng nửa rồi trộn lại
    private static <T> List<T> mergeSort(List<T> list, Comparator<T> comparator) {
        if (list.size() <= 1) {
            return new ArrayList<>(list);
        }

        int middle = list.size() / 2;
        List<T> left = mergeSort(list.subList(0, middle), comparator);
        List<T> right = mergeSort(list.subList(middle, list.size()), comparator);

        List<T> result = new ArrayList<>(list.size());
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (comparator.compare(left.get(i), right.get(j)) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        result.addAll(left.subList(i, left.size()));
        result.addAll(right.subList(j, right.size()));
        return result;
    }
}