package com.bookmyshow.bookmyshow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bookmyshow.bookmyshow.model.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer>
{

	

}
