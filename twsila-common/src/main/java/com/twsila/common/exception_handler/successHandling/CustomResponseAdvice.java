package com.twsila.common.exception_handler.successHandling;

import com.google.gson.Gson;
import com.twsila.common.exception_handler.ErrorResponse;
import com.twsila.common.exception_handler.ResponseType;
import com.twsila.common.exception_handler.entity.messages.GeneralResponseDetails;
import com.twsila.common.exception_handler.repository.GeneralResponseRepository;
import com.twsila.common.model.SuccessResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.RequestBodyAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;


@ControllerAdvice
@RequiredArgsConstructor
public class CustomResponseAdvice implements ResponseBodyAdvice<Object>, RequestBodyAdvice {
    Logger logger = LoggerFactory.getLogger(CustomResponseAdvice.class);
    private final GeneralResponseRepository successMessageRepository;
    public static String language = "en";
    private List<GeneralResponseDetails> successMessages;
    public Optional<GeneralResponseDetails> findByCodeAndLanguage(final String code, final String language) {
        return successMessages
                .stream()
                .filter(ed -> ed.getId().getCode().equals(code) &&
                        ed.getId().getLanguage().equals(language)).findFirst();
    }
    @Override
    public boolean supports(@NonNull MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @PostConstruct
    private void cacheSuccessMessages() {
        successMessages = successMessageRepository.findByIdResponseType(ResponseType.SUCCESS);
    }
    @Override
    @SneakyThrows
    public Object beforeBodyWrite(Object body, @NonNull MethodParameter returnType, @NonNull MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        String language = request.getHeaders().getFirst("Accept-Language");
        if (language == null) language = "en";

        if (body instanceof ErrorResponse) return body;

        String formattedDate = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(new Date());

        SuccessResponse.SuccessResponseBuilder builder = SuccessResponse.builder()
                .success(true)
                .dateTime(formattedDate);

        if (body instanceof SuccessResponse successBody) {
            builder.result(successBody.getResult())
                    .successCode(successBody.getSuccessCode())
                    .message(findByCodeAndLanguage(successBody.getSuccessCode(), language)
                            .map(GeneralResponseDetails::getMessage).orElse(null));
        } else {
            builder.result(body);
        }
        return builder.build();
    }

    @Override
    public boolean supports(MethodParameter methodParameter, Type targetType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    public HttpInputMessage beforeBodyRead(HttpInputMessage inputMessage, MethodParameter parameter, Type targetType, Class<? extends HttpMessageConverter<?>> converterType) throws IOException {
        return inputMessage;
    }

    @Override
    public Object afterBodyRead(Object body, HttpInputMessage inputMessage, MethodParameter parameter, Type targetType, Class<? extends HttpMessageConverter<?>> converterType) {
        // Here you can access and potentially modify the body
        logger.info("Request body: \n" + new Gson().toJson(body));
        return body;
    }

    @Override
    public Object handleEmptyBody(Object body, HttpInputMessage inputMessage, MethodParameter parameter, Type targetType, Class<? extends HttpMessageConverter<?>> converterType) {
        return body;
    }
}
