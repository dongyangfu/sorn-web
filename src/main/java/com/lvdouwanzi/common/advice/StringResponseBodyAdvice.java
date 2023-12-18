package com.lvdouwanzi.common.advice;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.lvdouwanzi.pojo.common.ResponseResult;
import org.springframework.core.MethodParameter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.nio.charset.StandardCharsets;

/**
 * @author: vfudongyang
 * @createTime: 2022年06月10日 09:39:00
 * @Description: 将Controller的returnValue(仅仅String ）)转换成RespData,
 * 只能通过ControllerAdvice注解加入，目前springmvc 不支持其他方式加入
 */
@ControllerAdvice(basePackages = "com.lvdouwanzi.controller")
@Order(1)
public class StringResponseBodyAdvice implements ResponseBodyAdvice {

    ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean supports(MethodParameter returnType, Class converterType) {
        return StringHttpMessageConverter.class.isAssignableFrom(converterType);
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        MediaType jsonType = new MediaType(MediaType.APPLICATION_JSON, StandardCharsets.UTF_8);
        HttpHeaders headers = response.getHeaders();
        headers.setContentType(jsonType);
        try {
            return objectMapper.writeValueAsString(new ResponseResult(body));
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return body;
    }
}

