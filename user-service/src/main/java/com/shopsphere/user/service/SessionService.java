package com.shopsphere.user.service;

import com.shopsphere.user.entities.Session;
import com.shopsphere.user.entities.User;
import com.shopsphere.user.repositories.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {

    private static final int SESSION_LIMIT = 2;

    private final SessionRepository sessionRepository;

    @Transactional
    public void generateNewSession(User user, String refreshToken) {
        List<Session> userSessions = sessionRepository.findByUser(user);
        if (userSessions.size() >= SESSION_LIMIT) {
            userSessions.sort(Comparator.comparing(Session::getLastUsedAt));
            Session leastRecentlyUsedSession = userSessions.getFirst();
            sessionRepository.delete(leastRecentlyUsedSession);
        }

        Session newSession = Session.builder()
            .user(user)
            .refreshToken(refreshToken)
            .build();
        sessionRepository.save(newSession);
    }

    @Transactional
    public void validateSession(String refreshToken) {
        Session session = sessionRepository.findByRefreshToken(refreshToken)
            .orElseThrow(() -> new SessionAuthenticationException("Session not found, please log in again"));
        session.setLastUsedAt(LocalDateTime.now());
        sessionRepository.save(session);
    }
}
