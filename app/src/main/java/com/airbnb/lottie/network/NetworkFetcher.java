package com.airbnb.lottie.network;

import android.content.Context;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieResult;
import com.dynatrace.android.callback.Callback;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes9.dex */
public class NetworkFetcher {
    private final Context ColorUtils;
    private final NetworkCache FlutterError;
    private final String IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.airbnb.lottie.LottieResult<com.airbnb.lottie.LottieComposition> ColorUtilsCompanion(android.content.Context r2, java.lang.String r3) {
        /*
            com.airbnb.lottie.network.NetworkFetcher r0 = new com.airbnb.lottie.network.NetworkFetcher
            r0.<init>(r2, r3)
            com.airbnb.lottie.network.NetworkCache r2 = r0.FlutterError
            androidx.core.util.Pair r2 = r2.IsEnabledMessage()
            if (r2 == 0) goto L34
            F r3 = r2.FlutterError
            com.airbnb.lottie.network.FileExtension r3 = (com.airbnb.lottie.network.FileExtension) r3
            S r2 = r2.ColorUtilsCompanion
            java.io.InputStream r2 = (java.io.InputStream) r2
            com.airbnb.lottie.network.FileExtension r1 = com.airbnb.lottie.network.FileExtension.ZIP
            if (r3 != r1) goto L25
            java.util.zip.ZipInputStream r3 = new java.util.zip.ZipInputStream
            r3.<init>(r2)
            java.lang.String r2 = r0.IsEnabledMessageCompanion
            com.airbnb.lottie.LottieResult r2 = com.airbnb.lottie.LottieCompositionFactory.FlutterError(r3, r2)
            goto L2b
        L25:
            java.lang.String r3 = r0.IsEnabledMessageCompanion
            com.airbnb.lottie.LottieResult r2 = com.airbnb.lottie.LottieCompositionFactory.FlutterError(r2, r3)
        L2b:
            V r3 = r2.IsEnabledMessageCompanion
            if (r3 == 0) goto L34
            V r2 = r2.IsEnabledMessageCompanion
            com.airbnb.lottie.LottieComposition r2 = (com.airbnb.lottie.LottieComposition) r2
            goto L35
        L34:
            r2 = 0
        L35:
            if (r2 == 0) goto L3d
            com.airbnb.lottie.LottieResult r3 = new com.airbnb.lottie.LottieResult
            r3.<init>(r2)
            return r3
        L3d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Animation for "
            r2.<init>(r3)
            java.lang.String r3 = r0.IsEnabledMessageCompanion
            r2.append(r3)
            java.lang.String r3 = " not found in cache. Fetching from network."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.airbnb.lottie.utils.Logger.ColorUtils(r2)
            com.airbnb.lottie.LottieResult r2 = r0.ColorUtilsCompanion()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.network.NetworkFetcher.ColorUtilsCompanion(android.content.Context, java.lang.String):com.airbnb.lottie.LottieResult");
    }

    private NetworkFetcher(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        this.ColorUtils = applicationContext;
        this.IsEnabledMessageCompanion = str;
        this.FlutterError = new NetworkCache(applicationContext, str);
    }

    private LottieResult<LottieComposition> ColorUtilsCompanion() {
        try {
            return IsEnabledMessageCompanion();
        } catch (IOException e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa A[Catch: all -> 0x0161, Exception -> 0x0163, Merged into TryCatch #0 {all -> 0x0161, Exception -> 0x0163, blocks: (B:3:0x0028, B:5:0x0031, B:8:0x003b, B:12:0x0044, B:16:0x0052, B:20:0x0080, B:21:0x00a5, B:23:0x00aa, B:25:0x00ea, B:26:0x0110, B:30:0x011d, B:17:0x0056, B:19:0x005e, B:33:0x012b, B:39:0x0164), top: B:44:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.airbnb.lottie.LottieResult IsEnabledMessageCompanion() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.network.NetworkFetcher.IsEnabledMessageCompanion():com.airbnb.lottie.LottieResult");
    }

    private static String FlutterError(HttpURLConnection httpURLConnection) throws Exception {
        Callback.getResponseCode(httpURLConnection);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                        sb.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } finally {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused2) {
                    }
                }
            } catch (Exception e) {
                throw e;
            }
        }
        return sb.toString();
    }
}
