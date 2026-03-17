package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public final class TransformationUtils {
    private static final Paint ColorUtils;
    private static final Lock FlutterError;
    private static final Set<String> IsEnabledMessageCompanion;
    private static final Paint IsEnabledMessage = new Paint(6);
    private static final Paint ColorUtilsCompanion = new Paint(7);

    interface DrawRoundedCornerFn {
        void FlutterError(Canvas canvas, Paint paint, RectF rectF);
    }

    public static boolean ColorUtilsCompanion(int i) {
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public static int FlutterError(int i) {
        switch (i) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        IsEnabledMessageCompanion = hashSet;
        FlutterError = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new NoLock();
        Paint paint = new Paint(7);
        ColorUtils = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    private TransformationUtils() {
    }

    public static Bitmap ColorUtils(BitmapPool bitmapPool, Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            width = i2 / bitmap.getHeight();
            width2 = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapIsEnabledMessage = bitmapPool.IsEnabledMessage(i, i2, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapIsEnabledMessage.setHasAlpha(bitmap.hasAlpha());
        IsEnabledMessageCompanion(bitmap, bitmapIsEnabledMessage, matrix);
        return bitmapIsEnabledMessage;
    }

    public static Bitmap IsEnabledMessageCompanion(BitmapPool bitmapPool, Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        float fMin = Math.min(i / bitmap.getWidth(), i2 / bitmap.getHeight());
        int iRound = Math.round(bitmap.getWidth() * fMin);
        int iRound2 = Math.round(bitmap.getHeight() * fMin);
        if (bitmap.getWidth() == iRound && bitmap.getHeight() == iRound2) {
            return bitmap;
        }
        Bitmap bitmapIsEnabledMessage = bitmapPool.IsEnabledMessage((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapIsEnabledMessage.setHasAlpha(bitmap.hasAlpha());
        if (Log.isLoggable("TransformationUtils", 2)) {
            bitmap.getWidth();
            bitmap.getHeight();
            bitmapIsEnabledMessage.getWidth();
            bitmapIsEnabledMessage.getHeight();
        }
        Matrix matrix = new Matrix();
        matrix.setScale(fMin, fMin);
        IsEnabledMessageCompanion(bitmap, bitmapIsEnabledMessage, matrix);
        return bitmapIsEnabledMessage;
    }

    public static Bitmap IsEnabledMessage(BitmapPool bitmapPool, Bitmap bitmap, int i, int i2) {
        return (bitmap.getWidth() > i || bitmap.getHeight() > i2) ? IsEnabledMessageCompanion(bitmapPool, bitmap, i, i2) : bitmap;
    }

    public static void IsEnabledMessage(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }

    public static Bitmap IsEnabledMessageCompanion(Bitmap bitmap, int i) {
        if (i == 0) {
            return bitmap;
        }
        try {
            Matrix matrix = new Matrix();
            matrix.setRotate(i);
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (Exception unused) {
            Log.isLoggable("TransformationUtils", 6);
            return bitmap;
        }
    }

    public static Bitmap IsEnabledMessageCompanion(BitmapPool bitmapPool, Bitmap bitmap, int i) {
        if (!ColorUtilsCompanion(i)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        switch (i) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap bitmapIsEnabledMessage = bitmapPool.IsEnabledMessage(Math.round(rectF.width()), Math.round(rectF.height()), bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        matrix.postTranslate(-rectF.left, -rectF.top);
        bitmapIsEnabledMessage.setHasAlpha(bitmap.hasAlpha());
        IsEnabledMessageCompanion(bitmap, bitmapIsEnabledMessage, matrix);
        return bitmapIsEnabledMessage;
    }

    public static Bitmap FlutterError(BitmapPool bitmapPool, Bitmap bitmap, int i, int i2) {
        Bitmap.Config config;
        int iMin = Math.min(i, i2);
        float f = iMin;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f / width, f / height);
        float f3 = width * fMax;
        float f4 = fMax * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap bitmapColorUtilsCompanion = ColorUtilsCompanion(bitmapPool, bitmap);
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGBA_F16;
        }
        Bitmap bitmapIsEnabledMessage = bitmapPool.IsEnabledMessage(iMin, iMin, config);
        bitmapIsEnabledMessage.setHasAlpha(true);
        Lock lock = FlutterError;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapIsEnabledMessage);
            canvas.drawCircle(f2, f2, f2, ColorUtilsCompanion);
            canvas.drawBitmap(bitmapColorUtilsCompanion, (Rect) null, rectF, ColorUtils);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapColorUtilsCompanion.equals(bitmap)) {
                bitmapPool.FlutterError(bitmapColorUtilsCompanion);
            }
            return bitmapIsEnabledMessage;
        } catch (Throwable th) {
            FlutterError.unlock();
            throw th;
        }
    }

    private static Bitmap ColorUtilsCompanion(BitmapPool bitmapPool, Bitmap bitmap) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGBA_F16;
        }
        if (config.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapIsEnabledMessage = bitmapPool.IsEnabledMessage(bitmap.getWidth(), bitmap.getHeight(), config);
        new Canvas(bitmapIsEnabledMessage).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapIsEnabledMessage;
    }

    public static Bitmap ColorUtilsCompanion(BitmapPool bitmapPool, Bitmap bitmap, final int i) {
        Preconditions.ColorUtilsCompanion(i > 0, "roundingRadius must be greater than 0.");
        return FlutterError(bitmapPool, bitmap, new DrawRoundedCornerFn() { // from class: com.bumptech.glide.load.resource.bitmap.TransformationUtils.1
            @Override // com.bumptech.glide.load.resource.bitmap.TransformationUtils.DrawRoundedCornerFn
            public final void FlutterError(Canvas canvas, Paint paint, RectF rectF) {
                float f = i;
                canvas.drawRoundRect(rectF, f, f, paint);
            }
        });
    }

    public static Bitmap FlutterError(BitmapPool bitmapPool, Bitmap bitmap, final float f, final float f2, final float f3, final float f4) {
        return FlutterError(bitmapPool, bitmap, new DrawRoundedCornerFn() { // from class: com.bumptech.glide.load.resource.bitmap.TransformationUtils.2
            @Override // com.bumptech.glide.load.resource.bitmap.TransformationUtils.DrawRoundedCornerFn
            public final void FlutterError(Canvas canvas, Paint paint, RectF rectF) {
                Path path = new Path();
                float f5 = f;
                float f6 = f2;
                float f7 = f3;
                float f8 = f4;
                path.addRoundRect(rectF, new float[]{f5, f5, f6, f6, f7, f7, f8, f8}, Path.Direction.CW);
                canvas.drawPath(path, paint);
            }
        });
    }

    private static Bitmap FlutterError(BitmapPool bitmapPool, Bitmap bitmap, DrawRoundedCornerFn drawRoundedCornerFn) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGBA_F16;
        }
        Bitmap bitmapColorUtilsCompanion = ColorUtilsCompanion(bitmapPool, bitmap);
        Bitmap bitmapIsEnabledMessage = bitmapPool.IsEnabledMessage(bitmapColorUtilsCompanion.getWidth(), bitmapColorUtilsCompanion.getHeight(), config);
        bitmapIsEnabledMessage.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapColorUtilsCompanion, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapIsEnabledMessage.getWidth(), bitmapIsEnabledMessage.getHeight());
        Lock lock = FlutterError;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapIsEnabledMessage);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            drawRoundedCornerFn.FlutterError(canvas, paint, rectF);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapColorUtilsCompanion.equals(bitmap)) {
                bitmapPool.FlutterError(bitmapColorUtilsCompanion);
            }
            return bitmapIsEnabledMessage;
        } catch (Throwable th) {
            FlutterError.unlock();
            throw th;
        }
    }

    private static void IsEnabledMessageCompanion(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        Lock lock = FlutterError;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, IsEnabledMessage);
            canvas.setBitmap(null);
            lock.unlock();
        } catch (Throwable th) {
            FlutterError.unlock();
            throw th;
        }
    }

    static final class NoLock implements Lock {
        @Override // java.util.concurrent.locks.Lock
        public final void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public final void lockInterruptibly() throws InterruptedException {
        }

        @Override // java.util.concurrent.locks.Lock
        public final boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public final boolean tryLock(long j, TimeUnit timeUnit) throws InterruptedException {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public final void unlock() {
        }

        NoLock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public final Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }
    }

    public static Lock ColorUtils() {
        return FlutterError;
    }
}
