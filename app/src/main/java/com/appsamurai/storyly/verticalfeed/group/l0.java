package com.appsamurai.storyly.verticalfeed.group;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class l0 extends Lambda implements Function1<Integer, Unit> {
    public final /* synthetic */ g a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        int iIntValue = num.intValue();
        g gVar = this.a;
        KProperty<Object>[] kPropertyArr = g.G;
        gVar.h();
        this.a.setStorylyCurrentIndex(Integer.valueOf(iIntValue));
        this.a.c();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(g gVar) {
        super(1);
        this.a = gVar;
    }
}
