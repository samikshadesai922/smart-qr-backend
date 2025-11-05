package com.smartqrcafe.smart_qr_backend.repository;

import com.smartqrcafe.smart_qr_backend.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
}
