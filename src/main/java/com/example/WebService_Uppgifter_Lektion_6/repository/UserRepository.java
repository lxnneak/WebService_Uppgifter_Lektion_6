package com.example.WebService_Uppgifter_Lektion_6.repository;

import com.example.WebService_Uppgifter_Lektion_6.model.CustomUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <CustomUser, Long> {

}
