package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes6.dex */
class TileList<T> {
    Tile<T> ColorUtilsCompanion;
    final SparseArray<Tile<T>> FlutterError;

    public static class Tile<T> {
        public int ColorUtils;
        public final T[] ColorUtilsCompanion;
        public int IsEnabledMessage;
        Tile<T> IsEnabledMessageCompanion;

        public Tile(Class<T> cls, int i) {
            this.ColorUtilsCompanion = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        }
    }
}
