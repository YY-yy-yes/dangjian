package org.exmaple.entiy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginInfo {

    private Long id;
    private String name;
    private String pwd;
    private String token;
    private String role;
}
