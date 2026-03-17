package com.appsamurai.storyly.core;

import android.app.Dialog;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends Dialog {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public abstract void a();

    public abstract void b();
}
