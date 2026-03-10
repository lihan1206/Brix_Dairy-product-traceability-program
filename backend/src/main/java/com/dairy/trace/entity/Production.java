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
@Table(name = "production")
public class Production {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "批次号不能为空")
    @Pattern(regexp = "^BATCH-\\d{4,12}-\\d{3}$", message = "需符合 BATCH-日期-序号 格式")
    @Column(nullable = false, unique = true, length = 50)
    private String batchNumber;

    @NotBlank(message = "添加剂信息不能为空")
    @Size(min = 5, message = "信息过短，请如实填写")
    @Column(columnDefinition = "TEXT")
    private String additives;

    @NotNull(message = "生产时间不能为空")
    @Column(nullable = false)
    private LocalDateTime productionTime;

    @NotBlank(message = "产品名称不能为空")
    @Size(min = 2, max = 50, message = "长度在 2 到 50 个字符")
    @Column(length = 100)
    private String productName;

    @Column(length = 255)
    private String imageUrl;

    @Column(nullable = false)
    private Long factoryId;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
