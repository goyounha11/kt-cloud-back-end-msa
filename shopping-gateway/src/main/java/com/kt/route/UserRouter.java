package com.kt.route;

import static com.kt.constant.Constant.*;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;

@Component
public class UserRouter extends BaseRouteLocator {
	@Bean
	public RouteLocator routeLocator(RouteLocatorBuilder builder) {
		return builder.routes()
			.route(
				USER_SERVICE,
				user ->
					user.path("/api/users/**")
						.and()
						.method(HttpMethod.GET)
						.uri(LB_USER_SERVICE)
			)
			.build();
	}
}
