package com.mr.flutter.plugin.filepicker;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.provider.DocumentsContract;
import android.webkit.MimeTypeMap;
import com.dynatrace.android.agent.Global;
import com.mr.flutter.plugin.filepicker.FileInfo;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class FileUtils {
    public static String[] ColorUtilsCompanion(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(arrayList.get(i));
            if (mimeTypeFromExtension == null) {
                arrayList.get(i);
            } else {
                arrayList2.add(mimeTypeFromExtension);
            }
        }
        return (String[]) arrayList2.toArray(new String[0]);
    }

    private static String FlutterError(Uri uri, Context context) {
        String string = null;
        try {
            if (uri.getScheme().equals("content")) {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                        }
                    } finally {
                        cursorQuery.close();
                    }
                }
            }
            if (string != null) {
                return string;
            }
            String path = uri.getPath();
            int iLastIndexOf = path.lastIndexOf(47);
            return iLastIndexOf != -1 ? path.substring(iLastIndexOf + 1) : path;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean FlutterError(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(context.getCacheDir());
            sb.append("/file_picker/");
            File[] fileArrListFiles = new File(sb.toString()).listFiles();
            if (fileArrListFiles == null) {
                return true;
            }
            for (File file : fileArrListFiles) {
                file.delete();
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static FileInfo ColorUtils(Context context, Uri uri, boolean z) {
        FileOutputStream fileOutputStream;
        FileInfo.Builder builder = new FileInfo.Builder();
        String strFlutterError = FlutterError(uri, context);
        StringBuilder sb = new StringBuilder();
        sb.append(context.getCacheDir().getAbsolutePath());
        sb.append("/file_picker/");
        sb.append(strFlutterError != null ? strFlutterError : Long.valueOf(System.currentTimeMillis()));
        String string = sb.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            try {
                fileOutputStream = new FileOutputStream(string);
                try {
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = inputStreamOpenInputStream.read(bArr);
                            if (i < 0) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i);
                        }
                        bufferedOutputStream.flush();
                        fileOutputStream.getFD().sync();
                    } catch (Exception e) {
                        e = e;
                        try {
                            fileOutputStream.close();
                            e.getMessage();
                            return null;
                        } catch (IOException | NullPointerException unused) {
                            e.getMessage();
                            return null;
                        }
                    }
                } catch (Throwable th) {
                    fileOutputStream.getFD().sync();
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            }
        }
        if (z) {
            try {
                int length = (int) file.length();
                byte[] bArr2 = new byte[length];
                try {
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                        bufferedInputStream.read(bArr2, 0, length);
                        bufferedInputStream.close();
                    } catch (FileNotFoundException e3) {
                        e3.getMessage();
                    }
                } catch (IOException e4) {
                    e4.getMessage();
                }
                builder.IsEnabledMessage = bArr2;
            } catch (Exception unused2) {
            }
        }
        builder.ColorUtilsCompanion = string;
        builder.FlutterError = strFlutterError;
        builder.IsEnabledMessageCompanion = uri;
        builder.ColorUtils = Long.parseLong(String.valueOf(file.length()));
        return new FileInfo(builder.ColorUtilsCompanion, builder.FlutterError, builder.IsEnabledMessageCompanion, builder.ColorUtils, builder.IsEnabledMessage);
    }

    private static String IsEnabledMessage(Class<?> cls, Object obj) {
        try {
            if (Build.VERSION.SDK_INT < 30) {
                return (String) cls.getMethod("getPath", new Class[0]).invoke(obj, new Object[0]);
            }
            File file = (File) cls.getMethod("getDirectory", new Class[0]).invoke(obj, new Object[0]);
            if (file != null) {
                return file.getPath();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static String IsEnabledMessageCompanion(String str, Context context) {
        Class<?> cls;
        Method method;
        Method method2;
        Object objInvoke;
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            cls = Class.forName("android.os.storage.StorageVolume");
            Method method3 = storageManager.getClass().getMethod("getVolumeList", new Class[0]);
            method = cls.getMethod("getUuid", new Class[0]);
            method2 = cls.getMethod("isPrimary", new Class[0]);
            objInvoke = method3.invoke(storageManager, new Object[0]);
        } catch (Exception unused) {
        }
        if (objInvoke == null) {
            return null;
        }
        int length = Array.getLength(objInvoke);
        for (int i = 0; i < length; i++) {
            Object obj = Array.get(objInvoke, i);
            String str2 = (String) method.invoke(obj, new Object[0]);
            if (((Boolean) method2.invoke(obj, new Object[0])) != null && "primary".equals(str)) {
                return IsEnabledMessage(cls, obj);
            }
            if (str2 != null && str2.equals(str)) {
                return IsEnabledMessage(cls, obj);
            }
        }
        return null;
    }

    public static String IsEnabledMessageCompanion(Uri uri, Context context) {
        String strSubstring;
        if (uri == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 30 && "com.android.providers.downloads.documents".equals(uri.getAuthority())) {
            String documentId = DocumentsContract.getDocumentId(uri);
            String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
            if (documentId.equals("downloads")) {
                return path;
            }
            if (documentId.matches("^ms[df]\\:.*")) {
                String strFlutterError = FlutterError(uri, context);
                StringBuilder sb = new StringBuilder();
                sb.append(path);
                sb.append("/");
                sb.append(strFlutterError);
                return sb.toString();
            }
            if (documentId.startsWith("raw:")) {
                return documentId.split(Global.COLON)[1];
            }
            return null;
        }
        String[] strArrSplit = DocumentsContract.getTreeDocumentId(uri).split(Global.COLON);
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(strArrSplit.length > 0 ? strArrSplit[0] : null, context);
        new FileInfo.Builder();
        if (strIsEnabledMessageCompanion == null) {
            return File.separator;
        }
        if (strIsEnabledMessageCompanion.endsWith(File.separator)) {
            strIsEnabledMessageCompanion = strIsEnabledMessageCompanion.substring(0, strIsEnabledMessageCompanion.length() - 1);
        }
        String[] strArrSplit2 = DocumentsContract.getTreeDocumentId(uri).split(Global.COLON);
        if (strArrSplit2.length < 2 || (strSubstring = strArrSplit2[1]) == null) {
            strSubstring = File.separator;
        }
        if (strSubstring.endsWith(File.separator)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        if (strSubstring.length() <= 0) {
            return strIsEnabledMessageCompanion;
        }
        if (strSubstring.startsWith(File.separator)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strIsEnabledMessageCompanion);
            sb2.append(strSubstring);
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(strIsEnabledMessageCompanion);
        sb3.append(File.separator);
        sb3.append(strSubstring);
        return sb3.toString();
    }
}
