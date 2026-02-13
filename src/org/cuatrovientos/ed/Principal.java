package org.cuatrovientos.ed;
import java.util.Scanner;
public class Principal {
	public static void main(String[] args) {


        Blog blog = new Blog();
        Scanner sc = new Scanner(System.in);
        String option = "";

        do {
            menu();
            option = sc.nextLine();

            switch (option) {

                case "1":
                    System.out.println("Title:");
                    String title = sc.nextLine();

                    System.out.println("Content:");
                    String content = sc.nextLine();

                    Post post = blog.addPost(title, content);
                    System.out.println("Post created with id " + post.getId());
                    break;

                case "2":
                    System.out.println("Post id:");
                    int id = Integer.parseInt(sc.nextLine());

                    Post p = blog.getPost(id);
                    if (p != null) {
                        p.show();
                    } else {
                        System.out.println("Post not found");
                    }
                    break;

                case "3":
                    System.out.println("Post id to delete:");
                    int idDelete = Integer.parseInt(sc.nextLine());

                    if (blog.removePost(idDelete)) {
                        System.out.println("Deleted");
                    } else {
                        System.out.println("Not found");
                    }
                    break;

                case "4":
                    System.out.println(blog.showAll());
                    break;
            }

        } while (!option.equals("5"));
    }

    private static void menu() {
        System.out.println("=== BLOG ===");
        System.out.println("1. Add post");
        System.out.println("2. Show post");
        System.out.println("3. Delete post");
        System.out.println("4. Show all");
        System.out.println("5. Exit");
    }

}
