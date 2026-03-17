package androidx.media3.exoplayer.trackselection;

import android.os.Bundle;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.exoplayer.source.TrackGroupArray;
import com.google.common.base.Function;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DefaultTrackSelector$Parameters$$ExternalSyntheticLambda0 implements Function {
    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(TrackGroupArray.IsEnabledMessage, BundleCollectionUtil.IsEnabledMessage(((TrackGroupArray) obj).ColorUtils, new Function() { // from class: androidx.media3.exoplayer.source.TrackGroupArray$$ExternalSyntheticLambda1
            @Override // com.google.common.base.Function
            public final Object apply(Object obj2) {
                return ((TrackGroup) obj2).FlutterError();
            }
        }));
        return bundle;
    }
}
