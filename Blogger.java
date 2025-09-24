package com.divyansh.blogsystem.user;



import com.divyansh.blogsystem.model.Blog;
import com.divyansh.blogsystem.model.User;

import java.util.List;

public class Blogger extends User {
    private List<Blog> blogList;

    public Blogger(String name, String userId, String password, List<Blog> blogList) {
        super(name, userId, password);
        this.blogList = blogList;
    }

    @Override
    public void postBlog(String content) {
        Blog newBlog = new Blog(content, this.userId);
        blogList.add(newBlog);
        System.out.println("✅ Blog posted by " + name);
    }

    @Override
    public void likeBlog(Blog blog) {
        blog.like(this.userId);
        System.out.println("👍 " + name + " liked the blog: " + blog.getContent());
    }
}

