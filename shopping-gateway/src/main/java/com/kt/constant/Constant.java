package com.kt.constant;

public class Constant {
	public static final String AUTH_SERVICE = "auth";
	public static final String USER_SERVICE = "user";

	public static final String LB_AUTH_SERVICE = String.format("lb://%s", AUTH_SERVICE);
	public static final String LB_USER_SERVICE = String.format("lb://%s", USER_SERVICE);
}
