package com.adobe.marketing.mobile.util;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
public final class StreamUtils {
    private static final int STREAM_READ_BUFFER_SIZE = 1024;
    private static final String TAG = "StreamUtils";

    private StreamUtils() {
    }

    public static String readAsString(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr, 0, 1024);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    String str = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                    byteArrayOutputStream.close();
                    try {
                        inputStream.close();
                    } catch (IOException e) {
                        StringBuilder sb = new StringBuilder("Unable to close InputStream,");
                        sb.append(e.getLocalizedMessage());
                        Log.trace(CoreConstants.LOG_TAG, TAG, sb.toString(), new Object[0]);
                    }
                    return str;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unable to convert InputStream to String,");
                sb2.append(e2.getLocalizedMessage());
                Log.trace(CoreConstants.LOG_TAG, TAG, sb2.toString(), new Object[0]);
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    StringBuilder sb3 = new StringBuilder("Unable to close InputStream,");
                    sb3.append(e3.getLocalizedMessage());
                    Log.trace(CoreConstants.LOG_TAG, TAG, sb3.toString(), new Object[0]);
                }
                return null;
            }
        } catch (Throwable th3) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                StringBuilder sb4 = new StringBuilder("Unable to close InputStream,");
                sb4.append(e4.getLocalizedMessage());
                Log.trace(CoreConstants.LOG_TAG, TAG, sb4.toString(), new Object[0]);
            }
            throw th3;
        }
    }
}
