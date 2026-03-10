package com.dairy.trace.entity;

import lombok.Data;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "product_info")
public class ProductInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String qrCode;

    @NotBlank(message = "批次号不能为空")
    @Pattern(regexp = "^BATCH-\\d{4,12}-\\d{3}$", message = "需符合 BATCH-日期-序号 格式")
    @Column(nullable = false, length = 50)
    private String batchNumber;

    @NotBlank(message = "货架位置不能为空")
    @Size(min = 2, message = "位置描述过于简单")
    @Column(length = 100)
    private String shelfLocation;

    @Column(columnDefinition = "TEXT")
    private String promotionInfo;

    @Column(length = 255)
    private String imageUrl;

    @Column(nullable = false)
    private Long retailerId;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
