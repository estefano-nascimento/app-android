package com.appsamurai.storyly.exoplayer2.common.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public class SystemClock implements Clock {
    @Override // com.appsamurai.storyly.exoplayer2.common.util.Clock
    public void onThreadBlocked() {
    }

    protected SystemClock() {
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.util.Clock
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.util.Clock
    public long elapsedRealtime() {
        return android.os.SystemClock.elapsedRealtime();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.util.Clock
    public long uptimeMillis() {
        return android.os.SystemClock.uptimeMillis();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.util.Clock
    public HandlerWrapper createHandler(Looper looper, Handler.Callback callback) {
        return new SystemHandlerWrapper(new Handler(looper, callback));
    }
}
