package org.mbs.common.constants;

import lombok.Getter;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public final class FrameworkConstants {

	private FrameworkConstants() {}
	
	public static final @Getter String propertyFilePath = System.getProperty("user.dir")+"/src/test/resources/config/config.properties";
    public static final @Getter Duration waitTime = Duration.ofSeconds(10);
    public static final @Getter String uiReportFolderPath = System.getProperty("user.dir")+"/reports/ui/";
    public static final @Getter String uiReportConfigFilePath = System.getProperty("user.dir")+"/src/main/resources/ui/extent-config.xml";
    private static final @Getter String apiReportFolderPath = System.getProperty("user.dir")+"/reports/api/";
    private static final @Getter String apiReportConfigFilePath = System.getProperty("user.dir")+"/src/main/resources/api/extent-config.xml";
    private static final @Getter List<String> apiBlackListedHeaders = Arrays.asList("Authorization");
}