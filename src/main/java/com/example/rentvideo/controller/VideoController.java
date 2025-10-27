package com.example.rentvideo.controller;

import com.example.rentvideo.entity.Video;
import com.example.rentvideo.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoRepository videoRepository;

    @PostMapping
    public ResponseEntity<Video> addVideo(@RequestBody Video video) {
        Video saved = videoRepository.save(video);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<Video> getAvailableVideos() {
        return videoRepository.findByAvailableTrue();
    }

    @GetMapping("/{id}")
    public Video getVideo(@PathVariable Long id) {
        return videoRepository.findById(id).orElseThrow(() -> new RuntimeException("Video not found"));
    }
}
	