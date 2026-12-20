package com.finalproject.document.management.repository.interfaces;

import com.finalproject.document.management.model.AuthorityNotification;
import com.finalproject.document.management.model.Investigation;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorityNotificationRepository {
    List<AuthorityNotification> findAll();
    AuthorityNotification save(AuthorityNotification authorityNotification);

    AuthorityNotification update(AuthorityNotification authorityNotification);

    AuthorityNotification findById(Long id);

    List<AuthorityNotification> findByReportId(Long reportId);

    List<AuthorityNotification> findByReportId(List<Long> reportIds);
}
