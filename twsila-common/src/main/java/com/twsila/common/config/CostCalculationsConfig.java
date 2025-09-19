package com.twsila.common.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class CostCalculationsConfig {
    @Value("${app.cost-calculations.twsila-commission-for-driver-and-bo}")
    private Double twsilaCommissionForDriverAndBO;
    @Value("${app.cost-calculations.twsila-commission-for-passenger}")
    private Double twsilaCommissionForPassenger;
    @Value("${app.cost-calculations.VAT-for-driver-and-bo}")
    private Double vatForDriverAndBo;
    @Value("${app.cost-calculations.VAT-for-passenger}")
    private Double vatForPassenger;
}
