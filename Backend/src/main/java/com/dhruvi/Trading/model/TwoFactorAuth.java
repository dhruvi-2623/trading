package com.dhruvi.Trading.model;
import com.dhruvi.Trading.domain.VerificationType;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class TwoFactorAuth {
    private boolean isEnabled = false;
    private VerificationType sendTo;
} 
