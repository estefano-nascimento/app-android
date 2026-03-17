package com.appsamurai.storyly.storylypresenter.product.variant;

import android.content.Context;
import android.widget.LinearLayout;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductVariant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends LinearLayout {
    public final STRConfig a;
    public final Function1<STRProductVariant, Unit> b;
    public List<d> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e(Context context, STRConfig sTRConfig, Function1<? super STRProductVariant, Unit> function1) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.a = sTRConfig;
        this.b = function1;
        this.c = new ArrayList();
        setOrientation(1);
    }

    public final void setSelectionState(boolean z) {
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((d) it.next()).setClickEnabled$storyly_release(z);
        }
    }

    public final Function1<STRProductVariant, Unit> getOnVariantSelection() {
        return this.b;
    }

    public final STRConfig getConfig() {
        return this.a;
    }
}
