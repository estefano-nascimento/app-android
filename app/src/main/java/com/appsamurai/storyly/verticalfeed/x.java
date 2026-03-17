package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class x extends Lambda implements Function1<i0, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(i0 i0Var) {
        i0 i0Var2 = i0Var;
        Intrinsics.checkNotNullParameter(i0Var2, "");
        if (!i0Var2.u) {
            for (m0 m0Var : i0Var2.f) {
                if (m0Var.r) {
                    m0Var.p = true;
                }
            }
            i0Var2.g();
            this.a.getSeenStateSharedPreferencesManager().a(CollectionsKt.listOf(i0Var2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(1);
        this.a = storylyVerticalFeedPresenterView;
    }
}
