package org.base.pack;

import org.testng.annotations.BeforeClass;

public class MainClass extends BaseClass{
	@BeforeClass
	public void browserLaunch() {
		driverLanuch("edge");
		urlLanuch("https://www.noon.com/uae-en/");
	}

}
