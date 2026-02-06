package com.dip.infra;

import com.dip.domain.port.NotificationService;

public class SmsService implements NotificationService {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviado por sms: " + mensagem);
    }
}
