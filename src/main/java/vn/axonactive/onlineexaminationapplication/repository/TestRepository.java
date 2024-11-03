package vn.axonactive.onlineexaminationapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.axonactive.onlineexaminationapplication.entity.Test;

@Repository
public interface TestRepository extends JpaRepository<Test, String> {
}