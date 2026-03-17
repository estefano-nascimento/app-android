package com.appsamurai.storyly.storylypresenter.storylylayer;

import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements Runnable {
    public final /* synthetic */ s a;

    public u(s sVar) {
        this.a = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.a;
        ExoPlayer exoPlayer = sVar.r;
        if (exoPlayer != null && exoPlayer.isPlaying()) {
            sVar.u += 200;
            sVar.getOnSessionTimeUpdated$storyly_release().invoke(Long.valueOf(sVar.u));
        }
        this.a.getTimerHandler().postDelayed(this, 200L);
    }
}
