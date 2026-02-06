package com.dip.infra;

import com.dip.domain.port.NotificationService;

public class EmailService implements NotificationService {


    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando E-mail SMTP: " + mensagem);
    }

}
