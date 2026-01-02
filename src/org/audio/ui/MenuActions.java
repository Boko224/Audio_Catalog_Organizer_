package org.audio.ui;

import java.util.List;
import org.audio.model.*;
import org.audio.service.CatalogManager;
import org.audio.util.ConsoleHelper;


public class MenuActions {
    private final CatalogManager manager;
    private final ConsoleHelper console;

    public MenuActions(CatalogManager manager, ConsoleHelper console) {
        this.manager = manager;
        this.console = console;
    }

    // --- логика за дабавяне ---
    public void addItem() {
        System.out.println("Type: 1.Song 2.Podcast 3.Audiobook");
        int type = console.readInt("Select type: ");

        String title = console.readString("Title: ");
        String author = console.readString("Author/Artist: ");
        String genre = console.readString("Genre: ");
        int year = console.readInt("Year: ");
        double duration = console.readDouble("Duration (min): ");

        if (type == 1) {
            manager.addItem(new Song(title, author, genre, year, duration));

        } else if (type == 2) {
            String host = console.readString("Host: ");
            manager.addItem(new Podcast(title, author, genre, year, duration, host));

        } else if (type == 3) {
            manager.addItem(new Audiobook(title, author, genre, year, duration));

        } else {
            System.out.println(" Invalid type.");
            return;
        }
        System.out.println(" Successfully added!");
    }

    // ---показване на целия каталог  -
    public void showAll() {
        printList(manager.getSortedCatalog());
    }
    // --- търсене в каталога-
    public void search() {
        String query = console.readString("Search (Title/Author): ");
        printList(manager.search(query));
    }
    // --- филтриране на жанровете--
    public void filterGenre() {
        String genre = console.readString("Enter genre: ");
        printList(manager.filterByGenre(genre));
    }

    // --- създаване на плейлист--
    public void createPlaylist() {
        String name = console.readString("Playlist name: ");
        manager.createPlaylist(name);
        System.out.println(" Playlist created.");
    }

    // ---Експортиране на плейлиста в нов файл--
    public void exportPlaylist() {
        String name = console.readString("Playlist name to export: ");
        String filename = name + ".bin";
        if (manager.exportPlaylist(name, filename)) {
            System.out.println(" Playlist exported to file: " + filename);
        } else {
            System.out.println(" Playlist not found.");
        }
    }
    // ---Управление на плейлистите--
   public void managePlaylist() {

        for (Playlist p : manager.getAllPlaylists()) {
            System.out.println(p);
        }

        String name = console.readString("Enter playlist name: ");
        Playlist pl = manager.getPlaylist(name);

        if (pl == null) {
            System.out.println(" Playlist not found.");
            return;
        }

        System.out.println("--- Managing: " + pl.getName() + " ---");
        System.out.println("1. View Content");
        System.out.println("2. Add Item");
        System.out.println("3. Remove Item from Playlist");
        
        int choice = console.readInt("Choice: ");

        if (choice == 1) {
            printList(pl.getItems());

        } else if (choice == 2) {
            String title = console.readString("Exact title of the item: ");
            List<AudioItem> found = manager.search(title);

            if (!found.isEmpty()) {
                pl.addTrack(found.get(0));
                System.out.println(" Added: " + found.get(0).getTitle());
            } else {
                System.out.println(" Item not found in catalog.");
            }

        } else if (choice == 3) {
            String title = console.readString("Title to remove: ");

            if (pl.removeTrack(title)) {
                System.out.println(" Removed.");
            } else {
                System.out.println(" Not found in playlist.");
            }
        }
    }

    public void save() {
        manager.saveData();
    }

    // Помощен метод само за този клас
    private void printList(List<? extends AudioItem> list) {
        if (list.isEmpty()) {
            System.out.println(" No results found.");
        } else {
            for (AudioItem item : list) {
                System.out.println(item);
            }
        }
    }
}