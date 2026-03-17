package androidx.media3.common;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class SimpleBasePlayer$$ExternalSyntheticLambda23 implements ListenerSet.Event {
    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void FlutterError(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }
}
