package com.mediastore.writer;

import android.content.ContentValues;
import android.provider.MediaStore;
import android.net.Uri;
import android.util.Base64;

import java.io.OutputStream;

import org.apache.cordova.*;
import org.json.JSONArray;

public class MediaStoreWriter extends CordovaPlugin {

    @Override
    public boolean execute(String action, JSONArray args, CallbackContext callback) {
        if ("saveImage".equals(action)) {
            try {
                String base64 = args.getString(0);
                String fileName = args.getString(1);

                saveImage(base64, fileName);
                callback.success("OK");
            } catch (Exception ex) {
                callback.error(ex.getMessage());
            }
            return true;
        }
        return false;
    }

    private void saveImage(String base64, String fileName) throws Exception {
        byte[] imageData = Base64.decode(base64, Base64.DEFAULT);

        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, fileName);
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
        values.put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/CILA");

        Uri uri = cordova.getContext().getContentResolver()
                .insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

        OutputStream out = cordova.getContext().getContentResolver().openOutputStream(uri);
        out.write(imageData);
        out.close();
    }
}
