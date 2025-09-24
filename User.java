package com.divyansh.blogsystem.model;



public abstract class User {
    protected String name;
    protected String userId;
    protected String password;

    public User(String name, String userId, String password) {
        this.name = name;
        this.userId = userId;
        this.password = password;
    }

    public String getUserId() {
        return userId;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public abstract void postBlog(String content);

    public abstract void likeBlog(Blog blog);
}

