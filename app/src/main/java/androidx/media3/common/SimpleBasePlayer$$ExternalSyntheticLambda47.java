package androidx.media3.common;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class SimpleBasePlayer$$ExternalSyntheticLambda47 implements ListenerSet.IterationFinishedEvent {
    public final /* synthetic */ SimpleBasePlayer ColorUtils;

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public final void FlutterError(Object obj, FlagSet flagSet) {
        ((Player.Listener) obj).onEvents(this.ColorUtils, new Player.Events(flagSet));
    }
}
