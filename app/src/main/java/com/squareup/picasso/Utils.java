package com.squareup.picasso;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheDataSink;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
final class Utils {
    static final StringBuilder IsEnabledMessageCompanion = new StringBuilder();
    private static final ByteString ColorUtilsCompanion = ByteString.ColorUtilsCompanion("RIFF");
    private static final ByteString FlutterError = ByteString.ColorUtilsCompanion("WEBP");

    static void ColorUtils(String str, String str2, String str3) {
    }

    static void IsEnabledMessageCompanion(String str, String str2, String str3, String str4) {
    }

    private Utils() {
    }

    static int IsEnabledMessageCompanion(Bitmap bitmap) {
        int allocationByteCount = bitmap.getAllocationByteCount();
        if (allocationByteCount >= 0) {
            return allocationByteCount;
        }
        StringBuilder sb = new StringBuilder("Negative size: ");
        sb.append(bitmap);
        throw new IllegalStateException(sb.toString());
    }

    static <T> T ColorUtils(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    static String IsEnabledMessageCompanion(BitmapHunter bitmapHunter) {
        return IsEnabledMessage(bitmapHunter, "");
    }

    static String IsEnabledMessage(BitmapHunter bitmapHunter, String str) {
        StringBuilder sb = new StringBuilder(str);
        Action action = bitmapHunter.IsEnabledMessage;
        if (action != null) {
            sb.append(action.WakelockPlusApiCompanion.IsEnabledMessage());
        }
        List<Action> list = bitmapHunter.FlutterError;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (i > 0 || action != null) {
                    sb.append(", ");
                }
                sb.append(list.get(i).WakelockPlusApiCompanion.IsEnabledMessage());
            }
        }
        return sb.toString();
    }

    static File FlutterError(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    static long FlutterError(File file) {
        long blockCountLong;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            blockCountLong = (statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 50;
        } catch (IllegalArgumentException unused) {
            blockCountLong = 5242880;
        }
        return Math.max(Math.min(blockCountLong, 52428800L), CacheDataSink.DEFAULT_FRAGMENT_SIZE);
    }

    static int IsEnabledMessageCompanion(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        return (int) ((((long) ((context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass())) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 7);
    }

    static boolean IsEnabledMessage(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (NullPointerException | SecurityException unused) {
            return false;
        }
    }

    static <T> T FlutterError(Context context, String str) {
        return (T) context.getSystemService(str);
    }

    static boolean IsEnabledMessageCompanion(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    static boolean ColorUtils(BufferedSource bufferedSource) throws IOException {
        return bufferedSource.IsEnabledMessageCompanion(0L, ColorUtilsCompanion) && bufferedSource.IsEnabledMessageCompanion(8L, FlutterError);
    }

    static int FlutterError(Resources resources, Request request) throws FileNotFoundException {
        if (request.WakelockPlusApiCodec != 0 || request.ICustomTabsCallbackDefault == null) {
            return request.WakelockPlusApiCodec;
        }
        String authority = request.ICustomTabsCallbackDefault.getAuthority();
        if (authority == null) {
            StringBuilder sb = new StringBuilder("No package provided: ");
            sb.append(request.ICustomTabsCallbackDefault);
            throw new FileNotFoundException(sb.toString());
        }
        List<String> pathSegments = request.ICustomTabsCallbackDefault.getPathSegments();
        if (pathSegments == null || pathSegments.isEmpty()) {
            StringBuilder sb2 = new StringBuilder("No path segments: ");
            sb2.append(request.ICustomTabsCallbackDefault);
            throw new FileNotFoundException(sb2.toString());
        }
        if (pathSegments.size() == 1) {
            try {
                return Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                StringBuilder sb3 = new StringBuilder("Last path segment is not a resource ID: ");
                sb3.append(request.ICustomTabsCallbackDefault);
                throw new FileNotFoundException(sb3.toString());
            }
        }
        if (pathSegments.size() == 2) {
            return resources.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
        }
        StringBuilder sb4 = new StringBuilder("More than two path segments: ");
        sb4.append(request.ICustomTabsCallbackDefault);
        throw new FileNotFoundException(sb4.toString());
    }

    static Resources FlutterError(Context context, Request request) throws FileNotFoundException {
        if (request.WakelockPlusApiCodec != 0 || request.ICustomTabsCallbackDefault == null) {
            return context.getResources();
        }
        String authority = request.ICustomTabsCallbackDefault.getAuthority();
        if (authority == null) {
            StringBuilder sb = new StringBuilder("No package provided: ");
            sb.append(request.ICustomTabsCallbackDefault);
            throw new FileNotFoundException(sb.toString());
        }
        try {
            return context.getPackageManager().getResourcesForApplication(authority);
        } catch (PackageManager.NameNotFoundException unused) {
            StringBuilder sb2 = new StringBuilder("Unable to obtain resources for package: ");
            sb2.append(request.ICustomTabsCallbackDefault);
            throw new FileNotFoundException(sb2.toString());
        }
    }

    static void IsEnabledMessage(Looper looper) {
        Handler handler = new Handler(looper) { // from class: com.squareup.picasso.Utils.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                sendMessageDelayed(obtainMessage(), 1000L);
            }
        };
        handler.sendMessageDelayed(handler.obtainMessage(), 1000L);
    }

    static class PicassoThreadFactory implements ThreadFactory {
        PicassoThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new PicassoThread(runnable);
        }
    }

    static class PicassoThread extends Thread {
        PicassoThread(Runnable runnable) {
            super(runnable);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    static void ColorUtilsCompanion() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    static String ColorUtils(Request request) {
        StringBuilder sb = IsEnabledMessageCompanion;
        if (request.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            sb.ensureCapacity(request.WakelockPlusApiCompanionExternalSyntheticLambda1.length() + 50);
            sb.append(request.WakelockPlusApiCompanionExternalSyntheticLambda1);
        } else if (request.ICustomTabsCallbackDefault != null) {
            String string = request.ICustomTabsCallbackDefault.toString();
            sb.ensureCapacity(string.length() + 50);
            sb.append(string);
        } else {
            sb.ensureCapacity(50);
            sb.append(request.WakelockPlusApiCodec);
        }
        sb.append('\n');
        if (request.ArtificialStackFrames != 0.0f) {
            sb.append("rotation:");
            sb.append(request.ArtificialStackFrames);
            if (request.ColorUtilsCompanion) {
                sb.append('@');
                sb.append(request.WakelockPlusApiCompanionExternalSyntheticLambda0);
                sb.append('x');
                sb.append(request.WakelockPlusApiCompanioncodec2);
            }
            sb.append('\n');
        }
        if (request.ICustomTabsCallback != 0 || request._BOUNDARY != 0) {
            sb.append("resize:");
            sb.append(request.ICustomTabsCallback);
            sb.append('x');
            sb.append(request._BOUNDARY);
            sb.append('\n');
        }
        if (request.FlutterError) {
            sb.append("centerCrop:");
            sb.append(request.IsEnabledMessageCompanion);
            sb.append('\n');
        } else if (request.IsEnabledMessage) {
            sb.append("centerInside");
            sb.append('\n');
        }
        if (request.CoroutineDebuggingKt != null) {
            int size = request.CoroutineDebuggingKt.size();
            for (int i = 0; i < size; i++) {
                sb.append(request.CoroutineDebuggingKt.get(i).ColorUtilsCompanion());
                sb.append('\n');
            }
        }
        String string2 = sb.toString();
        sb.setLength(0);
        return string2;
    }
}
