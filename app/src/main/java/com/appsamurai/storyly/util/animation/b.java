package com.appsamurai.storyly.util.animation;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b extends View {
    public final List<c> a;
    public a b;
    public com.appsamurai.storyly.util.animation.listeners.a c;

    public static final class a {
        public long a = -1;
    }

    public b(Context context) {
        super(context);
        this.a = new ArrayList();
        this.b = new a();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019b A[LOOP:1: B:15:0x0062->B:54:0x019b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a8 A[EDGE_INSN: B:70:0x01a8->B:56:0x01a8 BREAK  A[LOOP:1: B:15:0x0062->B:54:0x019b], SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instruction units count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.util.animation.b.onDraw(android.graphics.Canvas):void");
    }

    public final void setOnParticleSystemUpdateListener(com.appsamurai.storyly.util.animation.listeners.a aVar) {
        this.c = aVar;
    }

    public final com.appsamurai.storyly.util.animation.listeners.a getOnParticleSystemUpdateListener() {
        return this.c;
    }

    public final List<c> getActiveSystems() {
        return this.a;
    }
}
