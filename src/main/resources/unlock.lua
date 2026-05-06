-- 分布式锁释放脚本
-- 先判断锁是否仍由当前线程持有，是则删除，防止误删其他线程的锁
if (redis.call('get', KEYS[1]) == ARGV[1]) then
    return redis.call('del', KEYS[1])
end
return 0
