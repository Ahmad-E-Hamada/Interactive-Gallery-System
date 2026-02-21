package PhotoUploadModule;

import java.util.ArrayList;

public class PhotoUploadModule {
    
    static ArrayList<String> photos = new ArrayList<>();
    
    public static void uploadPhoto(String title, String album) {
        String photo = "Title: " + title + " | Album: " + album;
        photos.add(photo);
        System.out.println("✓ Photo uploaded: " + photo);
    }
    
    public static void showGallery() {
        System.out.println("\n=== Gallery Photos ===");
        for (String p : photos) {
            System.out.println("- " + p);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Interactive Gallery System ===");
        uploadPhoto("Graduation Project", "CS Album");
        uploadPhoto("Campus Photo", "University Album");
        uploadPhoto("Lab Work", "CS Album");
        showGallery();
    }
}