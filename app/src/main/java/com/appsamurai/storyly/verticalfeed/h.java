package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.data.i0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class h extends Lambda implements Function4<List<? extends i0>, com.appsamurai.storyly.data.managers.processing.f, com.appsamurai.storyly.data.managers.network.f, Long, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(List<? extends i0> list, com.appsamurai.storyly.data.managers.processing.f fVar, com.appsamurai.storyly.data.managers.network.f fVar2, Long l) {
        List<? extends i0> list2 = list;
        com.appsamurai.storyly.data.managers.processing.f fVar3 = fVar;
        com.appsamurai.storyly.data.managers.network.f fVar4 = fVar2;
        long jLongValue = l.longValue();
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(fVar3, "");
        Intrinsics.checkNotNullParameter(fVar4, "");
        this.a.a(list2, fVar3, fVar4, jLongValue);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(4);
        this.a = storylyVerticalFeedPresenterView;
    }
}
