package com.revconnect.socialservice.controller;

import com.revconnect.socialservice.model.FollowRequest;
import com.revconnect.socialservice.service.FollowRequestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/social/requests")
public class FollowRequestController {

    private final FollowRequestService followRequestService;

    public FollowRequestController(FollowRequestService followRequestService) {
        this.followRequestService = followRequestService;
    }

    @PostMapping("/send/{receiverId}")
    public String sendFollowRequest(@PathVariable Long receiverId) {
        return followRequestService.sendFollowRequest(receiverId);
    }

    @GetMapping("/pending")
    public List<FollowRequest> getPendingRequests() {
        return followRequestService.getPendingRequests();
    }

    @GetMapping("/sent")
    public List<FollowRequest> getSentPendingRequests() {
        return followRequestService.getSentPendingRequests();
    }

    @PostMapping("/accept/{requestId}")
    public String acceptRequest(@PathVariable Long requestId) {
        return followRequestService.acceptRequest(requestId);
    }

    @PostMapping("/reject/{requestId}")
    public String rejectRequest(@PathVariable Long requestId) {
        return followRequestService.rejectRequest(requestId);
    }
}
