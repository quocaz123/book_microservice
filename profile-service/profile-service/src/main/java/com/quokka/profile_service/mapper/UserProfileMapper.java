package com.quokka.profile_service.mapper;

import com.quokka.profile_service.dto.request.ProfileCreationRequest;
import com.quokka.profile_service.dto.respone.UserProfileResponse;
import com.quokka.profile_service.entity.UserProfile;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserProfileMapper {
    UserProfile toUserProfile(ProfileCreationRequest request);

    UserProfileResponse toUserProfileResponse(UserProfile entity);
}
