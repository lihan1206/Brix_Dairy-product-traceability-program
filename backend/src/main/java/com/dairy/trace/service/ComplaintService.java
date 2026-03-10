package com.dairy.trace.service;

import com.dairy.trace.entity.Complaint;
import com.dairy.trace.repository.ComplaintRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComplaintService {

    private static final Logger logger = LoggerFactory.getLogger(ComplaintService.class);

    @Autowired
    private ComplaintRepository complaintRepository;

    public Complaint create(Complaint complaint) {
        logger.info("创建投诉: 二维码={}", complaint.getQrCode());
        complaint.setStatus("待处理");
        return complaintRepository.save(complaint);
    }

    public Complaint reply(Long id, String reply) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("投诉不存在"));
        
        complaint.setReply(reply);
        complaint.setStatus("已处理");
        complaint.setRepliedAt(LocalDateTime.now());
        
        logger.info("回复投诉: id={}", id);
        return complaintRepository.save(complaint);
    }

    public List<Complaint> getByConsumerId(Long consumerId) {
        return complaintRepository.findByConsumerIdOrderByCreatedAtDesc(consumerId);
    }

    public List<Complaint> getAll() {
        return complaintRepository.findAllByOrderByCreatedAtDesc();
    }
}
