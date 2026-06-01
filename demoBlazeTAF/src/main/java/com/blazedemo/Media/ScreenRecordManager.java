package com.blazedemo.Media;
import org.monte.media.Format;
import org.monte.media.Registry;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.monte.media.FormatKeys.*;
import static org.monte.media.VideoFormatKeys.*;

public class ScreenRecordManager {

    private ScreenRecorder screenRecorder;
    private static final String OUTPUT_DIR = "resources/recordings";
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    // ─── Start Recording ──────────────────────────────────────────────────────

    public void startRecording(String testName) throws IOException, AWTException {
        // Ensure output directory exists
        Files.createDirectories(Path.of(OUTPUT_DIR));

        GraphicsConfiguration gc = GraphicsEnvironment
                .getLocalGraphicsEnvironment()
                .getDefaultScreenDevice()
                .getDefaultConfiguration();

        screenRecorder = new SpecializedScreenRecorder(
                gc,
                gc.getBounds(),
                new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_AVI),
                new Format(
                        MediaTypeKey, MediaType.VIDEO,
                        EncodingKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                        CompressorNameKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                        DepthKey, 24,
                        FrameRateKey, Rational.valueOf(15),
                        QualityKey, 1.0f,
                        KeyFrameIntervalKey, 15 * 60
                ),
                new Format(MediaTypeKey, MediaType.TEXT, EncodingKey, ENCODING_QUICKTIME_ANIMATION),
                null,
                new File(OUTPUT_DIR),
                testName
        );

        screenRecorder.start();
        System.out.println("[ScreenRecordManager] Recording started: " + testName);
    }

    // ─── Stop Recording ───────────────────────────────────────────────────────

    public void stopRecording(String testName, boolean passed) throws IOException {
        if (screenRecorder == null) return;

        screenRecorder.stop();

        // Rename the file to include test name + pass/fail + timestamp
        File latestRecording = getLatestRecording();
        if (latestRecording != null) {
            String status = passed ? "PASSED" : "FAILED";
            String timestamp = LocalDateTime.now().format(FORMATTER);
            String newName = testName + "_" + status + "_" + timestamp + ".avi";

            Path destination = Path.of(OUTPUT_DIR, newName);
            Files.move(latestRecording.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("[ScreenRecordManager] Recording saved: " + destination);
        }

        screenRecorder = null;
    }

    // ─── Stop and Delete (for passed tests if you don't want to keep them) ───

    public void stopAndDeleteRecording() throws IOException {
        if (screenRecorder == null) return;

        screenRecorder.stop();

        File latestRecording = getLatestRecording();
        if (latestRecording != null && latestRecording.exists()) {
            Files.delete(latestRecording.toPath());
            System.out.println("[ScreenRecordManager] Recording deleted (test passed).");
        }

        screenRecorder = null;
    }

    // ─── Helper: Get the most recently created file ───────────────────────────

    private File getLatestRecording() {
        File dir = new File(OUTPUT_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".avi"));
        if (files == null || files.length == 0) return null;

        File latest = files[0];
        for (File f : files) {
            if (f.lastModified() > latest.lastModified()) {
                latest = f;
            }
        }
        return latest;
    }

    // ─── Inner class: Customize file naming ───────────────────────────────────

    private static class SpecializedScreenRecorder extends ScreenRecorder {

        private final String fileName;

        public SpecializedScreenRecorder(GraphicsConfiguration cfg, Rectangle captureArea,
                                         Format fileFormat, Format screenFormat,
                                         Format mouseFormat, Format audioFormat,
                                         File movieFolder, String fileName)
                throws IOException, AWTException {
            super(cfg, captureArea, fileFormat, screenFormat, mouseFormat, audioFormat, movieFolder);
            this.fileName = fileName;
        }

        @Override
        protected File createMovieFile(Format fileFormat) throws IOException {
            if (!movieFolder.exists()) movieFolder.mkdirs();
            return new File(movieFolder, fileName + "." +
                    Registry.getInstance().getExtension(fileFormat));
        }
    }
}