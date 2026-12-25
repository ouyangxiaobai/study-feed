/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.common.response;

import io.xxjlpt.modules.admin.entity.AppUserEntity;
import io.xxjlpt.modules.admin.entity.MessageEntity;
import lombok.Data;

import java.io.Serializable;

/**
 * @author wyf
 * @date 2022/1/28 16:47
 */
@Data
public class ChatMessageListResponse implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer count;

    private AppUserEntity userInfo;

    private MessageEntity msg;
}
