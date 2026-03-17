package com.appsamurai.storyly.storylypresenter;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q extends FunctionReferenceImpl implements Function0<Boolean> {
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(com.appsamurai.storyly.util.m.a((View) this.receiver));
    }

    public q(Object obj) {
        super(0, obj, com.appsamurai.storyly.util.m.class, "isLayoutDirectionLtr", "isLayoutDirectionLtr(Landroid/view/View;)Z", 1);
    }
}
