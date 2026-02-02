package com.personal.encryption;

import java.time.Instant;

import com.personal.encryption.app_info.FactoryAppInfoEncryptionUtils;
import com.personal.encryption.mode.EncryptionUtilsMode;
import com.personal.encryption.mode.FactoryEncryptionUtilsMode;
import com.utils.app_info.AppInfo;
import com.utils.io.IoUtils;
import com.utils.io.PathUtils;
import com.utils.log.Logger;

final class AppStartEncryptionUtils {

	private AppStartEncryptionUtils() {
	}

	public static void main(
			final String[] args) {

		final int exitCode = mainWithoutExit(args);
		System.exit(exitCode);
	}

	static int mainWithoutExit(
			final String[] args) {

		final int exitCode;
		if (args.length == 0) {

			printHelpMessage();
			exitCode = -1;

		} else {
			final String firstArgument = args[0];
			if ("-help".equals(firstArgument)) {

				printHelpMessage();
				exitCode = 0;

			} else if ("-version".equals(firstArgument)) {

				printAppVersion();
				exitCode = 0;

			} else {
				if (args.length < 3) {

					Logger.printError("insufficient command line arguments");
					printHelpMessage();
					exitCode = -1;

				} else {
					exitCode = mainWithoutExitL2(args);
				}
			}
		}
		return exitCode;
	}

	private static int mainWithoutExitL2(
			final String[] args) {

		final int exitCode;
		final Instant start = Instant.now();

		final AppInfo appInfo = FactoryAppInfoEncryptionUtils.newInstance();
		final String appTitleAndVersion = appInfo.getAppTitleAndVersion();
		Logger.printProgress("starting " + appTitleAndVersion);

		final String modeString = args[0];
		final EncryptionUtilsMode encryptionUtilsMode =
				FactoryEncryptionUtilsMode.computeInstanceByDisplayName(modeString);
		if (encryptionUtilsMode == null) {

			Logger.printError("invalid or missing mode command line argument");
			exitCode = -1;

		} else {
			Logger.printLine("mode: " + modeString);

			String inputFilePathString = args[1];
			inputFilePathString = PathUtils.computeAbsolutePath("input file", null, inputFilePathString);
			if (inputFilePathString == null) {

				Logger.printError("missing input file path command line argument");
				exitCode = -1;

			} else {
				Logger.printLine("input file path:");
				Logger.printLine(inputFilePathString);
				if (!IoUtils.fileExists(inputFilePathString)) {

					Logger.printError("input file does not exist");
					exitCode = -1;

				} else {
					String outputFilePathString = args[2];
					outputFilePathString = PathUtils.computeAbsolutePath("output file", null, outputFilePathString);
					if (outputFilePathString == null) {

						Logger.printError("missing output file path command line argument");
						exitCode = -1;

					} else {
						Logger.printLine("output file path:");
						Logger.printLine(outputFilePathString);

						if (encryptionUtilsMode == EncryptionUtilsMode.ENCRYPT_FILE) {
							exitCode = new WorkerEncryptFile(inputFilePathString, outputFilePathString).work();
						} else if (encryptionUtilsMode == EncryptionUtilsMode.DECRYPT_FILE) {
							exitCode = new WorkerDecryptFile(inputFilePathString, outputFilePathString).work();
						} else {
							Logger.printError("unsupported mode: " + encryptionUtilsMode);
							exitCode = -1;
						}
					}
				}
			}
			if (exitCode == 0) {
				Logger.printFinishMessage(start);
			}
		}
		return exitCode;
	}

	private static void printAppVersion() {

		final AppInfo appInfo = FactoryAppInfoEncryptionUtils.newInstance();
		final String appTitleAndVersion = appInfo.getAppTitleAndVersion();
		Logger.printLine(appTitleAndVersion);
	}

	private static void printHelpMessage() {

		final String supportedModesString = FactoryEncryptionUtilsMode.createSupportedValuesString();
		Logger.printLine("encryption_utils MODE INPUT_FILE_PATH OUTPUT_FILE_PATH" + System.lineSeparator() +
				"    supported modes " + supportedModesString + System.lineSeparator() +
				"encryption_utils -version" + System.lineSeparator() +
				"    prints the application version information");
	}
}
