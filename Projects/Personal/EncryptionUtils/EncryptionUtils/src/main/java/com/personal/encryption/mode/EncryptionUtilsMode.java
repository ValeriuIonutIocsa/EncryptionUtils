package com.personal.encryption.mode;

public enum EncryptionUtilsMode {

	ENCRYPT_FILE("encrypt_file"),
	DECRYPT_FILE("decrypt_file");

	private final String displayName;

	EncryptionUtilsMode(
			final String displayName) {

		this.displayName = displayName;
	}

	public String getDisplayName() {
		return displayName;
	}
}
