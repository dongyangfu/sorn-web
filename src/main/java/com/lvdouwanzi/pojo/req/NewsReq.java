package com.lvdouwanzi.pojo.req;

import com.lvdouwanzi.pojo.req.common.PageLimit;

public class NewsReq extends PageLimit {

    private Long id;

    private Long publishUserId;

    private String receiveName;

    private String receiveArea;

    private String receiveMobile;

    private String content;

    private String contentImgUrls;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPublishUserId() {
        return publishUserId;
    }

    public void setPublishUserId(Long publishUserId) {
        this.publishUserId = publishUserId;
    }

    public String getReceiveName() {
        return receiveName;
    }

    public void setReceiveName(String receiveName) {
        this.receiveName = receiveName;
    }

    public String getReceiveArea() {
        return receiveArea;
    }

    public void setReceiveArea(String receiveArea) {
        this.receiveArea = receiveArea;
    }

    public String getReceiveMobile() {
        return receiveMobile;
    }

    public void setReceiveMobile(String receiveMobile) {
        this.receiveMobile = receiveMobile;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContentImgUrls() {
        return contentImgUrls;
    }

    public void setContentImgUrls(String contentImgUrls) {
        this.contentImgUrls = contentImgUrls;
    }
}
