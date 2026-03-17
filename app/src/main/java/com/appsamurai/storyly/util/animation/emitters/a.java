package com.appsamurai.storyly.util.animation.emitters;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {
    public int b;
    public boolean c;

    @Override // com.appsamurai.storyly.util.animation.emitters.b
    public final void a(float f) {
        if (this.c) {
            return;
        }
        this.c = true;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            Function0<Unit> function0 = this.a;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // com.appsamurai.storyly.util.animation.emitters.b
    public final boolean a() {
        return this.c;
    }
}
