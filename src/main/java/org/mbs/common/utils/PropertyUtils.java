package org.mbs.common.utils;

import org.apache.commons.lang3.StringUtils;
import org.mbs.common.constants.FrameworkConstants;
import org.mbs.common.enums.ConfigProperties;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

public final class PropertyUtils {
	
	private PropertyUtils() {}
	
	private static Properties properties = new Properties();
	private static final Map<ConfigProperties, String> CONFIG_MAP = new EnumMap<>(ConfigProperties.class);
		
	static {
        try (FileInputStream fis = new FileInputStream(new File(FrameworkConstants.getPropertyFilePath()))) {
            properties = new Properties();
            properties.load(fis);
            properties.entrySet().forEach(e -> {
                        if(!StringUtils.isBlank(System.getProperty(String.valueOf(e.getKey())))){
                            CONFIG_MAP.put(
                                    ConfigProperties.valueOf(String.valueOf(e.getKey()).replaceAll("(.)([A-Z])", "$1_$2").toUpperCase()),
                                    String.valueOf(System.getProperty(String.valueOf(e.getKey()))));
                        } else{
                            CONFIG_MAP.put(
                                    ConfigProperties.valueOf(String.valueOf(e.getKey()).replaceAll("(.)([A-Z])", "$1_$2").toUpperCase()),
                                    String.valueOf(e.getValue())
                            );
                        }
                    }
            );
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(0);
        }
	}
	
	public static String getProperty(ConfigProperties key) throws Exception {
		if(Objects.isNull(key) || Objects.isNull(CONFIG_MAP.get(key))){
			throw new Exception("There is no such Property with Key '"+key+"' (or) The value for the Property with that key is null !!");
		}
		return CONFIG_MAP.get(key);
	}
}