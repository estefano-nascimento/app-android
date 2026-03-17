package androidx.media3.exoplayer.trackselection;

import android.os.Bundle;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import com.google.common.base.Function;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DefaultTrackSelector$Parameters$Builder$$ExternalSyntheticLambda1 implements Function {
    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        return DefaultTrackSelector.SelectionOverride.IsEnabledMessage((Bundle) obj);
    }
}
