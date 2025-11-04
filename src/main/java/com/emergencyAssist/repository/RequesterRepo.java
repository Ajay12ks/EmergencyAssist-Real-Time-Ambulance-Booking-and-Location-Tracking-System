package com.emergencyAssist.repository;

import com.emergencyAssist.entity.RequesterEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RequesterRepo extends JpaRepository <RequesterEntity, Long> {

    Optional<RequesterEntity> findByPhoneNo(String phoneNo);
}
