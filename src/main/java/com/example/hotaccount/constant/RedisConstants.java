package com.example.hotaccount.constant;

/**
 * Redis常量类
 *
 * @author huahai
 */
public final class RedisConstants {
    
    /**
     * 私有构造函数，防止实例化
     */
    private RedisConstants() {
        throw new IllegalStateException("Constant class");
    }

    /**
     * 流量前缀
     */
    public static final String TRAFFIC_PREFIX = "traffic:";

    /**
     * 热点账户Redis锁
     */
    public static final String HOT_ACCOUNT_LOCK = "hotAccountRedisLock";

    /**
     * 热点账户key前缀
     */
    public static final String HOT_ACCOUNT_KEY_PREFIX = "hotAccountKey:";

    /**
     * Redis锁超时时间（秒）
     */
    public static final int LOCK_TIMEOUT_SECONDS = 10;

    /**
     * 热点账户缓存时间（分钟）
     */
    public static final int HOT_ACCOUNT_CACHE_MINUTES = 11;
} 