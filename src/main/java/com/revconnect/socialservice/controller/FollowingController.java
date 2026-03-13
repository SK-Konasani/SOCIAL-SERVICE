package com.revconnect.socialservice.controller;

import com.revconnect.socialservice.dto.FollowerResponseDTO;
import com.revconnect.socialservice.dto.FollowingResponseDTO;
import com.revconnect.socialservice.service.FollowingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/social/following")
public class FollowingController {

    private final FollowingService followingService;

    public FollowingController(FollowingService followingService) {
        this.followingService = followingService;
    }

    @PostMapping("/{followId}")
    public String followUser(@PathVariable Long followId) {
        return followingService.followUser(followId);
    }

    @DeleteMapping("/{followId}")
    public String unfollowUser(@PathVariable Long followId) {
        return followingService.unfollowUser(followId);
    }

    @DeleteMapping("/username/{username}")
    public String unfollowUserByUsername(@PathVariable String username) {
        return followingService.unfollowUserByUsername(username);
    }

    @GetMapping("/list")
    public List<FollowingResponseDTO> getFollowing() {
        return followingService.getFollowingList();
    }

    @GetMapping("/{username}")
    public List<FollowingResponseDTO> getFollowingByUsername(@PathVariable String username) {
        return followingService.getFollowingListByUsername(username);
    }

    @GetMapping("/followers")
    public List<FollowerResponseDTO> getFollowers() {
        return followingService.getFollowersList();
    }

    @GetMapping("/followers/{username}")
    public List<FollowerResponseDTO> getFollowersByUsername(@PathVariable String username) {
        return followingService.getFollowersListByUsername(username);
    }

    @GetMapping("/followers/count")
    public long getFollowersCount() {
        return followingService.getFollowersCount();
    }

    @GetMapping("/followers/count/{username}")
    public long getFollowersCountByUsername(@PathVariable String username) {
        return followingService.getFollowersCountByUsername(username);
    }

    @GetMapping("/count")
    public long getFollowingCount() {
        return followingService.getFollowingCount();
    }

    @GetMapping("/count/{username}")
    public long getFollowingCountByUsername(@PathVariable String username) {
        return followingService.getFollowingCountByUsername(username);
    }
}
