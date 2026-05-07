package com.actitime.hooks;

import java.io.IOException;
import com.actitime.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	@Before
	public void setup() throws IOException {
		DriverFactory.initDriver();
	}

	@After
	public void teardown() {
		DriverFactory.quitDriver();
	}
}
