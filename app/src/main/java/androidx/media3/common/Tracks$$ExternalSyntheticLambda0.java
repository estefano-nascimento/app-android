package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.Tracks;
import com.google.common.base.Function;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class Tracks$$ExternalSyntheticLambda0 implements Function {
    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        Tracks.Group group = (Tracks.Group) obj;
        Bundle bundle = new Bundle();
        bundle.putBundle(Tracks.Group.ColorUtils, group.WakelockPlusApiCompanion.FlutterError());
        bundle.putIntArray(Tracks.Group.FlutterError, group.ToggleMessage);
        bundle.putBooleanArray(Tracks.Group.ColorUtilsCompanion, group.WakelockPlusApi);
        bundle.putBoolean(Tracks.Group.IsEnabledMessage, group.IsEnabledMessageCompanion);
        return bundle;
    }
}
