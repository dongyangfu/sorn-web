package com.lvdouwanzi.pojo.common;

/**
 * 异常抽象类，异常返回值处理使用
 *
 */
public interface IBaseException {

    /**
     * 返回码
     * @return
     */
    Integer getCode();

    /**
     * 返回值信息
     * @return
     */
    String getMsg();

}
