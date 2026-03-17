package com.bumptech.glide.util;

import android.graphics.Bitmap;
import android.os.Looper;
import com.bumptech.glide.load.model.Model;
import com.google.common.base.Ascii;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class Util {
    private static final char[] ColorUtils = "0123456789abcdef".toCharArray();
    private static final char[] ColorUtilsCompanion = new char[64];

    public static int ColorUtils(int i) {
        return i + 527;
    }

    public static int ColorUtilsCompanion(boolean z, int i) {
        return (i * 31) + (z ? 1 : 0);
    }

    public static int IsEnabledMessage(int i, int i2) {
        return (i2 * 31) + i;
    }

    public static boolean IsEnabledMessageCompanion(int i, int i2) {
        return (i > 0 || i == Integer.MIN_VALUE) && (i2 > 0 || i2 == Integer.MIN_VALUE);
    }

    private Util() {
    }

    public static String ColorUtilsCompanion(byte[] bArr) {
        String str;
        char[] cArr = ColorUtilsCompanion;
        synchronized (cArr) {
            for (int i = 0; i < bArr.length; i++) {
                byte b = bArr[i];
                int i2 = i * 2;
                char[] cArr2 = ColorUtils;
                cArr[i2] = cArr2[(b & 255) >>> 4];
                cArr[i2 + 1] = cArr2[b & Ascii.SI];
            }
            str = new String(cArr);
        }
        return str;
    }

    public static int IsEnabledMessage(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            StringBuilder sb = new StringBuilder("Cannot obtain size for recycled Bitmap: ");
            sb.append(bitmap);
            sb.append("[");
            sb.append(bitmap.getWidth());
            sb.append("x");
            sb.append(bitmap.getHeight());
            sb.append("] ");
            sb.append(bitmap.getConfig());
            throw new IllegalStateException(sb.toString());
        }
        try {
            return bitmap.getAllocationByteCount();
        } catch (NullPointerException unused) {
            return bitmap.getHeight() * bitmap.getRowBytes();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.util.Util$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessage[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IsEnabledMessage[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static boolean IsEnabledMessage() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static <T> Queue<T> IsEnabledMessageCompanion(int i) {
        return new ArrayDeque(i);
    }

    public static <T> List<T> IsEnabledMessageCompanion(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static boolean ColorUtilsCompanion(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static boolean ColorUtils(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj instanceof Model) {
            return ((Model) obj).ColorUtils();
        }
        return obj.equals(obj2);
    }

    public static int ColorUtilsCompanion(float f, int i) {
        return (i * 31) + Float.floatToIntBits(f);
    }

    public static int IsEnabledMessageCompanion(Object obj, int i) {
        return (i * 31) + (obj == null ? 0 : obj.hashCode());
    }

    public static void FlutterError() {
        if (!(!(Looper.myLooper() == Looper.getMainLooper()))) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    public static void ColorUtilsCompanion() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    public static int ColorUtils(int i, int i2, Bitmap.Config config) {
        int i3 = i * i2;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i4 = AnonymousClass1.IsEnabledMessage[config.ordinal()];
        int i5 = 1;
        if (i4 != 1) {
            i5 = 2;
            if (i4 != 2 && i4 != 3) {
                i5 = 4;
                if (i4 == 4) {
                    i5 = 8;
                }
            }
        }
        return i3 * i5;
    }

    public static int IsEnabledMessageCompanion(float f) {
        return Float.floatToIntBits(f) + 527;
    }

    public static boolean ColorUtils() {
        return !(Looper.myLooper() == Looper.getMainLooper());
    }
}
