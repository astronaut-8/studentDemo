package studentEnd.login.utils;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;


    @Getter
    @ToString(callSuper = true)
    @AllArgsConstructor
    @NoArgsConstructor
    public final class BasicResultVO<T> {
        /**
         * 响应状态
         */
        private String code;

        /**
         * 响应编码
         */
        private String msg;

        /**
         * 返回数据
         */
        private T data;

        private  String token;


        public BasicResultVO(String code, String msg) {
            this.code = code;
            this.msg = msg;
        }

        public BasicResultVO(RespStatusEnum code) {
            this(code, null);
        }

        public BasicResultVO(RespStatusEnum code, T data) {
            this(code, code.getMsg(), data);
        }

        public BasicResultVO(RespStatusEnum code, String msg, T data) {
            this.code = code.getCode();
            this.msg = msg;
            this.data = data;
        }
        public BasicResultVO(RespStatusEnum code, String msg,String token) {
            this.code = code.getCode();
            this.msg = msg;
            this.token = token;
        }

        /**
         * @return 默认成功响应
         */
        public static BasicResultVO<Void> success() {
            return new BasicResultVO<>(RespStatusEnum.SUCCESS);
        }

        /**
         * 自定义信息的成功响应
         * <p>通常用作插入成功等并显示具体操作通知如: return BasicResultVO.success("发送信息成功")</p>
         *
         * @param msg 信息
         * @return 自定义信息的成功响应
         */
        public static <T> BasicResultVO<T> success(String msg) {
            return new BasicResultVO<>(RespStatusEnum.SUCCESS, msg, null);
        }

        /**
         * 带数据的成功响应
         *
         * @param data 数据
         * @return 带数据的成功响应
         */
        public static <T> BasicResultVO<T> success(T data) {
            return new BasicResultVO<>(RespStatusEnum.SUCCESS, data);
        }

        public static <T> BasicResultVO<T> success(String msg, String token) {
            return new BasicResultVO<>(RespStatusEnum.SUCCESS,msg,token);
        }

        /**
         * @return 默认失败响应
         */
        public static <T> BasicResultVO<T> fail() {
            return new BasicResultVO<>(
                    RespStatusEnum.FAIL,
                    RespStatusEnum.FAIL.getMsg(),
                    null
            );
        }

        /**
         * 自定义错误信息的失败响应
         *
         * @param msg 错误信息
         * @return 自定义错误信息的失败响应
         */
        public static <T> BasicResultVO<T> fail(String msg) {
            return fail(RespStatusEnum.FAIL, msg);
        }

        /**
         * 自定义状态的失败响应
         *
         * @param code 状态
         * @return 自定义状态的失败响应
         */
        public static <T> BasicResultVO<T> fail(RespStatusEnum code) {
            return fail(code, code.getMsg());
        }

        /**
         * 自定义状态和信息的失败响应
         *
         * @param code 状态
         * @param msg    信息
         * @return 自定义状态和信息的失败响应
         */
        public static <T> BasicResultVO<T> fail(RespStatusEnum code, String msg) {
            return new BasicResultVO<>(code, msg, null);
        }

    }

