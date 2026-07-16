package com.open25.service;

import com.open25.model.Notification;
import java.util.List;

public interface NotificationService {

    List<Notification> findAll();

    Notification findById(Long id);

    Notification save(Notification notification);

    Notification update(Long id, Notification notification);

    void deleteById(Long id);
}