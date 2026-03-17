package com.appsamurai.storyly.storylylist;

import com.appsamurai.storyly.data.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends Lambda implements Function1<i0, Unit> {
    public final /* synthetic */ StorylyListRecyclerView a;
    public final /* synthetic */ q b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(i0 i0Var) {
        i0 i0Var2 = i0Var;
        o oVarA = StorylyListRecyclerView.a(this.a, i0Var2);
        if (oVarA != null) {
            oVarA.d();
        }
        this.a.getStoryGroupVideoPlayer().a(i0Var2);
        this.b.a(this.a.getStoryGroupVideoPlayer().a(this.a.getVisibleStorylyGroupItems()), this.a.getVisibleStorylyGroupItems());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(StorylyListRecyclerView storylyListRecyclerView, q qVar) {
        super(1);
        this.a = storylyListRecyclerView;
        this.b = qVar;
    }
}
