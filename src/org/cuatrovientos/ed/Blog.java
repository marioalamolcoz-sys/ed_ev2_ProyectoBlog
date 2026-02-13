package org.cuatrovientos.ed;
import java.util.ArrayList;

public class Blog {
	
	 private ArrayList<Post> posts;
	    private int nextId;

	    public Blog() {
	        posts = new ArrayList<>();
	        nextId = 1;
	    }

	  
	    public Post addPost(String title, String content) {
	        Post post = new Post(nextId, title, content);
	        posts.add(post);
	        nextId++;
	        return post;
	    }

	   
	    public Post getPost(int id) {
	        for (Post p : posts) {
	            if (p.getId() == id) {
	                return p;
	            }
	        }
	        return null;
	    }

	   
	    public boolean removePost(int id) {
	        Post p = getPost(id);
	        if (p != null) {
	            posts.remove(p);
	            return true;
	        }
	        return false;
	    }

	   
	    public String showAll() {
	        String result = "";
	        for (Post p : posts) {
	            result += p.toString() + "\n";
	        }
	        return result;
	    }

	    public int size() {
	        return posts.size();
	    }
}
