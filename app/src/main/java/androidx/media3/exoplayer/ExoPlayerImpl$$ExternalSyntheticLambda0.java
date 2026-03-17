package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ExoPlayerImpl$$ExternalSyntheticLambda0 implements ListenerSet.Event {
    public final /* synthetic */ int IsEnabledMessageCompanion;

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void FlutterError(Object obj) {
        ((Player.Listener) obj).onAudioSessionIdChanged(this.IsEnabledMessageCompanion);
    }
}
