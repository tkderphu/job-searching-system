package site.viosmash.third.google;

import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.DriveScopes;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */

public class GoogleDriveConfig {


    public static Drive getDriveService() throws IOException {
        InputStream inputStream = GoogleDriveConfig.class
                .getClassLoader()
                .getResourceAsStream("secret/service-account.json");

        GoogleCredential credential = GoogleCredential
                .fromStream(inputStream)
                .createScoped(Collections.singleton(DriveScopes.DRIVE));

        return new Drive.Builder(
                credential.getTransport(),
                credential.getJsonFactory(),
                credential
        ).setApplicationName("spring-google-drive").build();
    }
}
