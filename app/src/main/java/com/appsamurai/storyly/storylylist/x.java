package com.appsamurai.storyly.storylylist;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends Lambda implements Function0<Boolean> {
    public final /* synthetic */ StorylyListRecyclerView a;

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Function0<Boolean> onStorylyViewVisibilityCheck$storyly_release = this.a.getOnStorylyViewVisibilityCheck$storyly_release();
        if (onStorylyViewVisibilityCheck$storyly_release == null) {
            return null;
        }
        return onStorylyViewVisibilityCheck$storyly_release.invoke();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(StorylyListRecyclerView storylyListRecyclerView) {
        super(0);
        this.a = storylyListRecyclerView;
    }
}
