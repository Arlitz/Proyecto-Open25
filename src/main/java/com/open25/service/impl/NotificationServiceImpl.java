package com.open25.service.impl;

import com.open25.model.Notification;
import com.open25.repository.NotificationRepository;
import com.open25.service.NotificationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public List<Notification> findAll() {
        return notificationRepository.findAll();
    }

    @Override
    public Notification findById(Long id) {
        return notificationRepository.findById(id).orElse(null);
    }

    @Override
    public Notification save(Notification notification) {
        return notificationRepository.save(notification);
    }

    @Override
    public Notification update(Long id, Notification notification) {
        Notification existingNotification = notificationRepository.findById(id).orElse(null);

        if (existingNotification == null) {
            return null;
        }

        existingNotification.setTitle(notification.getTitle());
        existingNotification.setMessage(notification.getMessage());
        existingNotification.setNotificationType(notification.getNotificationType());
        existingNotification.setReadStatus(notification.getReadStatus());
        existingNotification.setSentDate(notification.getSentDate());
        existingNotification.setCustomer(notification.getCustomer());

        return notificationRepository.save(existingNotification);
    }

    @Override
    public void deleteById(Long id) {
        notificationRepository.deleteById(id);
    }
}