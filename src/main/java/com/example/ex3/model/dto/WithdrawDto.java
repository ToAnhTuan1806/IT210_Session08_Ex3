package com.example.ex3.model.dto;

import com.example.ex3.validation.MultipleOfTenThousand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class WithdrawDto {
    @NotNull(message = "So tien khong duoc de trong")
    @Min(value = 50000, message = "So tien phai >= 50.000")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
