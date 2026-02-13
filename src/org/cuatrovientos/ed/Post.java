package org.cuatrovientos.ed;

public class Post {
	
	 private int id;
	    private String title;
	    private String content;

	    public Post(int id, String title, String content) {
	        this.id = id;
	        this.title = title;
	        this.content = content;
	    }

	    public int getId() {
	        return id;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public String getContent() {
	        return content;
	    }

	    public void show() {
	        System.out.println("Post ID: " + id);
	        System.out.println("Title: " + title);
	        System.out.println("Content: " + content);
	    }

	    @Override
	    public String toString() {
	        return "Post [id=" + id + ", title=" + title + "]";
	    }
}
