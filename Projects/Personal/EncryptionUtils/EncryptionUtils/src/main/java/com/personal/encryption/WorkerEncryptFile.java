package com.personal.encryption;

import java.io.InputStream;
import java.io.OutputStream;

import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;

import org.apache.commons.io.IOUtils;

import com.utils.crypt.EncryptionUtils;
import com.utils.io.StreamUtils;
import com.utils.log.Logger;
import com.utils.string.StrUtils;

class WorkerEncryptFile {

	private final String inputFilePathString;
	private final String outputFilePathString;

	WorkerEncryptFile(
			final String inputFilePathString,
			final String outputFilePathString) {

		this.inputFilePathString = inputFilePathString;
		this.outputFilePathString = outputFilePathString;
	}

	int work() {

		int exitCode;
		try {
			final Cipher encryptCipher = EncryptionUtils.createEncryptCipher();
			try (InputStream inputStream = StreamUtils.openBufferedInputStream(inputFilePathString);
					OutputStream outputStream = new CipherOutputStream(
							StreamUtils.openBufferedOutputStream(outputFilePathString), encryptCipher)) {

				IOUtils.copy(inputStream, outputStream);
			}
			exitCode = 0;

		} catch (final Throwable throwable) {
			Logger.printError("error occurred while encrypting file");
			Logger.printThrowable(throwable);
			exitCode = -1;
		}
		return exitCode;
	}

	@Override
	public String toString() {
		return StrUtils.reflectionToString(this);
	}
}
