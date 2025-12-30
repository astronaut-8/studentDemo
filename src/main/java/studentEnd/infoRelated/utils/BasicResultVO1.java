package studentEnd.infoRelated.utils;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;




@Getter
@ToString(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public final class BasicResultVO1<T> {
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

    public BasicResultVO1(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public BasicResultVO1(RespStatusEnum1 code) {
        this(code, null);
    }

    public BasicResultVO1(RespStatusEnum1 code, T data) {
        this(code, code.getMsg(), data);
    }

    public BasicResultVO1(RespStatusEnum1 code, String msg, T data) {
        this.code = code.getCode();
        this.msg = msg;
        this.data = data;
    }



    /**
     * @return 默认成功响应
     */
    public static BasicResultVO1<Void> success() {
        return new BasicResultVO1<>(RespStatusEnum1.SUCCESS);
    }

    /**
     * 自定义信息的成功响应
     * <p>通常用作插入成功等并显示具体操作通知如: return BasicResultVO.success("发送信息成功")</p>
     *
     * @param msg 信息
     * @return 自定义信息的成功响应
     */
    public static <T> BasicResultVO1<T> success(String msg) {
        return new BasicResultVO1<>(RespStatusEnum1.SUCCESS, msg, null);
    }

    /**
     * 带数据的成功响应
     *
     * @param data 数据
     * @return 带数据的成功响应
     */
    public static <T> BasicResultVO1<T> success(T data) {
        return new BasicResultVO1<>(RespStatusEnum1.SUCCESS, data);
    }

    public static <T> BasicResultVO1<T> success(String msg, T data) {
        return new BasicResultVO1<>(RespStatusEnum1.SUCCESS, data);
    }

    /**
     * @return 默认失败响应
     */
    /*public static <T> BasicResultVO<T> fail() {
        return new BasicResultVO<>(
                RespStatusEnum.FAIL,
                RespStatusEnum.FAIL.getMsg(),
                null
        );
    }*/

    /**
     * 自定义错误信息的失败响应
     *
     * @param msg 错误信息
     * @return 自定义错误信息的失败响应
     */
    public static <T> BasicResultVO1<T> fail(String msg) {
        return fail(RespStatusEnum1.FAIL,msg);
    }

    /**
     * 自定义状态的失败响应
     *
     * @param code 状态
     * @return 自定义状态的失败响应
     */
    public static <T> BasicResultVO1<T> fail(RespStatusEnum1 code) {
        return fail(code);
    }

    /**
     * 自定义状态和信息的失败响应
     *
     * @param code 状态
     * @param msg    信息
     * @return 自定义状态和信息的失败响应
     */
    public static <T> BasicResultVO1<T> fail(RespStatusEnum1 code, String msg) {
        return new BasicResultVO1<>(code, msg, null);
    }

}
