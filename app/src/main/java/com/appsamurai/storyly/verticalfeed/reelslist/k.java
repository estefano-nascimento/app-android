package com.appsamurai.storyly.verticalfeed.reelslist;

import com.appsamurai.storyly.data.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class k extends Lambda implements Function1<i0, Unit> {
    public final /* synthetic */ ReelsListRecyclerView a;
    public final /* synthetic */ com.appsamurai.storyly.storylylist.q b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(i0 i0Var) {
        a aVarA = ReelsListRecyclerView.a(this.a, i0Var);
        if (aVarA != null) {
            aVarA.h();
        }
        this.b.a(this.a.getStoryGroupVideoPlayer().a(this.a.getVisibleStorylyGroupItems()), this.a.getVisibleStorylyGroupItems());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ReelsListRecyclerView reelsListRecyclerView, com.appsamurai.storyly.storylylist.q qVar) {
        super(1);
        this.a = reelsListRecyclerView;
        this.b = qVar;
    }
}
