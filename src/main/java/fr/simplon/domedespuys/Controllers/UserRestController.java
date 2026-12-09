package fr.simplon.domedespuys.Controllers;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.JwtTokenResponse;
import fr.simplon.domedespuys.dto.LoginDTO;
import fr.simplon.domedespuys.dto.UserPostDTO;
import fr.simplon.domedespuys.dto.UserPutDTO;
import fr.simplon.domedespuys.entities.User;
import fr.simplon.domedespuys.service.JwtAuthenticationService;
import fr.simplon.domedespuys.service.interfaces.IUserService;
import fr.simplon.domedespuys.view.UserView;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
@RestController
@AllArgsConstructor
@RequestMapping("/api/user")
public class UserRestController {

    private final IUserService userService;
    private final JwtAuthenticationService jwtAuthenticationService;

    @GetMapping("/{id}")
    @JsonView(UserView.UserDetailView.class)
    public User getUserById(@PathVariable String id) {
        return userService.getById(id);
    }


    @PostMapping
    @JsonView(UserView.UserDetailView.class)
    @ResponseStatus(HttpStatus.CREATED)
    public User createUser(@Valid @RequestBody UserPostDTO dto) {

        return userService.create(dto);
    }

    @PostMapping("/login")
    public JwtTokenResponse login(@Valid @RequestBody LoginDTO dto) {
        return jwtAuthenticationService.authenticate(dto);
    }

    @PutMapping("/{id}")
    @JsonView(UserView.UserDetailView.class)
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("@userVoter.canEdit(#id, authentication)")
    public User updateUser(@Valid @PathVariable String id, @RequestBody UserPutDTO dto) {
        return userService.update(id, dto);
    }

}