package com.divyansh.blogsystem.user;



import com.divyansh.blogsystem.model.Blog;
import com.divyansh.blogsystem.model.User;

import java.util.List;

public class RandomUser extends User {
    private List<Blog> blogList;

    public RandomUser(String name, String userId, String password, List<Blog> blogList) {
        super(name, userId, password);
        this.blogList = blogList;
    }

    @Override
    public void postBlog(String content) {
        System.out.println("❌ Random users cannot post blogs.");
    }

    @Override
    public void likeBlog(Blog blog) {
        blog.like(this.userId);
        System.out.println("👍 " + name + " liked the blog: " + blog.getContent());
    }
}
