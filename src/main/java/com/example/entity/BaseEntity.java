package com.example.entity;

// 注意：图中把mybatisplus写成了mybatisplus（多了个“i”，实际应为mybatisplus）
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
// 注意：图中把LocalDateTime写成了localDatetime（大小写错误，实际应为LocalDateTime）
import java.time.LocalDateTime;

@Data
public class BaseEntity implements Serializable {
    @TableId(value="id", type = IdType.AUTO)
    private long id;
    // 注意：图中把LocalDateTime写成了localDatetime（需修正为LocalDateTime）
    private LocalDateTime created;
    private LocalDateTime updated;
    private Integer statu;
}