package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class Downsampler {
    private static final Set<ImageHeaderParser.ImageType> ArtificialStackFrames;
    public static final Option<Boolean> ColorUtils;
    public static final Option<Boolean> FlutterError;
    static final DecodeCallbacks IsEnabledMessageCompanion;
    private static final Set<String> WakelockPlusApi;
    private static final Queue<BitmapFactory.Options> WakelockPlusApiCompanion;
    final ArrayPool Messages_gKt;
    final List<ImageHeaderParser> ToggleMessageCompanion;
    private final BitmapPool WakelockPlusApiCodec;
    private final HardwareConfigState WakelockPlusApiCompanionExternalSyntheticLambda0 = HardwareConfigState.FlutterError();
    private final DisplayMetrics WakelockPlusApiCompanioncodec2;
    public static final Option<DecodeFormat> IsEnabledMessage = Option.IsEnabledMessageCompanion("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.IsEnabledMessageCompanion);
    public static final Option<PreferredColorSpace> ToggleMessage = Option.IsEnabledMessageCompanion("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", PreferredColorSpace.SRGB);

    @Deprecated
    public static final Option<DownsampleStrategy> ColorUtilsCompanion = DownsampleStrategy.WakelockPlusApi;

    public interface DecodeCallbacks {
        void ColorUtilsCompanion(BitmapPool bitmapPool, Bitmap bitmap) throws IOException;

        void IsEnabledMessage();
    }

    public static boolean FlutterError() {
        return true;
    }

    public static boolean IsEnabledMessageCompanion() {
        return true;
    }

    static {
        Boolean bool = Boolean.FALSE;
        ColorUtils = Option.IsEnabledMessageCompanion("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        FlutterError = Option.IsEnabledMessageCompanion("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        WakelockPlusApi = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        IsEnabledMessageCompanion = new DecodeCallbacks() { // from class: com.bumptech.glide.load.resource.bitmap.Downsampler.1
            @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
            public final void ColorUtilsCompanion(BitmapPool bitmapPool, Bitmap bitmap) {
            }

            @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
            public final void IsEnabledMessage() {
            }
        };
        ArtificialStackFrames = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        WakelockPlusApiCompanion = Util.IsEnabledMessageCompanion(0);
    }

    public Downsampler(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, BitmapPool bitmapPool, ArrayPool arrayPool) {
        this.ToggleMessageCompanion = list;
        this.WakelockPlusApiCompanioncodec2 = (DisplayMetrics) Preconditions.IsEnabledMessage(displayMetrics);
        this.WakelockPlusApiCodec = (BitmapPool) Preconditions.IsEnabledMessage(bitmapPool);
        this.Messages_gKt = (ArrayPool) Preconditions.IsEnabledMessage(arrayPool);
    }

    public static boolean ColorUtils() {
        return ParcelFileDescriptorRewinder.IsEnabledMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x0408 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final com.bumptech.glide.load.engine.Resource<android.graphics.Bitmap> IsEnabledMessage(com.bumptech.glide.load.resource.bitmap.ImageReader r31, int r32, int r33, com.bumptech.glide.load.Options r34, com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1046
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.Downsampler.IsEnabledMessage(com.bumptech.glide.load.resource.bitmap.ImageReader, int, int, com.bumptech.glide.load.Options, com.bumptech.glide.load.resource.bitmap.Downsampler$DecodeCallbacks):com.bumptech.glide.load.engine.Resource");
    }

    private static int[] ColorUtilsCompanion(ImageReader imageReader, BitmapFactory.Options options, DecodeCallbacks decodeCallbacks, BitmapPool bitmapPool) throws IOException {
        options.inJustDecodeBounds = true;
        FlutterError(imageReader, options, decodeCallbacks, bitmapPool);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Bitmap FlutterError(com.bumptech.glide.load.resource.bitmap.ImageReader r6, android.graphics.BitmapFactory.Options r7, com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks r8, com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool r9) throws java.io.IOException {
        /*
            boolean r0 = r7.inJustDecodeBounds
            if (r0 != 0) goto La
            r8.IsEnabledMessage()
            r6.IsEnabledMessage()
        La:
            int r0 = r7.outWidth
            int r1 = r7.outHeight
            java.lang.String r2 = r7.outMimeType
            java.util.concurrent.locks.Lock r3 = com.bumptech.glide.load.resource.bitmap.TransformationUtils.ColorUtils()
            r3.lock()
            android.graphics.Bitmap r6 = r6.ColorUtils(r7)     // Catch: java.lang.Throwable -> L23 java.lang.IllegalArgumentException -> L25
        L1b:
            java.util.concurrent.locks.Lock r7 = com.bumptech.glide.load.resource.bitmap.TransformationUtils.ColorUtils()
            r7.unlock()
            return r6
        L23:
            r6 = move-exception
            goto L6a
        L25:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            java.lang.String r5 = "Exception decoding bitmap, outWidth: "
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L23
            r4.append(r0)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = ", outHeight: "
            r4.append(r0)     // Catch: java.lang.Throwable -> L23
            r4.append(r1)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = ", outMimeType: "
            r4.append(r0)     // Catch: java.lang.Throwable -> L23
            r4.append(r2)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = ", inBitmap: "
            r4.append(r0)     // Catch: java.lang.Throwable -> L23
            android.graphics.Bitmap r0 = r7.inBitmap     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = FlutterError(r0)     // Catch: java.lang.Throwable -> L23
            r4.append(r0)     // Catch: java.lang.Throwable -> L23
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L23
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L23
            r0.<init>(r1, r3)     // Catch: java.lang.Throwable -> L23
            android.graphics.Bitmap r1 = r7.inBitmap     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L69
            android.graphics.Bitmap r1 = r7.inBitmap     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L68
            r9.FlutterError(r1)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L68
            r1 = 0
            r7.inBitmap = r1     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L68
            android.graphics.Bitmap r6 = FlutterError(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L68
            goto L1b
        L68:
            throw r0     // Catch: java.lang.Throwable -> L23
        L69:
            throw r0     // Catch: java.lang.Throwable -> L23
        L6a:
            java.util.concurrent.locks.Lock r7 = com.bumptech.glide.load.resource.bitmap.TransformationUtils.ColorUtils()
            r7.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.Downsampler.FlutterError(com.bumptech.glide.load.resource.bitmap.ImageReader, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.Downsampler$DecodeCallbacks, com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool):android.graphics.Bitmap");
    }

    private static boolean IsEnabledMessageCompanion(BitmapFactory.Options options) {
        return options.inTargetDensity > 0 && options.inDensity > 0 && options.inTargetDensity != options.inDensity;
    }

    private static String FlutterError(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(" (");
        sb.append(bitmap.getAllocationByteCount());
        sb.append(")");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(bitmap.getWidth());
        sb2.append("x");
        sb2.append(bitmap.getHeight());
        sb2.append("] ");
        sb2.append(bitmap.getConfig());
        sb2.append(string);
        return sb2.toString();
    }

    private static BitmapFactory.Options ColorUtilsCompanion() {
        BitmapFactory.Options optionsPoll;
        synchronized (Downsampler.class) {
            Queue<BitmapFactory.Options> queue = WakelockPlusApiCompanion;
            synchronized (queue) {
                optionsPoll = queue.poll();
            }
            if (optionsPoll == null) {
                optionsPoll = new BitmapFactory.Options();
                ColorUtils(optionsPoll);
            }
        }
        return optionsPoll;
    }

    private static void ColorUtils(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }
}
