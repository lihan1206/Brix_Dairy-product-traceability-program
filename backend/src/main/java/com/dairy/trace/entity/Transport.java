package com.dairy.trace.entity;

import lombok.Data;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "transport")
public class Transport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "批次号不能为空")
    @Pattern(regexp = "^BATCH-\\d{4,12}-\\d{3}$", message = "需符合 BATCH-日期-序号 格式")
    @Column(nullable = false, length = 50)
    private String batchNumber;

    @NotBlank(message = "车辆编号不能为空")
    @Pattern(regexp = "^[京津沪渝冀豫云辽黑湘皖鲁新苏浙赣鄂桂甘晋蒙陕吉闽贵粤青藏川宁使领][A-Z][A-HJ-NP-Z0-9]{4,5}[A-HJ-NP-Z0-9挂学警港澳]$", message = "请输入有效的车牌号")
    @Column(length = 50)
    private String vehicleNumber;

    @NotBlank(message = "冷链温度不能为空")
    @Pattern(regexp = "^-?\\d+(\\.\\d+)?(℃|C)$", message = "格式错误，如: -18.5℃")
    @Column(length = 20)
    private String temperature;

    @NotNull(message = "出发时间不能为空")
    @Column(nullable = false)
    private LocalDateTime departureTime;

    private LocalDateTime arrivalTime;

    @Column(nullable = false)
    private Long farmId;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
