package com.appsamurai.storyly.storylylist;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends Lambda implements Function2<Long, Long, Unit> {
    public final /* synthetic */ Long a;
    public final /* synthetic */ q b;

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(Long l, Long l2) {
        long jLongValue = l.longValue();
        long jLongValue2 = l2.longValue();
        Long l3 = this.a;
        long jLongValue3 = l3 == null ? jLongValue2 : l3.longValue();
        if (jLongValue3 <= jLongValue2) {
            jLongValue2 = jLongValue3;
        }
        if (jLongValue >= jLongValue2) {
            q.a(this.b);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Long l, q qVar) {
        super(2);
        this.a = l;
        this.b = qVar;
    }
}
