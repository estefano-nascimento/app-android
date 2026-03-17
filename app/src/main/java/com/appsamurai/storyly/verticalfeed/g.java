package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.data.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends Lambda implements Function2<f0, com.appsamurai.storyly.data.managers.processing.f, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(f0 f0Var, com.appsamurai.storyly.data.managers.processing.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        this.a.a(f0Var);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(2);
        this.a = storylyVerticalFeedPresenterView;
    }
}
