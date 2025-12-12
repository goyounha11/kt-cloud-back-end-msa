package com.kt.route;

import static com.kt.constant.Constant.*;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;

@Component
public class AuthRouter extends BaseRouteLocator {

	@Bean
	public RouteLocator authRouters(RouteLocatorBuilder builder) {
		return builder.routes()
			.route(
				AUTH_SERVICE,
				auth ->
					auth.path(String.format("%s/login", API_PREFIX))
						.and()
						.method(HttpMethod.POST)
						.uri(LB_AUTH_SERVICE)
			).build();
	}
}
