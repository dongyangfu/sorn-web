package com.lvdouwanzi.pojo.req;

import com.lvdouwanzi.pojo.common.PageParam;

public class CommentReq extends PageParam {
    private Long newId;

    private String content;


    public Long getNewId() {
        return newId;
    }

    public void setNewId(Long newId) {
        this.newId = newId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
