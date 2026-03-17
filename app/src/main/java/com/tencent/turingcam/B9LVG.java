package com.tencent.turingcam;

import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class B9LVG extends rBDKv {
    public final AtomicReference<String> a = new AtomicReference<>(null);
    public final boolean b;

    public B9LVG(boolean z) {
        this.b = z;
    }

    public String toString() {
        synchronized (this.a) {
            String str = this.a.get();
            if (str != null) {
                return str;
            }
            try {
                this.a.wait(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            } catch (InterruptedException unused) {
            }
            return this.a.get();
        }
    }
}
