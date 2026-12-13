package com.common_utils;

import org.springframework.stereotype.Component;

@Component
public class ClientIp {

    private static final ThreadLocal<String> HOLDER = new ThreadLocal<>();
    public static void setIp(String ip){
        HOLDER.set(ip);
    }
    public static String getIp(){
        return HOLDER.get();
    }

    public static void removeIp(){
        HOLDER.remove();
    }
}
