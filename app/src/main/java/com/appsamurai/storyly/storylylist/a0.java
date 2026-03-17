package com.appsamurai.storyly.storylylist;

import com.appsamurai.storyly.data.i0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends Lambda implements Function1<i0, o> {
    public final /* synthetic */ StorylyListRecyclerView a;

    @Override // kotlin.jvm.functions.Function1
    public final o invoke(i0 i0Var) {
        return StorylyListRecyclerView.a(this.a, i0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(StorylyListRecyclerView storylyListRecyclerView) {
        super(1);
        this.a = storylyListRecyclerView;
    }
}
