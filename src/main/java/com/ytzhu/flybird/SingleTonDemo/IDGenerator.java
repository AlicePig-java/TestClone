package com.ytzhu.flybird.SingleTonDemo;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class IDGenerator {
    //自定义ID生成器（全局唯一,可以指定生成策略)
    private static  volatile  IDGenerator instance = null;

    private IDGenerator(){
        //空参构造方法
        System.out.println("IDGenerator 初始化");
        try {
            initialize();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }


    private static IDGenerator getInstance() {
        //双重检查懒汉式加载
        if(instance == null) {
            synchronized (IDGenerator.class) {
                if (instance == null) {
                    //双重检查是否为空，防止其他线程拿到锁已经创建
                    instance = new IDGenerator();
                }
            }
        }
        return instance;
    }

    //递增ID 计时器
    private final AtomicLong incrementalCounter = new AtomicLong(0);

    //雪花ID参数
    private static final long START_TIMESTAMP = 1609459200000L;
    private static final long WORKER_ID_BTS = 5L;
    private static final long SEQUENCE_BITS = 12L;
    private static final long DATACENTER_ID_BITS = 5L;

    private static final long MAX_WORKER_ID = ~(-1L << WORKER_ID_BTS); // 5
    private static final long MAX_DATACENTER_ID = ~(-1L << DATACENTER_ID_BITS); // 5

    private static final long WORKER_ID_SHIFT = SEQUENCE_BITS;// 12
    private static final long DATACENTER_ID_SHIFT = SEQUENCE_BITS + WORKER_ID_BTS; // 10
    private static final long TIMESTAMP_SHIFT = SEQUENCE_BITS + WORKER_ID_BTS + DATACENTER_ID_BITS; // 17
    private static final long SEQUENCE_MASK = ~(-1L << SEQUENCE_BITS);  // 4095


    private long sequence = 0L;
    private long lastTimeStamp = -1L;


    private final long workerId = 1L;
    private final long datacenterId = 1L;
     private void initialize() throws IllegalAccessException {
        //验证是否法
        if(workerId > MAX_WORKER_ID || workerId < 0L) {
            throw new IllegalAccessException("workId 不合法");
        }

        if(datacenterId > MAX_DATACENTER_ID || datacenterId < 0L){
            throw new IllegalAccessException("datacenterId 不合法");
        }

         System.out.println("雪花算法参数： workId :" + workerId + ", datacenterId " + datacenterId);
    }



    public String generatorId(){
         //默认使用雪花ID
        return generatorId(IDType.SNOWFLLAKE);
    }

    public String generatorId(IDType idType){
         switch (idType) {
             case INCRMENTAL:
                 return generatorIncrmentalId();
             case UUID:
                 return generatorUUID();
             case SNOWFLLAKE:
                 return generatorSnowflakeId();
             case TIMESTAMP_RANDOM:
                 return generatorTimeStampRandomId();
             default:
                 return generatorSnowflakeId();
         }
    }

    //同一时间只能一个线程拿到雪花ID
    public synchronized String generatorSnowflakeId(){
         //雪花ID生成

        //获取当前时间戳，检测是否时钟回拨
        long currentTimemillis = System.currentTimeMillis();
        //如果小于上一次ID生成的时间戳 则时钟回拨过
        if(currentTimemillis < lastTimeStamp) {
            throw new RuntimeException("系统时钟回退，拒绝生成雪花ID");
        }

        //如果是同一时间戳，则自增序列号
        if(currentTimemillis == lastTimeStamp) {
            sequence = (sequence + 1) & SEQUENCE_MASK;
            //如果序列溢出
            if(sequence == 0) {
                currentTimemillis = waiNextMillis(lastTimeStamp);
            }
        } else {
            //时间戳改变，序列号重置
            sequence = 0;
        }
        //记录生成ID的时间戳
        lastTimeStamp = currentTimemillis;
        //移位并通过运算拼到一起生成64位ID
        long snowFlakeId = ((currentTimemillis - START_TIMESTAMP) << TIMESTAMP_SHIFT) |
                (datacenterId << DATACENTER_ID_SHIFT) |
                (workerId << WORKER_ID_SHIFT) |
                sequence;
        return  String.valueOf(snowFlakeId);
    }

    private long waiNextMillis(long lastTimeStamp) {
         long currentTimemillis = System.currentTimeMillis();
         while(currentTimemillis <= lastTimeStamp) {
             currentTimemillis = System.currentTimeMillis();
         }
        return currentTimemillis;
    }


    public String generatorIncrmentalId(){
//         递增ID生成
        return String.valueOf(incrementalCounter.incrementAndGet());
    }

    public String generatorUUID(){
         //UUID生成
        return UUID.randomUUID().toString().replace("-","");
    }

    public String generatorTimeStampRandomId(){
         //时间戳 + 随机数生成
        long timestamp = System.currentTimeMillis();
        int random = new Random().nextInt(10000, 99999);
        return String.format("TSR-%d-%05d",timestamp, random);
    }


}
