package com.tencent.could.component.common.ai.clipphoto;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import br.com.xpinc.financecomponenents.success.model.ListViewHelper;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes10.dex */
public class FileUtils {
    public static final int ANDROID_R = 30;
    public static final String TAG = "FileUtils";
    public static Uri uri;

    public static File createImageFile(Context context, boolean z) {
        String string;
        try {
            String str = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            if (z) {
                StringBuilder sb = new StringBuilder("txc_ocr_");
                sb.append(str);
                sb.append("_crop.jpg");
                string = sb.toString();
            } else {
                StringBuilder sb2 = new StringBuilder("txc_ocr_");
                sb2.append(str);
                sb2.append(ListViewHelper.IMAGE_TYPE);
                string = sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(getAppRootDirPath(context));
            sb3.append(File.separator);
            sb3.append("capture");
            File file = new File(sb3.toString());
            if (!file.exists()) {
                file.mkdirs();
            }
            if (Build.VERSION.SDK_INT < 30) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(file.getAbsolutePath());
                sb4.append(File.separator);
                sb4.append(string);
                return new File(sb4.toString());
            }
            StringBuilder sb5 = new StringBuilder();
            sb5.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
            sb5.append(File.separator);
            sb5.append(string);
            File file2 = new File(sb5.toString());
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", file2.getAbsolutePath());
            contentValues.put("_display_name", string);
            contentValues.put("mime_type", MimeTypes.IMAGE_JPEG);
            uri = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            return file2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void deleteFile(File file) {
        if (file != null && file.exists()) {
            file.delete();
        }
    }

    public static File getAppRootDirPath(Context context) {
        return context.getExternalFilesDir(null).getAbsoluteFile();
    }
}
