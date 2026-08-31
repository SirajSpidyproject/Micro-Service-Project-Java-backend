package com.siraj.User.service.service;

import com.siraj.User.service.exception.UserException;
import com.siraj.User.service.model.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    List<User> getAllUser();

    User getUserById(Long id) throws UserException;

    User updateUser(User user, long id) throws Exception;

    String delectUserById(long id) throws UserException;

}
