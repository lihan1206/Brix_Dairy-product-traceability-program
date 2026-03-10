package com.dairy.trace.controller;

import com.dairy.trace.common.Result;
import com.dairy.trace.entity.Complaint;
import com.dairy.trace.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/consumer/complaint")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @PostMapping
    public Result<Complaint> create(@Valid @RequestBody Complaint complaint, Authentication auth) {
        Long consumerId = (Long) auth.getPrincipal();
        complaint.setConsumerId(consumerId);
        return Result.success(complaintService.create(complaint));
    }

    @GetMapping
    public Result<List<Complaint>> getList(Authentication auth) {
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return Result.success(complaintService.getAll());
        }
        Long consumerId = (Long) auth.getPrincipal();
        return Result.success(complaintService.getByConsumerId(consumerId));
    }

    @GetMapping("/all")
    public Result<List<Complaint>> getAll() {
        return Result.success(complaintService.getAll());
    }

    @PutMapping("/{id}/reply")
    public Result<Complaint> reply(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String reply = body.get("reply");
        return Result.success(complaintService.reply(id, reply));
    }
}
