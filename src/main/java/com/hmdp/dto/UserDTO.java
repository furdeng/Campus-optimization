package com.hmdp.dto;

import lombok.Data;

@Data
//脱敏数据，仅使用部分信息
public class UserDTO {
    private Long id;
    private String nickName;
    private String icon;
}
