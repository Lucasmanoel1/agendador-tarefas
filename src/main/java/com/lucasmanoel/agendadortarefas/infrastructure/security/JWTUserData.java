package com.lucasmanoel.agendadortarefas.infrastructure.security;

import lombok.Builder;

@Builder
public record JWTUserData(Long userId, String email) {
}
