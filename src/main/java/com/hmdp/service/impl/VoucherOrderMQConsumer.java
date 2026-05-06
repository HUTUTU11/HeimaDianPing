package com.hmdp.service.impl;

import com.hmdp.entity.VoucherOrder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@Slf4j
public class VoucherOrderMQConsumer {

    @Resource
    private VoucherOrderServiceImpl voucherOrderService;

    @RabbitListener(queues = "seckill.order.queue")
    public void receive(VoucherOrder voucherOrder) {
        log.info("接收到秒杀订单消息，订单号：{}", voucherOrder.getId());
        voucherOrderService.handleVoucherOrder(voucherOrder);
    }
}
