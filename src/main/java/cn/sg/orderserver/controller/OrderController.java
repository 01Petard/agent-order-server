package cn.sg.orderserver.controller;


import cn.sg.orderserver.entity.Order;
import cn.sg.orderserver.service.OrderService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created on 2025/11/7.
 *
 */
@Slf4j
@RestController
@RequestMapping("order")
@AllArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("list")
    public List<Order> list() {
        log.info("list");
        return orderService.orders();
    }

    @PostMapping("complete")
    public String complete(@RequestBody CompleteOrderCmd cmd) {
        log.info("complete");
        orderService.complete(cmd.orderNumber());
        return "SUCCESS";
    }

    @PostMapping("cancel")
    public String cancel(@RequestBody CancelOrderCmd cmd) {
        log.info("cancel");
        return orderService.cancel(cmd.orderNumber());
    }

    record CompleteOrderCmd(String orderNumber) {
    }

    record CancelOrderCmd(String orderNumber) {
    }

}
