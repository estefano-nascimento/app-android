package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class LottieComposition {
    public Map<String, List<Layer>> ArtificialStackFrames;
    public SparseArrayCompat<FontCharacter> ColorUtils;
    public float ColorUtilsCompanion;
    public Rect FlutterError;
    public Map<String, Font> IsEnabledMessage;
    public float IsEnabledMessageCompanion;
    public List<Layer> Messages_gKt;
    public List<Marker> ToggleMessage;
    public Map<String, LottieImageAsset> ToggleMessageCompanion;
    public boolean WakelockPlusApi;
    public LongSparseArray<Layer> WakelockPlusApiCompanion;
    public float WakelockPlusApiCompanioncodec2;
    public final PerformanceTracker WakelockPlusApiCodec = new PerformanceTracker();
    public final HashSet<String> WakelockPlusApiCompanionExternalSyntheticLambda0 = new HashSet<>();
    public int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;

    public final Marker IsEnabledMessageCompanion(String str) {
        this.ToggleMessage.size();
        for (int i = 0; i < this.ToggleMessage.size(); i++) {
            Marker marker = this.ToggleMessage.get(i);
            if (marker.matchesName(str)) {
                return marker;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<Layer> it = this.Messages_gKt.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString("\t"));
        }
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Deprecated
    public static class Factory {
        private Factory() {
        }

        static final class ListenerAdapter implements LottieListener<LottieComposition>, Cancellable {
            private boolean ColorUtilsCompanion;
            private final OnCompositionLoadedListener FlutterError;

            @Override // com.airbnb.lottie.LottieListener
            public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(LottieComposition lottieComposition) {
            }
        }
    }
}
