package com.siraj.User.service.service.impl;

import com.siraj.User.service.Repository.UserRepository;
import com.siraj.User.service.exception.UserException;
import com.siraj.User.service.model.User;
import com.siraj.User.service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) throws UserException {
        Optional<User> foundUser = userRepository.findById(id);
        if (foundUser.isPresent()){
            return foundUser.get();
        }
        throw new UserException("User not found");
    }

    @Override
    public User updateUser(User user, long id) throws UserException {
        Optional<User> foundUser = userRepository.findById(id);
        if(foundUser.isEmpty()){
            throw new UserException("User not found");
        }
        User existingUser = foundUser.get();
        existingUser.setEmail(user.getEmail());
        existingUser.setPhone(user.getPhone());
        existingUser.setRole(user.getRole());
//        existingUser.setUpdatedAt(user.getUpdatedAt());
//        existingUser.setCreatedAt(user.getCreatedAt());
        existingUser.setFullName(user.getFullName());
        existingUser.setUsername(user.getUsername());
        existingUser.setPassword(user.getPassword());
        return userRepository.save(existingUser);
    }

    @Override
    public String delectUserById(long id) throws UserException {
        Optional<User> foundUser = userRepository.findById(id);
        if(foundUser.isEmpty()){
            throw new UserException("User not found");
        }
        userRepository.deleteById(foundUser.get().getId());
        return "User delected";
    }
}
