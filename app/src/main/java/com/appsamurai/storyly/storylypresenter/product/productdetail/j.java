package com.appsamurai.storyly.storylypresenter.product.productdetail;

import com.appsamurai.storyly.data.managers.product.STRProductVariant;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends Lambda implements Function1<STRProductVariant, Boolean> {
    public final /* synthetic */ STRProductVariant a;

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(STRProductVariant sTRProductVariant) {
        STRProductVariant sTRProductVariant2 = sTRProductVariant;
        Intrinsics.checkNotNullParameter(sTRProductVariant2, "");
        return Boolean.valueOf(Intrinsics.areEqual(sTRProductVariant2.getName(), this.a.getName()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(STRProductVariant sTRProductVariant) {
        super(1);
        this.a = sTRProductVariant;
    }
}
