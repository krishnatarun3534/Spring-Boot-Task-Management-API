package com.example.studentSB.Repository;

import com.example.studentSB.data.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

}
