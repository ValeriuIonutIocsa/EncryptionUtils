package com.personal.encryption.app_info;

import com.utils.app_info.AppInfo;
import com.utils.app_info.FactoryAppInfo;

public final class FactoryAppInfoEncryptionUtils {

	private FactoryAppInfoEncryptionUtils() {
	}

	public static AppInfo newInstance() {

		return FactoryAppInfo.computeInstance("EncryptionUtils", "1.0.0");
	}
}
