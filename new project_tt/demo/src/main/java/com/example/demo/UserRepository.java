package com.example.cabsystemsms;
import org.springframework.data.jpa.repository.JpaRepository;

import com.liferay.users.admin.kernel.util.UsersAdmin;
public interface UserRepository extends JpaRepository<users, Long> {
    UsersAdmin findByEmail(String email);
}