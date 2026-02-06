package com.dip.domain;

import com.dip.domain.port.NotificationService;

public class RecuperadorSenha {

    private final NotificationService notificationService;

    public RecuperadorSenha(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void recuperar() {
        String link = "http: /techstore.com/reset?token=123";
        notificationService.enviarNotificacao("Clique no link para resetar sua senha: " + link);
    }

}
