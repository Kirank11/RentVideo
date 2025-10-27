package com.example.rentvideo.controller;

import com.example.rentvideo.entity.Video;
import com.example.rentvideo.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/videos")
public class AdminController {

    @Autowired
    private VideoRepository videoRepository;

    @PostMapping
    public ResponseEntity<Video> addVideo(@RequestBody Video video) {
        Video saved = videoRepository.save(video);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Video> updateVideo(@PathVariable Long id, @RequestBody Video videoReq) {
        return videoRepository.findById(id).map(video -> {
            video.setTitle(videoReq.getTitle());
            video.setDirector(videoReq.getDirector());
            video.setGenre(videoReq.getGenre());
            video.setAvailable(videoReq.isAvailable());
            return ResponseEntity.ok(videoRepository.save(video));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVideo(@PathVariable Long id) {
        if (videoRepository.existsById(id)) {
            videoRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
