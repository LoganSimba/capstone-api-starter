package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

@Service
public class ProfileService {
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public Profile create(Profile profile) {
        return profileRepository.save(profile);
    }

    //method to get the profile by userId
    public Profile getByUserId(int userId) {
        //get the userId by calling JPA repository built in method, if not handle the case and print a message
        return profileRepository.findById(userId)//get the userId by calling JPA repository built in method, if not found
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
    }

    //method to update profile
    public Profile update(int userId, Profile profile) {
        //get the existing profile by their user ID
        Profile existing = getByUserId(userId);
        //use setters to update it
        existing.setFirstName(profile.getFirstName());
        existing.setLastName(profile.getLastName());
        existing.setPhone(profile.getPhone());
        existing.setEmail(profile.getEmail());
        existing.setAddress(profile.getAddress());
        existing.setCity(profile.getCity());
        existing.setState(profile.getState());
        existing.setZip(profile.getZip());

        //save the profile
        return profileRepository.save(existing);

    }


}
