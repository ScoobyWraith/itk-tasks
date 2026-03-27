package itk.academy.tasks.mapping;

import itk.academy.tasks.dto.AssignerDto;
import itk.academy.tasks.entity.User;
import org.springframework.stereotype.Component;

public class UserMapper {
    public static AssignerDto toAssignerDto(User user) {
        if (user == null) {
            return null;
        }

        return AssignerDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}
