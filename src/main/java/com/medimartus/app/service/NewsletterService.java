package com.medimartus.app.service;

import com.medimartus.app.dto.newsletter.NewsletterSubscribeResponse;
import com.medimartus.app.entity.NewsletterSubscriptionEntity;
import com.medimartus.app.repository.NewsletterSubscriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NewsletterService {

    private final NewsletterSubscriptionRepository subscriptionRepository;

    public NewsletterService(NewsletterSubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    @Transactional
    public NewsletterSubscribeResponse subscribe(String rawEmail, Long userId) {
        String normalizedEmail = rawEmail.trim().toLowerCase();

        NewsletterSubscriptionEntity subscription = subscriptionRepository
                .findByEmailIgnoreCase(normalizedEmail)
                .orElseGet(() -> {
                    NewsletterSubscriptionEntity newSub = new NewsletterSubscriptionEntity();
                    newSub.setEmail(normalizedEmail);
                    return newSub;
                });

        subscription.setIsActive(true);
        if (userId != null) {
            subscription.setUserId(userId);
        }

        subscriptionRepository.save(subscription);

        return new NewsletterSubscribeResponse("Thanks for subscribing to MediMartUs updates.");
    }
}
