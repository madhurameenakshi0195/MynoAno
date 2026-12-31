
package com.mynoano.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@Primary
@Profile("!dev")
public class ResendOtpSender implements OtpSender {

    @Value("${resend.api-key}")
    private String apiKey;

    @Value("${resend.sender-email}")
    private String senderEmail;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void send(String email, String code) {

        String url = "https://api.resend.com/emails";

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(apiKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        String message =
                "Your MynoAno verification code is: " + code
                        + "\n\nThis code is valid for a limited time. "
                        + "Do not share it with anyone.";

        Map<String, Object> body = Map.of(
                "from", senderEmail,
                "to", List.of(email),
                "subject", "Your MynoAno verification code",
                "text", message
        );

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        restTemplate.postForEntity(
                url,
                request,
                String.class
        );
    }
}
