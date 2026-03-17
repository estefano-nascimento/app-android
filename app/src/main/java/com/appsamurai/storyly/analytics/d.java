package com.appsamurai.storyly.analytics;

import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {
    public final /* synthetic */ c a;

    public d(c cVar) {
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Boolean boolInvoke;
        c cVar = this.a;
        if (cVar.d != null) {
            Function0<Boolean> function0 = cVar.e;
            cVar.b((function0 == null || (boolInvoke = function0.invoke()) == null) ? false : boolInvoke.booleanValue());
        }
        this.a.a().postDelayed(this, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }
}
