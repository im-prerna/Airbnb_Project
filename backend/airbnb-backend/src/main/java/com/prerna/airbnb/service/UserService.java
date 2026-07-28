package com.prerna.airbnb.service;


import com.prerna.airbnb.dto.ProfileUpdateRequestDto;
import com.prerna.airbnb.dto.UserDto;
import com.prerna.airbnb.entity.User;

public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();
}
