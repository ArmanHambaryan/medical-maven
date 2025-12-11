package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor implements Serializable {
    private String id;
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
    private String profession;
}
