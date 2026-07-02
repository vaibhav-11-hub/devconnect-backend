package com.devconnect.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.coyote.http11.filters.SavedRequestInputFilter;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CreateUserDTO {

    private String username;
    private String email;
    private String bio;


}
