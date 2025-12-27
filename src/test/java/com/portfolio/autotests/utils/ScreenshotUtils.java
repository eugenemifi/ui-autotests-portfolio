package com.portfolio.autotests.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtils {

    private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    private ScreenshotUtils() {
    }

    public static void saveScreenshot(TakesScreenshot driver, Path targetFile) {
        try {
            Files.createDirectories(targetFile.getParent());
            File src = driver.getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), targetFile);
        } catch (Exception ignored) {
            // Screenshot is a best-effort thing; test failure root cause is more important
        }
    }

    public static Path buildTargetPath(String suite, String className, String methodName) {
        String safeClass = sanitize(className);
        String safeMethod = sanitize(methodName);

        String ts = LocalDateTime.now().format(TS);
        return Path.of("target", "screenshots", suite, safeClass, safeMethod + "-" + ts + ".png");
    }

    private static String sanitize(String s) {
        return s == null ? "unknown" : s.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
}
