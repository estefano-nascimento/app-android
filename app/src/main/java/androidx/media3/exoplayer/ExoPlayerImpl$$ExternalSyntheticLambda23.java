package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ExoPlayerImpl$$ExternalSyntheticLambda23 implements ListenerSet.Event {
    public final /* synthetic */ ExoPlayerImpl FlutterError;

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void FlutterError(Object obj) {
        ((Player.Listener) obj).onPlaylistMetadataChanged(this.FlutterError.WakelockPlusApi);
    }
}
