package org.example;

class Track {
    private int id;
    private String title;
    private String artist;

    public Track(int id, String title, String artist) {
        this.id = id;
        this.title = title;
        this.artist = artist;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Track[id=" + id + ", title=" + title + ", artist=" + artist + "}";
    }
}