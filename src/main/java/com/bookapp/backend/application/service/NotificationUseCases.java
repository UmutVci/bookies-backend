package com.bookapp.backend.application.service;

import com.bookapp.backend.domain.model.notification.Notification;
import com.bookapp.backend.domain.model.notification.NotificationType;
import com.bookapp.backend.domain.ports.in.INotificationService;
import com.bookapp.backend.domain.ports.out.INotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotificationUseCases implements INotificationService {

    private final INotificationRepository notificationRepository;

    @Override
    public Notification create(Notification notification) {
        return notificationRepository.save(notification);
    }

    @Override
    public List<Notification> getAll() {
        return notificationRepository.findAll();
    }

    @Override
    public Optional<Notification> getById(Long id) {
        return notificationRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        notificationRepository.deleteById(id);
    }

    @Override
    public Notification update(Long id, Notification notification) {
        return notificationRepository.update(notification, id);
    }

    @Override
    public List<Notification> findAllByReceiverId(Long receiverId) {
        return notificationRepository.findAllByReceiverId(receiverId);
    }

    @Override
    public void createFollowUserNotification(Long senderId, Long receiverId) {
        Notification n = new Notification(senderId, receiverId, NotificationType.FOLLOW_USER, senderId.toString(), false);
        notificationRepository.save(n);
    }

    @Override
    public void createLikeReviewNotification(Long senderId, Long receiverId, String reviewId) {
        Notification n = new Notification(senderId, receiverId, NotificationType.LIKE_REVIEW, reviewId, false);
        notificationRepository.save(n);
    }

    @Override
    public void createFollowListNotification(Long senderId, Long receiverId, String listId) {
        Notification n = new Notification(senderId, receiverId, NotificationType.FOLLOW_LIST, listId, false);
        notificationRepository.save(n);
    }

    @Override
    public void createLikeCommentNotification(Long senderId, Long receiverId, String commentId) {
        Notification n = new Notification(senderId, receiverId, NotificationType.LIKE_COMMENT, commentId, false);
        notificationRepository.save(n);
    }
}