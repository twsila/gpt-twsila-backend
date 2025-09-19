package com.twsila.common.exception_handler.entity.messages;

import com.twsila.common.exception_handler.ResponseType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class GeneralResponseDetailsPK implements Serializable {

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "language")
    private String language;

    @NotNull
    private ResponseType responseType;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GeneralResponseDetailsPK that = (GeneralResponseDetailsPK) o;
        return Objects.equals(code, that.code) &&
                Objects.equals(language, that.language) &&
                Objects.equals(responseType, that.responseType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, language, responseType);
    }
}
