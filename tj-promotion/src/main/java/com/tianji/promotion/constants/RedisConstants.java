package com.tianji.promotion.constants;

/**
 * <p>
 * 促销服务Redis常量
 * </p>
 *
 * @author shunrai
 * @since 2026-12-04
 */
public interface RedisConstants {

    /**
     * 兑换码全局自增序列号的key
     */
    String COUPON_CODE_SERIAL_KEY = "coupon:code:serial";

    /**
     * 优惠券id与兑换码最大序列号的映射key，ZSet结构：member为优惠券id，score为兑换码最大序列号
     */
    String COUPON_RANGE_KEY = "coupon:code:range";
}