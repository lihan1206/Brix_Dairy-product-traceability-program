package com.dairy.trace.entity;

import lombok.Data;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "delivery")
public class Delivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "批次号不能为空")
    @Pattern(regexp = "^BATCH-\\d{4,12}-\\d{3}$", message = "需符合 BATCH-日期-序号 格式")
    @Column(nullable = false, length = 50)
    private String batchNumber;

    @NotBlank(message = "签收人不能为空")
    @Size(min = 2, message = "姓名过短")
    @Column(length = 100)
    private String recipient;

    @NotBlank(message = "联系电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "请输入正确的手机号码")
    @Column(length = 20)
    private String recipientPhone;

    @NotBlank(message = "配送地址不能为空")
    @Size(min = 5, message = "地址信息过短")
    @Column(columnDefinition = "TEXT")
    private String address;

    @NotNull(message = "配送时间不能为空")
    @Column(nullable = false)
    private LocalDateTime deliveryTime;

    @Column(length = 255)
    private String imageUrl;

    @Column(nullable = false)
    private Long logisticsId;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
