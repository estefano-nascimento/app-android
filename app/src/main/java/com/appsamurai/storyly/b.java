package com.appsamurai.storyly;

import com.appsamurai.storyly.data.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends Lambda implements Function2<i0, i0, Unit> {
    public final /* synthetic */ StorylyView a;

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(i0 i0Var, i0 i0Var2) {
        i0 i0Var3 = i0Var;
        i0 i0Var4 = i0Var2;
        Intrinsics.checkNotNullParameter(i0Var3, "");
        Intrinsics.checkNotNullParameter(i0Var4, "");
        com.appsamurai.storyly.storylypresenter.b bVar = this.a.s;
        if (bVar != null) {
            Intrinsics.checkNotNullParameter(i0Var3, "");
            Intrinsics.checkNotNullParameter(i0Var4, "");
            bVar.d().a(i0Var3, i0Var4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(StorylyView storylyView) {
        super(2);
        this.a = storylyView;
    }
}
