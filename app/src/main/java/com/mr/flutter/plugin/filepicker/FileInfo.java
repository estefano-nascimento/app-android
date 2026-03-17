package com.mr.flutter.plugin.filepicker;

import android.net.Uri;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class FileInfo {
    final byte[] ColorUtils;
    final long ColorUtilsCompanion;
    final String FlutterError;
    final Uri IsEnabledMessage;
    final String IsEnabledMessageCompanion;

    public static class Builder {
        long ColorUtils;
        String ColorUtilsCompanion;
        String FlutterError;
        byte[] IsEnabledMessage;
        Uri IsEnabledMessageCompanion;
    }

    public FileInfo(String str, String str2, Uri uri, long j, byte[] bArr) {
        this.IsEnabledMessageCompanion = str;
        this.FlutterError = str2;
        this.ColorUtilsCompanion = j;
        this.ColorUtils = bArr;
        this.IsEnabledMessage = uri;
    }

    public final HashMap<String, Object> FlutterError() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("path", this.IsEnabledMessageCompanion);
        map.put("name", this.FlutterError);
        map.put(ContentDisposition.Parameters.Size, Long.valueOf(this.ColorUtilsCompanion));
        map.put("bytes", this.ColorUtils);
        map.put(Constants.IDENTIFIER, this.IsEnabledMessage.toString());
        return map;
    }
}
