package io.xxjlpt.common.utils;

import com.alibaba.fastjson.JSON;

import java.util.List;

/**
 * @author wyf
 * @date 2022/1/25 15:37
 */
public  class JsonUtils {


    public static List<String> JsonToList(String jsonString){

        List<String> list = JSON.parseArray(jsonString, String.class);
        return list;
    }
}
