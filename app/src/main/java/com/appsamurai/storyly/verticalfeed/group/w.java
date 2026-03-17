package com.appsamurai.storyly.verticalfeed.group;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class w extends Lambda implements Function1<Integer, Unit> {
    public final /* synthetic */ g a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        Integer num2 = num;
        com.appsamurai.storyly.data.m0 storylyItem = this.a.getStorylyItem();
        if (storylyItem != null) {
            storylyItem.i = num2 == null ? null : Long.valueOf(num2.intValue());
        }
        this.a.j();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(g gVar) {
        super(1);
        this.a = gVar;
    }
}
