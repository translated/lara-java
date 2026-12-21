import com.translated.lara.Credentials;
import com.translated.lara.errors.LaraApiException;
import com.translated.lara.errors.LaraException;
import com.translated.lara.errors.S3Exception;
import com.translated.lara.translator.*;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * Video transcript translation example for the Lara Java SDK.
 *
 * This example demonstrates:
 * - Uploading an MP4 video for transcript translation
 * - Polling the job status until it completes
 * - Retrieving the translated transcript
 * - Downloading the translated subtitles as VTT
 */
public class VideoTranscriptTranslation {

    public static void main(String[] args) {
        String accessKeyId = System.getenv("LARA_ACCESS_KEY_ID");
        String accessKeySecret = System.getenv("LARA_ACCESS_KEY_SECRET");

        Credentials credentials = new Credentials(accessKeyId, accessKeySecret);
        Translator lara = new Translator(credentials);

        String sampleFilePath = "sample_video.mp4";
        File sampleFile = new File(sampleFilePath);

        if (!sampleFile.exists()) {
            System.out.println("Please create a sample video file at: " + sampleFilePath);
            System.out.println("Supported formats: .mp4, .mov, .mkv, .avi, .m4v, .webm\n");
            return;
        }

        String sourceLang = "en";
        String targetLang = "it";

        System.out.println("=== Video Transcript Translation ===");
        try {
            AudioTranscriptOptions options = new AudioTranscriptOptions()
                    .setNoTrace(false);

            System.out.println("Step 1: Uploading video for transcript translation...");
            Video video = lara.video.uploadForTranscription(sampleFile, sourceLang, targetLang, options);
            System.out.println("Video uploaded with ID: " + video.getId());
            System.out.println("Initial status: " + video.getStatus());

            System.out.println("\nStep 2: Waiting for transcript translation to complete...");
            Video status = video;
            int pollingInterval = 2000;
            int maxWaitTime = 1000 * 60 * 15; // 15 minutes
            long start = System.currentTimeMillis();
            while (status.getStatus() != Audio.Status.TRANSLATED && status.getStatus() != Audio.Status.ERROR) {
                if (System.currentTimeMillis() - start >= maxWaitTime) {
                    throw new com.translated.lara.errors.TimeoutException();
                }
                Thread.sleep(pollingInterval);
                status = lara.video.status(video.getId());
                System.out.println("Current status: " + status.getStatus());
            }

            if (status.getStatus() == Audio.Status.ERROR) {
                throw new LaraApiException(500, "VideoError", status.getErrorReason());
            }

            System.out.println("\nStep 3: Retrieving translated transcript...");
            MediaTextResult transcript = lara.video.getTranslatedTranscript(video.getId());
            System.out.println("Translation: " + transcript.getTranslation());
            System.out.println("Segments: " + transcript.getSegments().size());

            System.out.println("\nStep 4: Downloading VTT subtitles...");
            SubtitleDownloadOptions downloadOptions = new SubtitleDownloadOptions()
                    .setOutputFormat(SubtitleFormat.VTT);
            String subtitlesPath = "sample_video_translated.vtt";
            try (InputStream subtitles = lara.video.download(video.getId(), downloadOptions)) {
                Files.copy(subtitles, Paths.get(subtitlesPath), StandardCopyOption.REPLACE_EXISTING);
            }
            System.out.println("✅ Subtitles saved to: " + subtitlesPath);
        } catch (LaraException | S3Exception | IOException | InterruptedException e) {
            System.out.println("Error in video transcript process: " + e.getMessage() + "\n");
        }
    }
}
