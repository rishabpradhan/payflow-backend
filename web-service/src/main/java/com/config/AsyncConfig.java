package com.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

@Configuration(proxyBeanMethods = false)
@EnableAsync
public class AsyncConfig implements AsyncConfigurer {

    private static final Logger log = LoggerFactory.getLogger(AsyncConfig.class);

    @Value("${app.async.core-pool-size:8}")
    private int corePoolSize;

    @Value("${app.async.max-pool-size:32}")
    private int maxPoolSize;

    @Value("${app.async.queue-capacity:500}")
    private int queueCapacity;

    @Value("${app.async.keep-alive-seconds:60}")
    private int keepAliveSeconds;

    @Value("${app.async.await-termination-seconds:60}")
    private int terminationSeconds;

    @Override
    @Bean(name = "taskExecutor")
    public Executor getAsyncExecutor(){
        return buildExecutor("async-", corePoolSize * 2, maxPoolSize * 2, queueCapacity * 2);
    }

    @Bean(name = "ioTaskExecutor")
    public Executor ioTaskExecutor(){
        return buildExecutor("io-", corePoolSize * 2, maxPoolSize * 2, queueCapacity * 2);
    }

    public AsyncUncaughtExceptionHandler asyncUncaughtExceptionHandler(){
        return (Throwable ex, Method method, Object... params) ->
            log.error("Exceptor in async methods {} {}", method.getDeclaringClass().getSimpleName(), method.getName(), ex);
    }

    private ThreadPoolTaskExecutor buildExecutor(String prefix, int core, int max, int queue){
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setThreadNamePrefix(prefix);
        executor.setCorePoolSize(core);
        executor.setMaxPoolSize(max);
        executor.setQueueCapacity(queue);
        executor.setKeepAliveSeconds(keepAliveSeconds);
        // if thread is full run on caller thread
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(terminationSeconds);
        executor.initialize();

        return executor;
    }
}
