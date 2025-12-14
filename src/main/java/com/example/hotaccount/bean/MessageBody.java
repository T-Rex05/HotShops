package com.example.hotaccount.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MessageBody {

    // 消息id
    private String messageId;
    // body组装时间
    private long timestamp;
    // 来源 附加信息
    private String msgSource;
    // overload
    private Object data;


    public MessageBody(String msgKey,Object data,String msgSource){
        this.messageId = msgKey;
        this.data = data;
        this.msgSource = msgSource;
        this.timestamp = System.currentTimeMillis();
    }
} 