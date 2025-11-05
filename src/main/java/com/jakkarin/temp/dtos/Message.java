package com.jakkarin.temp.dtos;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Message {

    @JsonAlias("body") 
    // @JsonProperty("body") // รับเข้ามาเป็นยังไงส่งออกไปแบบนั้น
    private String content;

    public Message(String content){
        this.content = content;
    }

    public String getContent(){
        return content;
    }

    public void setContent(String content){
        this.content = content;
    }
}
