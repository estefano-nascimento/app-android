package com.appsamurai.storyly;

import com.appsamurai.storyly.storylylist.StorylyListRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class u extends Lambda implements Function0<Unit> {
    public final /* synthetic */ StorylyView a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        StorylyListRecyclerView storylyListRecyclerView = this.a.get_storylyListRecyclerView();
        if (storylyListRecyclerView != null) {
            storylyListRecyclerView.e();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(StorylyView storylyView) {
        super(0);
        this.a = storylyView;
    }
}
