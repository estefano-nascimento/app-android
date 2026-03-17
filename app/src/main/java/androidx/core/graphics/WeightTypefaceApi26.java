package androidx.core.graphics;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.collection.LongSparseArray;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
final class WeightTypefaceApi26 {
    private static final Method ColorUtils;
    private static final Field ColorUtilsCompanion;
    private static final Constructor<Typeface> FlutterError;
    private static final LongSparseArray<SparseArray<Typeface>> IsEnabledMessage;
    private static final Object IsEnabledMessageCompanion;

    static {
        Field declaredField;
        Method declaredMethod;
        Constructor<Typeface> declaredConstructor;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredMethod = Typeface.class.getDeclaredMethod("nativeCreateFromTypefaceWithExactStyle", Long.TYPE, Integer.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(Long.TYPE);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException unused) {
            declaredField = null;
            declaredMethod = null;
            declaredConstructor = null;
        }
        ColorUtilsCompanion = declaredField;
        ColorUtils = declaredMethod;
        FlutterError = declaredConstructor;
        IsEnabledMessage = new LongSparseArray<>(3);
        IsEnabledMessageCompanion = new Object();
    }

    private WeightTypefaceApi26() {
    }
}
