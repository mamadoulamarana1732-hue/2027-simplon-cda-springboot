package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.dto.UserPostDTO;
import fr.simplon.domedespuys.dto.UserPutDTO;
import fr.simplon.domedespuys.entities.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface IUserService extends
        ICreate<User, UserPostDTO>,
        IUpdate<User, UserPutDTO>,
        IGetItem<User>,
        IDelete,
        UserDetailsService
{
}