package com.example.LeetcodeCRUD.Security;

import com.example.LeetcodeCRUD.entity.UserDB;
import com.example.LeetcodeCRUD.repository.UserDBRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// UserDetailsService na enna?
// UserDetailsService interface,"nee enakku UserDetails object kudukanum" nu kekum.

// Athuku than loadUserByUsername() method iruku.
// Spring Security login request la irunthu username ah input ah anuppum.

// loadUserByUsername la, antha username use panni
// DB la irunthu complete user data eduthutu varom (UserDB).

// But Spring Security ku UserDB puriyathu. Athuku UserDetails object than venum.

// So DB la irunthu edutha UserDB object ah,
// UserDetails implement panna CustomUserDetails class ku convert (wrap) pannrom.

// Approm antha CustomUserDetails object ah
// UserDetailsService ku return pannrom.

// That's it — simple

@Service
public class CustomUserDetailsService implements UserDetailsService {

    //UserDetailsService enna na UserDetail la iruka methods la implement panni enaku UserDetails object aa anupunu kekum
    //so athuku than loadByUsername ku input name aa send panni DB la irunthu eduthutu input requestusername ooda copmlete
    // data va eduthutu vanthu UserSetails implement panna  oru class ku atha convert panni
    //UserDetailService ku marupadiyum send pandrom...

    private final UserDBRepository userDBRepository;

    public CustomUserDetailsService(UserDBRepository userDBRepository) {
        this.userDBRepository = userDBRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username){ // loadbyusername database la irunthu data load pannum

        UserDB user = userDBRepository.findByUsername(username);
        //this user object holds the input request complete data from the DB stored
        // sending this user object to convert entity type to UserDetails type

        if(user == null){
            throw new UsernameNotFoundException("User Not found with this name ");
        }
        return new CustomUserDetails(user);// entity data va UserDetails type ku matharom that's the use of this class
    }


}
