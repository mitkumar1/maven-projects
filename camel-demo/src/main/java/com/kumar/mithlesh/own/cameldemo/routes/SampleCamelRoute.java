package com.kumar.mithlesh.own.cameldemo.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class SampleCamelRoute extends RouteBuilder {
    @Override
    public void configure() {
        from("timer:hello?period=60000")
            .routeId("helloRoute")
            .setBody().simple("Hello from Camel route at ${date:now}")
            .log("${body}");
    }
}
