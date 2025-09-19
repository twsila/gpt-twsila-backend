package com.twsila.common.exception_handler.entity.messages;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name="general_response_details")
public class GeneralResponseDetails {

    @EmbeddedId
    private GeneralResponseDetailsPK id;

    @Column(name = "message", nullable = false)
    private String message;
}
