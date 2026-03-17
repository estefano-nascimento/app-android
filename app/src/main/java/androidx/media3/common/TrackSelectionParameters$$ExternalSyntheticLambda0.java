package androidx.media3.common;

import android.os.Bundle;
import com.google.common.base.Function;
import com.google.common.primitives.Ints;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class TrackSelectionParameters$$ExternalSyntheticLambda0 implements Function {
    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) obj;
        Bundle bundle = new Bundle();
        bundle.putBundle(TrackSelectionOverride.IsEnabledMessageCompanion, trackSelectionOverride.ColorUtils.FlutterError());
        bundle.putIntArray(TrackSelectionOverride.FlutterError, Ints.toArray(trackSelectionOverride.ColorUtilsCompanion));
        return bundle;
    }
}
