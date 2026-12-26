package com.medimartus.app.repository;


import com.medimartus.app.entity.NewsletterSubscriptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NewsletterSubscriptionRepository extends JpaRepository<NewsletterSubscriptionEntity, Long> {
    Optional<NewsletterSubscriptionEntity> findByEmailIgnoreCase(String email);
}
