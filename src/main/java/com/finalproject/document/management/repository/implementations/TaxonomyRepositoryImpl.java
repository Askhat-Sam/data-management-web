package com.finalproject.document.management.repository.implementations;

import com.finalproject.document.management.model.Taxonomy;
import com.finalproject.document.management.repository.interfaces.TaxonomyRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
@Transactional
@Repository
public class TaxonomyRepositoryImpl implements TaxonomyRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public TaxonomyRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Taxonomy> findAll() {
        return null;
    }

    @Override
    public Taxonomy save(Taxonomy taxonomy) {
        return null;
    }

    @Override
    public Taxonomy update(Taxonomy taxonomy) {
        return null;
    }

    @Override
    public Taxonomy findById(Long id) {
        return null;
    }
}
