package androidx.transition;

import android.util.SparseArray;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;

/* JADX INFO: loaded from: classes2.dex */
class TransitionValuesMaps {
    final ArrayMap<View, TransitionValues> ColorUtils = new ArrayMap<>();
    final SparseArray<View> IsEnabledMessageCompanion = new SparseArray<>();
    final LongSparseArray<View> ColorUtilsCompanion = new LongSparseArray<>();
    final ArrayMap<String, View> IsEnabledMessage = new ArrayMap<>();

    TransitionValuesMaps() {
    }
}
