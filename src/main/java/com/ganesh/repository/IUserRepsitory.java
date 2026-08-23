package com.ganesh.repository;

import org.springframework.data.repository.CrudRepository;

import com.ganesh.model.User;

public interface IUserRepsitory extends CrudRepository<User, Long> {

}
