package com.hmdp.utils;

/**
 * 常量设置
 */
public class RedisConstants {
    //key前缀
    public static final String LOGIN_CODE_KEY = "login:code:";
    //验证码有效期5分钟
    public static final Long LOGIN_CODE_TTL = 5L;
    //token前缀
    public static final String LOGIN_USER_KEY = "login:token:";
    //token有效期120分钟
    public static final Long LOGIN_USER_TTL = 120L;
    //cache空值有效期
    public static final Long CACHE_NULL_TTL = 2L;
    //cache有效期
    public static final Long CACHE_SHOP_TTL = 30L;
    //商品缓存前缀
    public static final String CACHE_SHOP_KEY = "cache:shop:";
    //商品种类缓存前缀
    public static final String CACHE_TYPE_KEY = "login:type";
    //互斥锁前缀
    public static final String LOCK_SHOP_KEY = "lock:shop:";
    //互斥锁过期时间
    public static final Long LOCK_SHOP_TTL = 10L;

    public static final String SECKILL_STOCK_KEY = "seckill:stock:";
    //点赞前缀
    public static final String BLOG_LIKED_KEY = "blog:liked:";
    //共同关注
    public static final String FOLLOWS_KEY = "follows:";
    //推送粉丝
    public static final String FEED_KEY = "feed:";
    //附近商铺
    public static final String SHOP_GEO_KEY = "shop:geo:";
    //用户签到
    public static final String USER_SIGN_KEY = "sign:";
}
