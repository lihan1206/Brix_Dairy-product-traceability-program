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
@Table(name = "quality_report")
public class QualityReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "批次号不能为空")
    @Pattern(regexp = "^BATCH-\\d{4,12}-\\d{3}$", message = "需符合 BATCH-日期-序号 格式")
    @Column(nullable = false, length = 50)
    private String batchNumber;

    @NotBlank(message = "微生物指标不能为空")
    @Size(min = 5, message = "信息过短，请如实填写")
    @Column(columnDefinition = "TEXT")
    private String microbialIndicators;

    @NotBlank(message = "营养成分不能为空")
    @Size(min = 5, message = "信息过短，请如实填写")
    @Column(columnDefinition = "TEXT")
    private String nutritionInfo;

    @NotNull(message = "是否合格状态不能为空")
    @Column(nullable = false)
    private Boolean passed;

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
