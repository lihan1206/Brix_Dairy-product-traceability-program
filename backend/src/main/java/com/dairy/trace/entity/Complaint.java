package com.dairy.trace.entity;

import lombok.Data;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "complaint")
public class Complaint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "产品二维码不能为空")
    @Size(min = 8, message = "位码长度不符")
    @Column(nullable = false, length = 50)
    private String qrCode;

    @NotBlank(message = "投诉内容不能为空")
    @Size(min = 10, message = "投诉内容不少于10个字")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(length = 20)
    private String status = "待处理";

    @Column(columnDefinition = "TEXT")
    private String reply;

    @Column(nullable = false)
    private Long consumerId;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime repliedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
