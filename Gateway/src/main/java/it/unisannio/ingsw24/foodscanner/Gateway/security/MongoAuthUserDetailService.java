package it.unisannio.ingsw24.foodscanner.Gateway.security;


import it.unisannio.ingsw24.foodscanner.Entities.MyUser;
import it.unisannio.ingsw24.foodscanner.Gateway.persistence.UserDAO;
import it.unisannio.ingsw24.foodscanner.Gateway.persistence.UserDAOMongo;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;


@Service
public class MongoAuthUserDetailService implements UserDetailsService {
UserDAO ud;
    public MongoAuthUserDetailService() {
        ud = new UserDAOMongo();
    }


    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
//        System.out.println("userName = " + userName);

        MyUser userNew =ud.getUserByUsername(userName);
//        System.out.println("userNew = " + userNew);
        Set<GrantedAuthority> grantedAuthorities = new HashSet<>();
        for (String authority : userNew.getRoles()) {
            grantedAuthorities.add(new SimpleGrantedAuthority(authority));
        }
//        System.out.println("userNew = " + userNew);
        User user = new User(userNew.getUsername(), userNew.getPassword(), grantedAuthorities);
//        System.out.println("user = " + user);
        return user;

    }
}
