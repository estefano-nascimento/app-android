package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends Lambda implements Function1<Integer, Unit> {
    public final /* synthetic */ m a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        Integer num2 = num;
        if (num2 != null) {
            m mVar = this.a;
            int iIntValue = num2.intValue();
            com.appsamurai.storyly.data.m0 storylyItem = mVar.getStorylyItem();
            if (storylyItem != null) {
                storylyItem.i = Long.valueOf(iIntValue);
            }
        }
        this.a.j();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(m mVar) {
        super(1);
        this.a = mVar;
    }
}
