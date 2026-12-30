package org.yearup.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/profile")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ProfileController {

    private final ProfileService profileService;
    private final UserService userService;

    @Autowired//constructor with autowired for dependency injection
    public ProfileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }

    @GetMapping//get method to get the profile
    public ResponseEntity<Profile> getProfile(Principal principal) {
        //get user by their name, which is the logged in user(Principal)
        User user = userService.getByUserName(principal.getName());
        return ResponseEntity.ok(profileService.getByUserId(user.getId()));
    }

    @PutMapping//PUt to update the profile
    public ResponseEntity<Profile> updateProfile(@RequestBody Profile profile, Principal principal) {
        //get the user by calling the method in userService
        User user = userService.getByUserName(principal.getName());
        //call the logic from profileService to update and return the updated profile
        return ResponseEntity.ok(profileService.update(user.getId(), profile));

    }


}
