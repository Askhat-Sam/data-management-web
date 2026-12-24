package com.finalproject.document.management.repository.interfaces;

import com.finalproject.document.management.model.Investigation;
import com.finalproject.document.management.model.SagMeetingReview;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SagMeetingReviewRepository {
    List<SagMeetingReview> findAll();
    SagMeetingReview save(SagMeetingReview sagMeetingReview);

    SagMeetingReview update(SagMeetingReview sagMeetingReview);

    List<SagMeetingReview> findByReportId(Long id);

    List<SagMeetingReview> findByReportIds(List<Long> reportIds);
}
