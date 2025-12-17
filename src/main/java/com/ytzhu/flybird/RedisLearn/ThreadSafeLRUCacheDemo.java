package com.ytzhu.flybird.RedisLearn;

import org.springframework.data.redis.core.RedisTemplate;

import java.util.Map;
import java.util.stream.Collectors;

public class ThreadSafeLRUCacheDemo {
//    public static RedisTemplate redisTemplate;
    private static  ThreadSafeLRUCache<String,Object> cache = new ThreadSafeLRUCache<>(10);
    public static void main(String[] args) {
/*        //从数据库中获取一些数据预热到缓存中 预热Top10的商品数据
        String[] ids = {"1","2","3","4","5","6","7","8","9","10","2","3","4","5","6","7","8","9","10"};
        for(String id:ids){
            //同时放入LRU算法中
            cache.put(id,"product:"+id );
        }
        System.out.println("缓存中数据的个数：" + cache.size());
        System.out.println("缓存中的数据：");
        for (Map.Entry<String, Object> stringObjectEntry : cache.entrySet()) {
            System.out.println(stringObjectEntry.getKey()+"--"+stringObjectEntry.getValue());
        }*/
        System.out.println("LRU算法测试");
        testLRU();
    }



    public static void testLRU() {
        System.out.println("创建容量为3的LRU缓存");
        ThreadSafeLRUCache<String, String> safeLRUCache = new ThreadSafeLRUCache<>(3);

        //添加元素
        safeLRUCache.put("1","1");
        safeLRUCache.put("2","2");
        safeLRUCache.put("3","3");
        System.out.println("添加元素后的缓存内存：" + safeLRUCache);
        //访问元素
        System.out.println("访问元素：" + safeLRUCache.get("1"));
        System.out.println("访问元素1后的缓存内存：" + safeLRUCache);
        System.out.println();
        System.out.println("添加元素：4");
        safeLRUCache.put("4","4");
        System.out.println("添加元素4后的缓存内存：" + safeLRUCache);

    }
}
