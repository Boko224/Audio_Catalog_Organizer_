package org.audio.ui;

import org.audio.service.CatalogManager;
import org.audio.util.ConsoleHelper;

public class MenuController {
    private final CatalogManager manager;
    private final ConsoleHelper console;
    private final MenuActions actions; 

    public MenuController() {
        this.manager = new CatalogManager();
        this.console = new ConsoleHelper();
        this.actions = new MenuActions(manager, console);
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = console.readInt("Choose option: ");

            
            switch (choice) {
                case 1: actions.addItem(); 
                    break;
                case 2: actions.showAll(); 
                    break;
                case 3: actions.search(); 
                    break;
                case 4: actions.filterGenre(); 
                    break;
                case 5: actions.createPlaylist(); 
                    break;
                case 6: actions.managePlaylist(); 
                    break;
                case 7: actions.exportPlaylist(); 
                    break;
                case 8: actions.save(); 
                    break;
                case 0: actions.save();
                    running = false;
                    System.out.println(" Goodbye!");
                    break;
                default:
                    System.out.println(" Invalid option.");
            }
        }
        console.close();
    }

    private void printMenu() {
        System.out.println("\n=== AUDIO ORGANIZER ===");
        System.out.println("1. Add New Item (Song/Podcast/Book)");
        System.out.println("2. Show All Items");
        System.out.println("3. Search");
        System.out.println("4. Filter by Genre");
        System.out.println("5. Create Playlist");
        System.out.println("6. Manage Playlist (Add/Remove/View)");
        System.out.println("7. Export Playlist to File");
        System.out.println("8. Save Changes");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }
}