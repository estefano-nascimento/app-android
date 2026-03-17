package com.appsamurai.storyly.storylypresenter.cart.list;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.util.o;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends RecyclerView {
    public final c a;
    public Function3<? super STRCartItem, ? super Integer, ? super Function0<Unit>, Unit> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet, int i, STRConfig sTRConfig) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        c cVar = new c(sTRConfig);
        this.a = cVar;
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        setAdapter(cVar);
        setNestedScrollingEnabled(false);
        a();
    }

    public final void a() {
        addItemDecoration(new b((int) (((double) o.b().height()) * 0.01875d)));
    }

    public final void setup(List<STRCartItem> list) {
        Intrinsics.checkNotNullParameter(list, "");
        c cVar = this.a;
        List list2 = CollectionsKt.toList(list);
        Intrinsics.checkNotNullParameter(list2, "");
        cVar.b.setValue(cVar, c.d[0], list2);
    }

    public final void setOnUpdateCart$storyly_release(Function3<? super STRCartItem, ? super Integer, ? super Function0<Unit>, Unit> function3) {
        this.b = function3;
        this.a.c = function3;
    }

    public final Function3<STRCartItem, Integer, Function0<Unit>, Unit> getOnUpdateCart$storyly_release() {
        return this.b;
    }
}
