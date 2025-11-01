package com.kuaishou.sql.model

import com.kuaishou.framework.util.HostInfo
import com.kuaishou.infra.boot.util.WebServerUtils
import java.time.LocalDateTime

/**
 * API 接口返回值，请根据实际情况修改，公司范围内暂无相关规范
 *
 * Write the code. Change the world.
 *
 * @author trang
 */
class Message<T> private constructor(
    val status: Int,                                     // 状态码
    val message: String,                                 // 状态描述
    val data: T? = null,                                 // 实际返回的数据
    val host: String = HostInfo.getHostName(),           // host
    val port: Int = WebServerUtils.getPort(),            // port
    val timestamp: LocalDateTime = LocalDateTime.now()   // 当前时间
) {

    private constructor(result: ResultCode, message: String? = null, data: T? = null) : this(
        result.code, message ?: result.message, data
    )

    companion object {

        @JvmStatic
        fun <T> ok(): Message<T> {
            return Message(result = ResultCode.SUCCESS)
        }

        @JvmStatic
        fun <T> ok(data: T?): Message<T> {
            return Message(
                result = ResultCode.SUCCESS,
                data = data
            )
        }

        @JvmStatic
        fun <T> error(result: ResultCode): Message<T> {
            return Message(result = result)
        }

        @JvmStatic
        fun <T> error(result: ResultCode, message: String?): Message<T> {
            return Message(result = result, message = message)
        }

        @JvmStatic
        fun <T> error(result: ResultCode, data: T?): Message<T> {
            return Message(result = result, data = data)
        }

        @JvmStatic
        fun <T> error(result: ResultCode, message: String?, data: T?): Message<T> {
            return Message(result = result, message = message, data = data)
        }

    }

}
