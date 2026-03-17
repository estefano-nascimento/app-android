package com.appsamurai.storyly.util.animation;

import com.appsamurai.storyly.util.animation.models.b;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final b a;
    public com.appsamurai.storyly.util.animation.modules.a b;
    public com.appsamurai.storyly.util.animation.modules.b c;
    public int[] d;
    public com.appsamurai.storyly.util.animation.models.c[] e;
    public com.appsamurai.storyly.util.animation.models.b[] f;
    public com.appsamurai.storyly.util.animation.models.a g;
    public com.appsamurai.storyly.util.animation.emitters.c h;

    public c(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "");
        this.a = bVar;
        Random random = new Random();
        this.b = new com.appsamurai.storyly.util.animation.modules.a(random);
        this.c = new com.appsamurai.storyly.util.animation.modules.b(random);
        this.d = new int[]{-65536};
        this.e = new com.appsamurai.storyly.util.animation.models.c[]{new com.appsamurai.storyly.util.animation.models.c(16, 0.0f, 2)};
        this.f = new com.appsamurai.storyly.util.animation.models.b[]{b.C0204b.a};
        this.g = new com.appsamurai.storyly.util.animation.models.a(false, 0L, false, false, 15);
    }

    public final boolean a() {
        com.appsamurai.storyly.util.animation.emitters.c cVar = this.h;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cVar = null;
        }
        return (cVar.g.a() && cVar.k.size() == 0) || (!cVar.h && cVar.k.size() == 0);
    }

    public final void b() {
        b bVar = this.a;
        Intrinsics.checkNotNullParameter(this, "");
        bVar.a.remove(this);
        com.appsamurai.storyly.util.animation.listeners.a aVar = bVar.c;
        if (aVar != null) {
            aVar.b(bVar, this, bVar.a.size());
        }
    }
}
