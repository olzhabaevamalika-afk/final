//package com.example.final1.models;
//
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//import org.springframework.security.core.GrantedAuthority;
//
//@Entity
//@Table(name = "t_permissions")
//@Getter
//@Setter
//public class Permission extends BaseEntity implements GrantedAuthority {
//    private String role;
//
//    @Override
//    public String getAuthority() {
//        return role;
//    }
//}

package com.example.final1.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Table(name = "t_permissions")
@Getter
@Setter
public class Permission extends BaseEntity implements GrantedAuthority {
    private String role;

    @Override
    public String getAuthority() {
        return role;
    }

    // Геттер для MapStruct
    public String getRole() {
        return role;
    }
}