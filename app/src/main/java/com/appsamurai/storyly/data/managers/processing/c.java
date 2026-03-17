package com.appsamurai.storyly.data.managers.processing;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public d a;
    public f b;
    public Function0<Unit> c;
    public Function0<Unit> d;
    public c e;

    public c(d dVar, f fVar, Function0<Unit> function0, Function0<Unit> function02, c cVar) {
        Intrinsics.checkNotNullParameter(dVar, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        this.a = dVar;
        this.b = fVar;
        this.c = function0;
        this.d = function02;
        this.e = cVar;
    }
}
