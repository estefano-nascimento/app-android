package androidx.core.graphics;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.collection.LongSparseArray;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
final class WeightTypefaceApi21 {
    private static final Constructor<Typeface> ColorUtils;
    private static final Method ColorUtilsCompanion;
    private static final Method FlutterError;
    private static final Object IsEnabledMessage;
    private static final Field IsEnabledMessageCompanion;
    private static final LongSparseArray<SparseArray<Typeface>> Messages_gKt;

    static {
        Field declaredField;
        Method declaredMethod;
        Method declaredMethod2;
        Constructor<Typeface> declaredConstructor;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredMethod2 = Typeface.class.getDeclaredMethod("nativeCreateFromTypeface", Long.TYPE, Integer.TYPE);
            declaredMethod2.setAccessible(true);
            declaredMethod = Typeface.class.getDeclaredMethod("nativeCreateWeightAlias", Long.TYPE, Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(Long.TYPE);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException unused) {
            declaredField = null;
            declaredMethod = null;
            declaredMethod2 = null;
            declaredConstructor = null;
        }
        IsEnabledMessageCompanion = declaredField;
        FlutterError = declaredMethod2;
        ColorUtilsCompanion = declaredMethod;
        ColorUtils = declaredConstructor;
        Messages_gKt = new LongSparseArray<>(3);
        IsEnabledMessage = new Object();
    }

    private WeightTypefaceApi21() {
    }
}
