package com.revconnect.socialservice.dto;

public class FollowingResponseDTO {

    private Long followingId;
    private String followingUsername;

    public FollowingResponseDTO() {}

    public FollowingResponseDTO(Long followingId, String followingUsername) {
        this.followingId = followingId;
        this.followingUsername = followingUsername;
    }

    public Long getFollowingId() {
        return followingId;
    }

    public String getFollowingUsername() {
        return followingUsername;
    }

    public void setFollowingId(Long followingId) {
        this.followingId = followingId;
    }

    public void setFollowingUsername(String followingUsername) {
        this.followingUsername = followingUsername;
    }
}
