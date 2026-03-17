package com.appsamurai.storyly.util.animation.emitters;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public Function0<Unit> a;

    public abstract void a(float f);

    public abstract boolean a();

    public final void a(Function0<Unit> function0) {
        this.a = function0;
    }
}
