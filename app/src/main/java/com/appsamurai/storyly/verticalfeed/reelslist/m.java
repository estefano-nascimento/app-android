package com.appsamurai.storyly.verticalfeed.reelslist;

import com.appsamurai.storyly.data.i0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class m extends Lambda implements Function1<i0, a> {
    public final /* synthetic */ ReelsListRecyclerView a;

    @Override // kotlin.jvm.functions.Function1
    public final a invoke(i0 i0Var) {
        return ReelsListRecyclerView.a(this.a, i0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ReelsListRecyclerView reelsListRecyclerView) {
        super(1);
        this.a = reelsListRecyclerView;
    }
}
