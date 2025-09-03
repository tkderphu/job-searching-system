package site.viosmash.third.google;

import com.google.api.client.http.FileContent;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.FileList;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@Service
public class GoogleDriveService {

    public Drive drive;

    public GoogleDriveService() throws IOException {
        this.drive = GoogleDriveConfig.getDriveService();
    }

    public String uploadFile(String filePath, String mimeType, String parentFolderId) throws Exception {
        File fileMetadata = new File();
        fileMetadata.setName(new java.io.File(filePath).getName());
        if (parentFolderId != null) {
            fileMetadata.setParents(Collections.singletonList(parentFolderId));
        }

        java.io.File file = new java.io.File(filePath);
        FileContent mediaContent = new FileContent(mimeType, file);

        File uploadedFile = drive.files().create(fileMetadata, mediaContent)
                .setFields("id, name")
                .execute();

        return uploadedFile.getId();
    }


    public void downloadFile(String fileId, String destinationPath) throws Exception {
        try (OutputStream outputStream = new FileOutputStream(destinationPath)) {
            drive.files().get(fileId).executeMediaAndDownloadTo(outputStream);
        }
    }

    public void deleteFile(String fileId) throws Exception {
        drive.files().delete(fileId).execute();
    }


    public String findFolderId(String folderName, String parentFolderId) throws Exception {
        String query = "mimeType='application/vnd.google-apps.folder' and name='" + folderName + "' and trashed=false";
        if (parentFolderId != null) {
            query += " and '" + parentFolderId + "' in parents";
        }

        FileList result = drive.files().list()
                .setQ(query)
                .setSpaces("drive")
                .setFields("files(id, name)")
                .execute();

        return result.getFiles().isEmpty() ? null : result.getFiles().get(0).getId();
    }




    public String createFolder(String folderName, String parentFolderId) throws Exception {
        File fileMetadata = new File();
        fileMetadata.setName(folderName);
        fileMetadata.setMimeType(GoogleDriveMimeTypes.FOLDER);

        if (parentFolderId != null) {
            fileMetadata.setParents(Collections.singletonList(parentFolderId));
        }

        File folder = drive.files().create(fileMetadata)
                .setFields("id")
                .execute();

        return folder.getId();
    }



    public String getFileUrl(String fileId) {
        return "https://drive.google.com/file/d/" + fileId + "/view";
    }

    public String getDownloadUrl(String fileId) {
        return "https://drive.google.com/uc?export=download&id=" + fileId;
    }
}
