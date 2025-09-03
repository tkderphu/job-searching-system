package site.viosmash.third.google;

import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.DriveScopes;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */

public class GoogleDriveConfig {

    private static final String SERVICE_ACCOUNT_KEY_PATH = "src/main/resources/secret/service-account.json";

    public static Drive getDriveService() throws IOException {
        GoogleCredential credential = GoogleCredential
                .fromStream(new FileInputStream(SERVICE_ACCOUNT_KEY_PATH))
                .createScoped(Collections.singleton(DriveScopes.DRIVE));

        return new Drive.Builder(
                credential.getTransport(),
                credential.getJsonFactory(),
                credential
        ).setApplicationName("spring-google-drive").build();
    }
}
