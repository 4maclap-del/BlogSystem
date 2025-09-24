package com.divyansh.blogsystem.system;


import com.divyansh.blogsystem.exceptions.BloggerNotFoundException;
import com.divyansh.blogsystem.exceptions.RandomUserNotFoundException;
import com.divyansh.blogsystem.model.Blog;
import com.divyansh.blogsystem.model.User;
import com.divyansh.blogsystem.user.Blogger;
import com.divyansh.blogsystem.user.RandomUser;

import java.util.*;

public class BlogSystem {
    private static Map<String, User> users = new HashMap<>();
    private static List<Blog> blogs = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Setup predefined bloggers and random users
        setupUsers();

        System.out.println("=== Welcome to Enhanced Blog System ===");

        try {
            User currentUser = login();
            System.out.println("✅ Logged in as: " + currentUser.getName());

            while (true) {
                System.out.println("\nChoose an action:");
                if (currentUser instanceof Blogger) {
                    System.out.println("1. Post a blog");
                    System.out.println("2. Like a blog");
                    System.out.println("3. Show all blogs");
                    System.out.println("4. Logout");
                } else {
                    // Random users cannot post
                    System.out.println("1. Like a blog");
                    System.out.println("2. Show all blogs");
                    System.out.println("3. Logout");
                }

                int choice = Integer.parseInt(sc.nextLine());

                if (currentUser instanceof Blogger) {
                    switch (choice) {
                        case 1 -> {
                            System.out.print("Enter blog content: ");
                            String content = sc.nextLine();
                            currentUser.postBlog(content);
                        }
                        case 2 -> likeBlogMenu(currentUser);
                        case 3 -> showAllBlogs();
                        case 4 -> {
                            System.out.println("👋 Logged out. Goodbye!");
                            return;
                        }
                        default -> System.out.println("Invalid choice.");
                    }
                } else {
                    switch (choice) {
                        case 1 -> likeBlogMenu(currentUser);
                        case 2 -> showAllBlogs();
                        case 3 -> {
                            System.out.println("👋 Logged out. Goodbye!");
                            return;
                        }
                        default -> System.out.println("Invalid choice.");
                    }
                }
            }

        } catch (BloggerNotFoundException | RandomUserNotFoundException e) {
            System.out.println("inv" + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println(" Invalid input. Please enter a number.");
        }
    }

    private static void setupUsers() {
        // Create bloggers
        Blogger blogger1 = new Blogger("Divyansh", "blogger1", "pass1", blogs);
        Blogger blogger2 = new Blogger("Arpit", "blogger2", "pass2", blogs);

        // Create random users
        RandomUser randomUser1 = new RandomUser("Alice", "user1", "userpass1", blogs);
        RandomUser randomUser2 = new RandomUser("Bob", "user2", "userpass2", blogs);

        // Add to users map
        users.put(blogger1.getUserId(), blogger1);
        users.put(blogger2.getUserId(), blogger2);
        users.put(randomUser1.getUserId(), randomUser1);
        users.put(randomUser2.getUserId(), randomUser2);
    }

    private static User login() throws BloggerNotFoundException, RandomUserNotFoundException {
        System.out.print("Enter User ID: ");
        String userId = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (!users.containsKey(userId)) {
            throw new RandomUserNotFoundException("User ID not found: " + userId);
        }

        User user = users.get(userId);

        if (!user.getPassword().equals(password)) {
            throw new BloggerNotFoundException("Invalid password for user: " + userId);
        }

        return user;
    }

    private static void likeBlogMenu(User currentUser) {
        if (blogs.isEmpty()) {
            System.out.println("No blogs available to like.");
            return;
        }

        System.out.println("Select a blog to like:");
        for (int i = 0; i < blogs.size(); i++) {
            Blog b = blogs.get(i);
            System.out.println((i + 1) + ". " + b.getContent() + " (by " + b.getAuthorId() + ")");
        }

        try {
            int index = Integer.parseInt(sc.nextLine());
            if (index < 1 || index > blogs.size()) {
                System.out.println("Invalid blog selection.");
                return;
            }
            Blog selectedBlog = blogs.get(index - 1);
            currentUser.likeBlog(selectedBlog);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    private static void showAllBlogs() {
        if (blogs.isEmpty()) {
            System.out.println("No blogs posted yet.");
            return;
        }
        System.out.println("\n📃 All Blogs:");
        for (Blog b : blogs) {
            b.showBlog();
            System.out.println("---------------------------");
        }
    }
}

