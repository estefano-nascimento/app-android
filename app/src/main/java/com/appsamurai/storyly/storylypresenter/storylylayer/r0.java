package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class r0 extends Lambda implements Function0<Bitmap> {
    public final /* synthetic */ d0 a;

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        return this.a.a(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(d0 d0Var) {
        super(0);
        this.a = d0Var;
    }
}
