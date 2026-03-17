package com.airbnb.lottie;

import androidx.collection.ArraySet;
import androidx.core.util.Pair;
import com.airbnb.lottie.utils.MeanCalculator;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class PerformanceTracker {
    public boolean IsEnabledMessageCompanion = false;
    public final Set<FrameListener> IsEnabledMessage = new ArraySet();
    public final Map<String, MeanCalculator> ColorUtils = new HashMap();
    private final Comparator<Pair<String, Float>> FlutterError = new Comparator<Pair<String, Float>>() { // from class: com.airbnb.lottie.PerformanceTracker.1
        @Override // java.util.Comparator
        public /* synthetic */ int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = pair.ColorUtilsCompanion.floatValue();
            float fFloatValue2 = pair2.ColorUtilsCompanion.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    };

    public interface FrameListener {
    }
}
