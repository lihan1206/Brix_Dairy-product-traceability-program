package com.dairy.trace.entity;

import lombok.Data;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "storage")
public class Storage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "批次号不能为空")
    @Pattern(regexp = "^BATCH-\\d{4,12}-\\d{3}$", message = "需符合 BATCH-日期-序号 格式")
    @Column(nullable = false, length = 50)
    private String batchNumber;

    @NotBlank(message = "温度不能为空")
    @Pattern(regexp = "^-?\\d+(\\.\\d+)?(℃|C)$", message = "格式错误，如: 4℃")
    @Column(length = 20)
    private String temperature;

    @NotBlank(message = "湿度不能为空")
    @Pattern(regexp = "^\\d+(\\.\\d+)?%$", message = "格式错误，如: 85%")
    @Column(length = 20)
    private String humidity;

    @NotNull(message = "记录时间不能为空")
    @Column(nullable = false)
    private LocalDateTime recordTime;

    @Column(nullable = false)
    private Long logisticsId;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
