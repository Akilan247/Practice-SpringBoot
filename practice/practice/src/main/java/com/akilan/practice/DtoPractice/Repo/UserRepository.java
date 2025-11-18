package com.akilan.practice.DtoPractice.Repo;

import com.akilan.practice.DtoPractice.model.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserDetails,Long> {

}
