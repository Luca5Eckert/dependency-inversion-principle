package com.dip;

import com.dip.domain.RecuperadorSenha;
import com.dip.domain.port.NotificationService;
import com.dip.infra.EmailService;
import com.dip.infra.SmsService;

public class Main {

    public static void main(String[] args) {
        NotificationService notificationService;

        boolean condicao = Math.random() > 0.5;

        if(condicao) {
            notificationService = new EmailService();
        } else {
            notificationService = new SmsService();
        }

        RecuperadorSenha recuperadorSenha = new RecuperadorSenha(notificationService);

    }

}
