package com.personal.encryption;

import java.io.InputStream;
import java.io.OutputStream;

import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;

import org.apache.commons.io.IOUtils;

import com.utils.crypt.EncryptionUtils;
import com.utils.io.StreamUtils;
import com.utils.log.Logger;
import com.utils.string.StrUtils;

class WorkerDecryptFile {

	private final String inputFilePathString;
	private final String outputFilePathString;

	WorkerDecryptFile(
			final String inputFilePathString,
			final String outputFilePathString) {

		this.inputFilePathString = inputFilePathString;
		this.outputFilePathString = outputFilePathString;
	}

	int work() {

		int exitCode;
		try {
			final Cipher decryptCipher = EncryptionUtils.createDecryptCipher();
			try (InputStream inputStream = new CipherInputStream(
					StreamUtils.openBufferedInputStream(inputFilePathString), decryptCipher);
					OutputStream outputStream = StreamUtils.openBufferedOutputStream(outputFilePathString)) {

				IOUtils.copy(inputStream, outputStream);
			}
			exitCode = 0;

		} catch (final Throwable throwable) {
			Logger.printError("error occurred while decrypting file");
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
