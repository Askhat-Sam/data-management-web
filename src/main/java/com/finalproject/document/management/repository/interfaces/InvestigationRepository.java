package com.finalproject.document.management.repository.interfaces;

import com.finalproject.document.management.model.Investigation;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvestigationRepository {
    List<Investigation> findAll();
    Investigation save(Investigation investigation);

    Investigation update(Investigation investigation);

    Investigation findById(Long id);
}
