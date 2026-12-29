package com.finalproject.document.management.repository.interfaces;

import com.finalproject.document.management.model.Taxonomy;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaxonomyRepository {
    List<Taxonomy> findAll();
    Taxonomy save(Taxonomy taxonomy);

    Taxonomy update(Taxonomy taxonomy);

    Taxonomy findById(Long id);

}
