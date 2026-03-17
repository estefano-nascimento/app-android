package com.appsamurai.storyly.verticalfeed.reelslist;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class j extends Lambda implements Function0<Boolean> {
    public final /* synthetic */ ReelsListRecyclerView a;

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Function0<Boolean> onVisibilityCheck$storyly_release = this.a.getOnVisibilityCheck$storyly_release();
        if (onVisibilityCheck$storyly_release == null) {
            return null;
        }
        return onVisibilityCheck$storyly_release.invoke();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ReelsListRecyclerView reelsListRecyclerView) {
        super(0);
        this.a = reelsListRecyclerView;
    }
}
