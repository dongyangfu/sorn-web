package com.lvdouwanzi.common.advice;

import com.lvdouwanzi.pojo.common.ResponseResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.MethodParameter;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.AbstractJackson2HttpMessageConverter;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

/**
 * @author: fudongyang
 * @createTime: 2022年06月10日 09:39:00
 * @Description: 将Controller的returnValue(entity类型的返回值 （ 不包括String ）)转换成RespData,
 * 只能通过ControllerAdvice注解加入，目前springmvc 不支持其他方式加入
 */
@ControllerAdvice(basePackages = "com.lvdouwanzi.controller")
@Order(1)
public class ObjectResponseBodyAdvice implements ResponseBodyAdvice<Object> {

    private static final Logger LOG = LoggerFactory.getLogger(ObjectResponseBodyAdvice.class);

    public ObjectResponseBodyAdvice() {
        LOG.info("ObjectResponseBodyAdvice init");
    }

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return AbstractJackson2HttpMessageConverter.class.isAssignableFrom(converterType);
    }

    @Override
    @Nullable
    public Object beforeBodyWrite(@Nullable Object body, MethodParameter returnType,
                                  MediaType contentType, Class<? extends HttpMessageConverter<?>> converterType,
                                  ServerHttpRequest request, ServerHttpResponse response) {

        MappingJacksonValue container = getOrCreateContainer(body);
        beforeBodyWriteInternal(container, contentType, returnType, request, response);
        return container;
    }

    private MappingJacksonValue getOrCreateContainer(Object body) {
        return (body instanceof MappingJacksonValue ? (MappingJacksonValue) body : new MappingJacksonValue(body));
    }

    private void beforeBodyWriteInternal(MappingJacksonValue bodyContainer, MediaType contentType, MethodParameter returnType, ServerHttpRequest request, ServerHttpResponse response) {
        Object returnValue = bodyContainer.getValue();
        if (returnValue instanceof ResponseResult) {
            return;
        }

        ResponseResult<Object> respData = new ResponseResult<>(returnValue);
        bodyContainer.setValue(respData);
    }
}
