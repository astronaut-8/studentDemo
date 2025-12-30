package studentEnd.infoRelated.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;


    /**
     * 全局响应状态枚举
     */
    @Getter
    @ToString
    @AllArgsConstructor
    public enum RespStatusEnum1 {

        /**
         * 错误
         */
        ERROR_500("500","操作失败"),
        ERROR_400("error","操作失败"),
        SUCCESS_200("ok","详情信息如下："),

        /**
         * OK：操作成功
         */
        SUCCESS(SUCCESS_200.code, "所有信息已展示"),
        FAIL(ERROR_400.code,"操作失败"),


        /**
         * 客户端
         */
        CLIENT_BAD_PARAMETERS("A0001","111"),

        /**
         * 系统
         */
        SERVICE_ERROR("B0001","111"),
        RESOURCE_NOT_FOUND("B0404","111"),


        ;

        /**
         * 响应状态
         */
        private String code;
        /**
         * 响应编码
         */
        private String msg;
    }

