package com.appsamurai.storyly.verticalfeed.core;

import com.appsamurai.storyly.data.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends Lambda implements Function2<f0, com.appsamurai.storyly.data.managers.processing.f, Unit> {
    public final /* synthetic */ STRVerticalFeedView a;

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(f0 f0Var, com.appsamurai.storyly.data.managers.processing.f fVar) {
        com.appsamurai.storyly.data.managers.processing.f fVar2 = fVar;
        Intrinsics.checkNotNullParameter(fVar2, "");
        this.a.updateData(f0Var, fVar2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(STRVerticalFeedView sTRVerticalFeedView) {
        super(2);
        this.a = sTRVerticalFeedView;
    }
}
