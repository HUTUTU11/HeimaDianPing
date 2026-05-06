-- 秒杀资格判断脚本
-- KEYS[1] 为库存 key
-- KEYS[2] 为订单 set key（用于记录已下单用户，实现一人一单）
-- ARGV[1] 为用户 ID

-- 1. 判断库存是否充足
local stock = redis.call('get', KEYS[1])
if tonumber(stock) <= 0 then
    return 1
end

-- 2. 判断用户是否已下单（set 集合中是否已存在该用户）
local userId = ARGV[1]
if redis.call('sismember', KEYS[2], userId) == 1 then
    return 2
end

-- 3. 扣减库存
redis.call('decr', KEYS[1])

-- 4. 将用户 ID 存入 set 集合，标记该用户已下单
redis.call('sadd', KEYS[2], userId)

return 0
