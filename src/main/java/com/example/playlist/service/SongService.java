package com.example.playlist.service;

import com.example.playlist.model.Song;
import com.example.playlist.repository.SongRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SongService {

    private final SongRepository songRepository;

    public SongService(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    // ADD
    public Song addSong(Song song) {
        return songRepository.save(song);
    }

    // VIEW ALL
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    // VIEW BY ID
    public Optional<Song> getSongById(Long id) {
        return songRepository.findById(id);
    }

    // UPDATE
    public Song updateSong(Long id, Song updatedSong) {
        return songRepository.findById(id).map(song -> {
            song.setTitle(updatedSong.getTitle());
            song.setArtist(updatedSong.getArtist());
            song.setAlbum(updatedSong.getAlbum());
            song.setDuration(updatedSong.getDuration());
            song.setGenre(updatedSong.getGenre());
            return songRepository.save(song);
        }).orElse(null);
    }

    // DELETE
    public void deleteSong(Long id) {
        songRepository.deleteById(id);
    }
}
