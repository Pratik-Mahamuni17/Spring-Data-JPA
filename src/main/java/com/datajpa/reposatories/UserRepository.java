package com.datajpa.reposatories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.datajpa.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
	List<User> findByfirstName(String firstName);
}
