package com.appsamurai.storyly.verticalfeed;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class a0 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.a.getReelsDataManager().k();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(0);
        this.a = storylyVerticalFeedPresenterView;
    }
}
