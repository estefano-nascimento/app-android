package androidx.core.graphics;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.collection.LongSparseArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes6.dex */
final class WeightTypefaceApi14 {
    private static final Field ColorUtils;
    private static final LongSparseArray<SparseArray<Typeface>> ColorUtilsCompanion;
    private static final Object IsEnabledMessage;

    static {
        Field declaredField;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
        } catch (Exception unused) {
            declaredField = null;
        }
        ColorUtils = declaredField;
        ColorUtilsCompanion = new LongSparseArray<>(3);
        IsEnabledMessage = new Object();
    }

    private WeightTypefaceApi14() {
    }
}
