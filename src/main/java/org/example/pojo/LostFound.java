package org.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LostFound {
    private int id;
    private Integer type; // 2-丢失, 2-捡到
    private String name;
    private Integer categoryCode; // 1-电子产品, 2-书籍文具, 3-衣物配饰, 4-证件卡片, 5-其他物品
    private String description;
    private String location;
    private LocalDateTime lostTime;
    private String contact;
    private String contactType; // 'phone', 'wechat', 'qq', 'email', 'other'
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private int userId;
}
