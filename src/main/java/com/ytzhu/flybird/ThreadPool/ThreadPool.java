package com.ytzhu.flybird.ThreadPool;

import java.util.concurrent.*;

public class ThreadPool {
    //线程池的核心参数有哪些？ 自定义线程池
    /*
    核心线程数
    最大线程数
    线程空闲时间
    线程空闲时间单位
    工作队列
    拒绝策略
    线程工厂
     */
    public static ThreadPoolExecutor getThreadPoolExecutor(){
        //自定义线程池
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
                10,
                20,
                1000,
                TimeUnit.MILLISECONDS,
                new ArrayBlockingQueue<>(100),
                new ThreadFactory() {
                    @Override
                    public Thread newThread(Runnable r) {
                        return new Thread(r);
                    }
                },
                new RejectedExecutionHandler() {
                    @Override
                    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
                        System.out.println("自定义任务拒绝策略");
                    }
                }
        );
        return threadPoolExecutor;
    }
    public static volatile int count = 0;
    public static void main(String[] args) {
/*
        ExecutorService executorService = Executors.newCachedThreadPool();
        executorService.submit(new Runnable() {
            @Override
            public void run() {
                System.out.println("hello world");
            }
        });
*/

        ThreadPoolExecutor threadPoolExecutor = ThreadPool.getThreadPoolExecutor();
        for(int i = 0;i < 100; i ++) {

            final int newI = i;
            threadPoolExecutor.submit(new Runnable() {
                @Override
                public void run() {
                    System.out.println(Thread.currentThread().getName() + "hello world" + newI);
                     count ++;
                }
            });
        }
        try {
            //等待所有任务完成
            if(!threadPoolExecutor.awaitTermination(1000, TimeUnit.MILLISECONDS)) {
                System.out.println(count);
                threadPoolExecutor.shutdownNow();
            }
        } catch (InterruptedException e){
            threadPoolExecutor.shutdown();
        }
    }

    /*
    java八大基本数据类型有哪些
    byte - Byte
    long - Long
    short  - Short
    int - Integer
    char - Character
    boolean - Boolean
    float - Float
    double - Double
     */

    /*
    面向对象设计的七大原则
    里氏替换原则 任何父类出现的地方都可以被子类替代
    单一职责原则 一个类只有一个职责
    依赖倒置原则 将接口和方法抽象出来，解耦
    迪米特原则 最少知识原则，尽量减少类之间的依赖关系
    开闭原则 对修改关闭，对扩展开放
    接口隔离原则
    合成复用原则
     */


}
