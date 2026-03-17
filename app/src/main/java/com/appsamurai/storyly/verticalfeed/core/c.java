package com.appsamurai.storyly.verticalfeed.core;

import com.appsamurai.storyly.data.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends Lambda implements Function2<i0, i0, Unit> {
    public final /* synthetic */ STRVerticalFeedView a;

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(i0 i0Var, i0 i0Var2) {
        i0 i0Var3 = i0Var;
        i0 i0Var4 = i0Var2;
        Intrinsics.checkNotNullParameter(i0Var3, "");
        Intrinsics.checkNotNullParameter(i0Var4, "");
        com.appsamurai.storyly.verticalfeed.a aVar = this.a.reelsDialog;
        if (aVar != null) {
            Intrinsics.checkNotNullParameter(i0Var3, "");
            Intrinsics.checkNotNullParameter(i0Var4, "");
            aVar.e().a(i0Var3, i0Var4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(STRVerticalFeedView sTRVerticalFeedView) {
        super(2);
        this.a = sTRVerticalFeedView;
    }
}
