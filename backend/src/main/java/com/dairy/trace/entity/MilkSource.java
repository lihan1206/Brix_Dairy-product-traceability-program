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
@Table(name = "milk_source")
public class MilkSource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "奶牛编号不能为空")
    @Pattern(regexp = "^COW-\\d{3,10}$", message = "格式错误，需以 COW- 开头后跟3-10位数字")
    @Column(nullable = false, length = 50)
    private String cowNumber;

    @NotNull(message = "挤奶时间不能为空")
    @Column(nullable = false)
    private LocalDateTime milkingTime;

    @NotBlank(message = "检测数据不能为空")
    @Size(min = 5, message = "内容过短，请输入详细检测内容")
    @Column(columnDefinition = "TEXT")
    private String testData;

    @NotBlank(message = "批次号不能为空")
    @Pattern(regexp = "^BATCH-\\d{4,12}-\\d{3}$", message = "格式错误，需符合 BATCH-日期-序号 格式")
    @Column(length = 50)
    private String batchNumber;

    @Column(length = 255)
    private String imageUrl;

    @Column(nullable = false)
    private Long farmId;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
