/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package spotifyplaylistsimulator;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class SpotifyPlaylistSimulator {
    private static ArrayList<String> playlist = new ArrayList<>();
    private static Stack<ArrayList<String>> undoStack = new Stack<>();
    private static Stack<ArrayList<String>> redoStack = new Stack<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Spotify Playlist Simulator ---");
            System.out.println("1. Add song");
            System.out.println("2. Remove last song");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. View playlist");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter song name: ");
                    String song = scanner.nextLine();
                    saveState(undoStack); // save current state before change
                    redoStack.clear(); // clear redo history
                    playlist.add(song);
                    System.out.println("Added: " + song);
                    break;

                case 2:
                    if (!playlist.isEmpty()) {
                        saveState(undoStack);
                        redoStack.clear();
                        String removed = playlist.remove(playlist.size() - 1);
                        System.out.println("Removed: " + removed);
                    } else {
                        System.out.println("Playlist is empty. Nothing to remove.");
                    }
                    break;

                case 3:
                    if (!undoStack.isEmpty()) {
                        saveState(redoStack);
                        playlist = undoStack.pop();
                        System.out.println("Undo successful.");
                    } else {
                        System.out.println("Nothing to undo.");
                    }
                    break;

                case 4:
                    if (!redoStack.isEmpty()) {
                        saveState(undoStack);
                        playlist = redoStack.pop();
                        System.out.println("Redo successful.");
                    } else {
                        System.out.println("Nothing to redo.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- Current Playlist ---");
                    if (playlist.isEmpty()) {
                        System.out.println("Playlist is empty.");
                    } else {
                        for (int i = 0; i < playlist.size(); i++) {
                            System.out.println((i + 1) + ". " + playlist.get(i));
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        scanner.close();
    }

    // Save current playlist state into a stack
    private static void saveState(Stack<ArrayList<String>> stack) {
        stack.push(new ArrayList<>(playlist)); // store a copy of playlist
    }
}

