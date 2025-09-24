package com.divyansh.blogsystem.model;



import java.util.HashSet;
import java.util.Set;

public class Blog {
    private String content;
    private String authorId;
    private Set<String> likedByUsers;

    public Blog(String content, String authorId) {
        this.content = content;
        this.authorId = authorId;
        this.likedByUsers = new HashSet<>();
    }

    public String getContent() {
        return content;
    }

    public String getAuthorId() {
        return authorId;
    }

    public void like(String userId) {
        likedByUsers.add(userId);
    }

    public Set<String> getLikedByUsers() {
        return likedByUsers;
    }

    public int getLikesCount() {
        return likedByUsers.size();
    }

    public void showBlog() {
        System.out.println("📝 Blog by " + authorId + ": " + content);
        System.out.println("❤️ Likes: " + getLikesCount() + " (Liked by users: " + likedByUsers + ")");
    }
}

