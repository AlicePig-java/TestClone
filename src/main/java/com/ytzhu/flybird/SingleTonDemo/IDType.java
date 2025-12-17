package com.ytzhu.flybird.SingleTonDemo;

public enum IDType {
    INCRMENTAL,//递增ID
    UUID,   //UUID
    SNOWFLLAKE, //雪花算法
    TIMESTAMP_RANDOM //时间戳 + 随机数字
}
