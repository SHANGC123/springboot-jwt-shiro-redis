package com.shangc.project.controlller;


import com.shangc.project.service.RabbitMqSendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rabbitmq")
public class RabbitController {

    @Autowired
    private RabbitMqSendService rabbitMqSendService;


    /**
     * rabbitmq测试
     */
    @RequestMapping("/send")
    public void send(){
        rabbitMqSendService.send();
    }
}
