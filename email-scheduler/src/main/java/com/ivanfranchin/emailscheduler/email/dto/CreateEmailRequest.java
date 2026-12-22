package com.ivanfranchin.emailscheduler.email.dto;

import com.ivanfranchin.emailscheduler.email.model.EmailEntity;
import com.ivanfranchin.emailscheduler.email.model.EmailStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateEmailRequest(
    @NotBlank @Email String to,
    String subject,
    String body,
    @NotNull @PositiveOrZero Long delayInMillis) {

  public EmailEntity toDomain() {
    return EmailEntity.builder()
        .toEmail(to)
        .subject(subject != null ? subject : "")
        .body(body != null ? body : "")
        .delayInMillis(delayInMillis)
        .status(delayInMillis == 0 ? EmailStatus.IMMEDIATE : EmailStatus.PENDING)
        .build();
  }
}
