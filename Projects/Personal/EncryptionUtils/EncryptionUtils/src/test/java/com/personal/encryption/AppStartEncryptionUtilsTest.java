package com.personal.encryption;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.utils.test.TestInputUtils;

class AppStartEncryptionUtilsTest {

	@Test
	void testMainWithoutExit() {

		final String[] args;
		final int input = TestInputUtils.parseTestInputNumber("2");
		if (input == 1) {
			args = new String[] { "encrypt_file",
					"D:\\IVI\\Tmp\\io-utils\\crypt\\test.txt",
					"D:\\IVI\\Tmp\\io-utils\\crypt\\test.encrypted" };
		} else if (input == 2) {
			args = new String[] { "decrypt_file",
					"D:\\IVI\\Tmp\\io-utils\\crypt\\test.encrypted",
					"D:\\IVI\\Tmp\\io-utils\\crypt\\test.txt" };

		} else if (input == 101) {
			args = new String[] {};
		} else if (input == 102) {
			args = new String[] { "-help" };
		} else if (input == 103) {
			args = new String[] { "-version" };

		} else {
			throw new RuntimeException();
		}

		final int exitCode = AppStartEncryptionUtils.mainWithoutExit(args);
		Assertions.assertEquals(0, exitCode);
	}
}
