--1.参数列表（优惠劵ID、用户ID、订单ID）
local voucherId = ARGV[1]
local userId = ARGV[2]
local orderId = ARGV[3]

--2.数据key（库存key、订单key）
local stockKey = 'seckill:stock:' .. voucherId
local orderKey = 'seckill:stock' .. voucherId

--3.脚本业务
--3.1.判断库存是否充足
if (tonumber(redis.call('get', stockKey)) <= 0) then
    --库存不足
    return 1
end
--3.2.判断用户是否下单
if (redis.call('sismember', orderKey, userId) == 1) then
    --存在
    return 2
end
--3.4.扣库存
redis.call('incrby', stockKey, -1)
--3.5.下单
redis.call('sadd', orderKey, userId)
--3.6.发送消息到队列中 XADD
redis.call('xadd', 'stream.orders', '*', 'userId', userId, 'voucherId', voucherId, 'id', orderId)

return 0