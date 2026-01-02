package org.audio.service;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import org.audio.model.AudioItem;
import org.audio.model.Playlist;

public class CatalogManager {
    private List<AudioItem> mainCatalog;
    private List<Playlist> allPlaylists;
    private final String DATA_FILE = "audiocatalog.bin"; 

    public CatalogManager() {
        this.mainCatalog = new ArrayList<>();
        this.allPlaylists = new ArrayList<>();
        loadData(); 
    }

    // --- УПРАВЛЕНИЕ НА КАТАЛОГА ---
    public void addItem(AudioItem item) {
        mainCatalog.add(item);
    }

    public List<AudioItem> getCatalog() {
        return mainCatalog;
    }

    public List<AudioItem> search(String query) {
        return mainCatalog.stream()
                .filter(i -> i.getTitle().toLowerCase().contains(query.toLowerCase()) || 
                             i.getAuthor().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<AudioItem> filterByGenre(String genre) {
        return mainCatalog.stream()
                .filter(i -> i.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
    
    public List<AudioItem> getSortedCatalog() {
        return mainCatalog.stream()
                .sorted(Comparator.comparing(AudioItem::getTitle))
                .collect(Collectors.toList());
    }

    // --- УПРАВЛЕНИЕ НА ПЛЕЙЛИСТИ ---
    public void createPlaylist(String name) {
        allPlaylists.add(new Playlist(name));
    }

    public Playlist getPlaylist(String name) {
        return allPlaylists.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public List<Playlist> getAllPlaylists() {
        return allPlaylists;
    }

    // --- РАБОТА С ФАЙЛОВЕ ---
    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(mainCatalog);
            oos.writeObject(allPlaylists);
            System.out.println(" Data saved successfully to: " + DATA_FILE);
        } catch (IOException e) {
            System.out.println(" Error saving data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        File file = new File(DATA_FILE);
        
        if (!file.exists()) 
            return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            mainCatalog = (List<AudioItem>) ois.readObject();
            allPlaylists = (List<Playlist>) ois.readObject();
            System.out.println(" Data loaded successfully.");
        } catch (Exception e) {
            System.out.println(" Error loading data or empty file.");
        }
    }

    public boolean exportPlaylist(String playlistName, String filename) {
        Playlist p = getPlaylist(playlistName);
        if (p == null) return false;

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(p);
            return true;
        } catch (IOException e) {
            System.out.println(" Error exporting playlist: " + e.getMessage());
            return false;
        }
    }
}