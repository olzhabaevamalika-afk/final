//package com.example.final1.dto;
//
//import lombok.Data;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Data
//public class UserResponseDTO {
//    private Long id;
//    private String email;
//    private String fullName;
//    private List<String> roles; // список ролей
//    private LocalDateTime createdAt;
//}

package com.example.final1.dto;

import lombok.Data;
import java.util.List;

@Data
public class UserResponseDTO {
    private Long id;
    private String email;
    private String fullName;
    private List<String> roles;
}