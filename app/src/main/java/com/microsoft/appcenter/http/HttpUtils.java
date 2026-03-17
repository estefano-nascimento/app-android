package com.microsoft.appcenter.http;

import io.ktor.util.date.GMTDateParser;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.RejectedExecutionException;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes10.dex */
public class HttpUtils {
    private static final Class[] FlutterError = {EOFException.class, InterruptedIOException.class, SocketException.class, UnknownHostException.class, RejectedExecutionException.class};
    private static final Pattern IsEnabledMessageCompanion = Pattern.compile("connection (time|reset)|failure in ssl library, usually a protocol error|anchor for certification path not found");

    HttpUtils() {
    }

    public static boolean ColorUtils(Throwable th) {
        String message;
        if (!(th instanceof HttpException)) {
            for (Class cls : FlutterError) {
                if (cls.isAssignableFrom(th.getClass())) {
                    return true;
                }
            }
            Throwable cause = th.getCause();
            if (cause != null) {
                for (Class cls2 : FlutterError) {
                    if (cls2.isAssignableFrom(cause.getClass())) {
                        return true;
                    }
                }
            }
            return (th instanceof SSLException) && (message = th.getMessage()) != null && IsEnabledMessageCompanion.matcher(message.toLowerCase(Locale.US)).find();
        }
        int i = ((HttpException) th).ColorUtils;
        return i >= 500 || i == 408;
    }

    public static String FlutterError(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        int length = str.length() - (str.length() < 8 ? 0 : 8);
        char[] cArr = new char[length];
        Arrays.fill(cArr, GMTDateParser.ANY);
        StringBuilder sb = new StringBuilder();
        sb.append(new String(cArr));
        sb.append(str.substring(length));
        return sb.toString();
    }
}
