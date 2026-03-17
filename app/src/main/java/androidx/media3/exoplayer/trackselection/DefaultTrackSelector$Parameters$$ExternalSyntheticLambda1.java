package androidx.media3.exoplayer.trackselection;

import android.os.Bundle;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import com.google.common.base.Function;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DefaultTrackSelector$Parameters$$ExternalSyntheticLambda1 implements Function {
    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        DefaultTrackSelector.SelectionOverride selectionOverride = (DefaultTrackSelector.SelectionOverride) obj;
        Bundle bundle = new Bundle();
        bundle.putInt(DefaultTrackSelector.SelectionOverride.ColorUtils, selectionOverride.IsEnabledMessageCompanion);
        bundle.putIntArray(DefaultTrackSelector.SelectionOverride.FlutterError, selectionOverride.WakelockPlusApiCompanion);
        bundle.putInt(DefaultTrackSelector.SelectionOverride.ColorUtilsCompanion, selectionOverride.Messages_gKt);
        return bundle;
    }
}
