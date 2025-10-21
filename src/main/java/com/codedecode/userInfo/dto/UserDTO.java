package com.codedecode.userInfo.dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO {

    private int userId;

    private String userName;

    private String userPassword;

    private String address;

    private String city;

}
