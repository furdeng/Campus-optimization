package com.hmdp.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hmdp.entity.ShopType;
import com.hmdp.mapper.ShopTypeMapper;
import com.hmdp.service.IShopTypeService;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import static com.hmdp.utils.RedisConstants.CACHE_TYPE_KEY;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 */
@Service
public class ShopTypeServiceImpl extends ServiceImpl<ShopTypeMapper, ShopType> implements IShopTypeService {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @Override
    public List<ShopType> queryTypeList() {
        //1.从Redis查询商铺缓存
        String shopTypeJson = stringRedisTemplate.opsForValue().get(CACHE_TYPE_KEY);
        //2.判断是否存在
        if (StrUtil.isNotBlank(shopTypeJson)) {
            //3.存在，转为List返回
            return JSONUtil.toList(shopTypeJson, ShopType.class);
        }
        //4.不存在，查询数据库
        List<ShopType> typeList = this.query().orderByAsc("sort").list();
        //5.不存在，返回空列表
        if (typeList.isEmpty()) {
            return new ArrayList<>();
        }
        //6.存在，写入Redis
        stringRedisTemplate.opsForValue().set(CACHE_TYPE_KEY, JSONUtil.toJsonStr(typeList));
        //7.返回
        return typeList;
    }
}
