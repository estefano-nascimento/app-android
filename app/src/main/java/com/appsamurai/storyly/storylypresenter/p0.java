package com.appsamurai.storyly.storylypresenter;

import com.appsamurai.storyly.storylypresenter.storylyfooter.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class p0 extends Lambda implements Function2<Long, Long, Unit> {
    public final /* synthetic */ m a;

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(Long l, Long l2) {
        long jLongValue = l.longValue();
        long jLongValue2 = l2.longValue();
        com.appsamurai.storyly.data.m0 storylyItem = this.a.getStorylyItem();
        if (storylyItem != null) {
            storylyItem.s = jLongValue;
        }
        com.appsamurai.storyly.data.m0 storylyItem2 = this.a.getStorylyItem();
        if (storylyItem2 != null) {
            storylyItem2.i = Long.valueOf(jLongValue2);
        }
        com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = this.a.getStorylyLayerContainerView();
        com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
        if (d0VarA != null) {
            d0VarA.a(Long.valueOf(jLongValue), Long.valueOf(jLongValue2));
        }
        a.C0187a c0187a = this.a.getStorylyFooterView().c;
        if (c0187a != null) {
            c0187a.a(Long.valueOf(jLongValue), Long.valueOf(jLongValue2));
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(m mVar) {
        super(2);
        this.a = mVar;
    }
}
