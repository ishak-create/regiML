package com.example.regiml.dto;

import com.example.regiml.model.User;
import com.example.regiml.model.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserPreview {
    private String id;
    private String title;
    private String firstName;
    private String lastName;
    private String picture;

    public static UserPreview from(User user) {
        if (user == null) {
            return null;
        }

        UserPreview dto = new UserPreview();
        dto.setId(user.getId());
        dto.setTitle(user.getTitle());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setPicture(user.getPicture());
        return dto;
    }

}
