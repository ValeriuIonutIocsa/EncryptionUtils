package com.personal.encryption.mode;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

public final class FactoryEncryptionUtilsMode {

	private static final EncryptionUtilsMode[] VALUES = EncryptionUtilsMode.values();

	private FactoryEncryptionUtilsMode() {
	}

	public static EncryptionUtilsMode computeInstanceByDisplayName(
			final String displayName) {

		EncryptionUtilsMode encryptionUtilsMode = null;
		for (final EncryptionUtilsMode aEncryptionUtilsMode : VALUES) {

			final String aEncryptionUtilsModeDisplayName = aEncryptionUtilsMode.getDisplayName();
			if (aEncryptionUtilsModeDisplayName.equals(displayName)) {

				encryptionUtilsMode = aEncryptionUtilsMode;
				break;
			}
		}
		return encryptionUtilsMode;
	}

	public static String createSupportedValuesString() {

		final List<String> supportedValueDisplayNameList = new ArrayList<>();
		for (final EncryptionUtilsMode encryptionUtilsMode : VALUES) {

			final String displayName = encryptionUtilsMode.getDisplayName();
			supportedValueDisplayNameList.add(displayName);
		}
		return StringUtils.join(supportedValueDisplayNameList, ',');
	}
}
