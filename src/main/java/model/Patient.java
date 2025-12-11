package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient implements Serializable {

    private String id;
    private String name;
    private String surname;
    private String phone;
    private String doctor;
    private String registerDateTime;
    private Date createdDate;

}