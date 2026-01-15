package com.example.playlist.web;

import com.example.playlist.model.Song;
import com.example.playlist.service.SongService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/web/songs")
public class SongWebController {

    private final SongService songService;

    public SongWebController(SongService songService) {
        this.songService = songService;
    }

    // view
    @GetMapping
    public String listSongs(Model model) {
        model.addAttribute("songs", songService.getAllSongs());
        model.addAttribute("newSong", new Song());
        return "songs"; // va căuta songs.html
    }

    // add
    @PostMapping("/add")
    public String addSong(@ModelAttribute("newSong") Song song) {
        songService.addSong(song);
        return "redirect:/web/songs";
    }

    // delete
    @GetMapping("/delete/{id}")
    public String deleteSong(@PathVariable Long id) {
        songService.deleteSong(id);
        return "redirect:/web/songs";
    }

    // form pt modificare
    @GetMapping("/edit/{id}")
    public String editSongForm(@PathVariable Long id, Model model) {
        songService.getSongById(id).ifPresent(song -> model.addAttribute("song", song));
        return "edit_song";
    }

    // update
    @PostMapping("/update")
    public String updateSong(@ModelAttribute("song") Song song) {
        songService.updateSong(song.getId(), song);
        return "redirect:/web/songs";
    }

    @GetMapping("/filter")
    public String filterSongs(
            @RequestParam(required = false) String artist,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String sort,
            Model model) {

        List<Song> songs = songService.getAllSongs();

        if (artist != null && !artist.isEmpty()) {
            songs = songs.stream()
                    .filter(s -> s.getArtist().toLowerCase().contains(artist.toLowerCase()))
                    .toList();
        }

        if (genre != null && !genre.isEmpty()) {
            songs = songs.stream()
                    .filter(s -> s.getGenre().toLowerCase().contains(genre.toLowerCase()))
                    .toList();
        }

        if ("duration".equals(sort)) {
            songs = songs.stream()
                    .sorted(Comparator.comparingInt(Song::getDuration))
                    .toList();
        }

        model.addAttribute("songs", songs);
        model.addAttribute("newSong", new Song());
        return "songs";
    }

}
