package com.appsamurai.storyly.storylypresenter.storylylayer;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class z1 extends Lambda implements Function3<com.appsamurai.storyly.data.q0, String, List<? extends STRProductItem>, Unit> {
    public final /* synthetic */ d0 a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(com.appsamurai.storyly.data.q0 q0Var, String str, List<? extends STRProductItem> list) {
        com.appsamurai.storyly.data.q0 q0Var2 = q0Var;
        String str2 = str;
        List<? extends STRProductItem> list2 = list;
        Intrinsics.checkNotNullParameter(q0Var2, "");
        Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> onUserActionClicked$storyly_release = this.a.getOnUserActionClicked$storyly_release();
        if (onUserActionClicked$storyly_release != 0) {
            onUserActionClicked$storyly_release.invoke(q0Var2, str2, list2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(d0 d0Var) {
        super(3);
        this.a = d0Var;
    }
}
