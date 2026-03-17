package com.appsamurai.storyly.verticalfeed.core;

import com.appsamurai.storyly.verticalfeed.reelslist.ReelsListRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class l extends Lambda implements Function0<Unit> {
    public final /* synthetic */ STRVerticalFeedView a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        ReelsListRecyclerView reelsListRecyclerView = this.a.get_reelsListRecyclerView();
        if (reelsListRecyclerView != null) {
            reelsListRecyclerView.d();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(STRVerticalFeedView sTRVerticalFeedView) {
        super(0);
        this.a = sTRVerticalFeedView;
    }
}
