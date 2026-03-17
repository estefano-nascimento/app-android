package com.appsamurai.storyly.storylypresenter.product.variant;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductVariant;
import com.appsamurai.storyly.util.o;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends RecyclerView {
    public final b a;
    public final c b;
    public boolean c;
    public Function1<? super STRProductVariant, Unit> d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet, int i, STRConfig sTRConfig) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        b bVar = new b(sTRConfig);
        this.a = bVar;
        c cVar = new c(sTRConfig);
        this.b = cVar;
        this.c = true;
        setLayoutManager(new LinearLayoutManager(context, 0, false));
        setAdapter(new ConcatAdapter(cVar, bVar));
        setNestedScrollingEnabled(false);
        a();
    }

    public final void a() {
        addItemDecoration(new com.appsamurai.storyly.storylypresenter.product.variant.a((int) (((double) o.b().width()) * 0.0335d)));
    }

    public final void setup(List<STRProductVariant> list) {
        String name;
        Intrinsics.checkNotNullParameter(list, "");
        List listSortedWith = CollectionsKt.sortedWith(list, new a(ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder())));
        b bVar = this.a;
        List mutableList = CollectionsKt.toMutableList((Collection) listSortedWith);
        Intrinsics.checkNotNullParameter(mutableList, "");
        bVar.b.setValue(bVar, b.g[0], mutableList);
        c cVar = this.b;
        STRProductVariant sTRProductVariant = (STRProductVariant) CollectionsKt.firstOrNull(listSortedWith);
        if (sTRProductVariant == null || (name = sTRProductVariant.getName()) == null) {
            name = "";
        }
        Intrinsics.checkNotNullParameter(name, "");
        cVar.b = name;
        cVar.notifyDataSetChanged();
    }

    public final void setComponentHeight$storyly_release(int i) {
        this.a.c = i;
        this.b.c = i;
        this.e = i;
    }

    public final void setSelectedItem(STRProductVariant sTRProductVariant) {
        b bVar = this.a;
        if (sTRProductVariant == null) {
            bVar.a(-1);
        }
        int iIndexOf = CollectionsKt.indexOf((List<? extends STRProductVariant>) bVar.a(), sTRProductVariant);
        if (iIndexOf != -1) {
            bVar.a(iIndexOf);
        }
    }

    public final void setClickEnabled$storyly_release(boolean z) {
        this.c = z;
        this.a.d = z;
    }

    public final void setOnVariantSelection$storyly_release(Function1<? super STRProductVariant, Unit> function1) {
        this.d = function1;
        this.a.e = function1;
    }

    public final Function1<STRProductVariant, Unit> getOnVariantSelection$storyly_release() {
        return this.d;
    }

    public final c getHeaderAdapter$storyly_release() {
        return this.b;
    }

    public static final class a<T> implements Comparator {
        public final /* synthetic */ Comparator a;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return this.a.compare(((STRProductVariant) t).getOrder(), ((STRProductVariant) t2).getOrder());
        }

        public a(Comparator comparator) {
            this.a = comparator;
        }
    }

    public final int getComponentHeight$storyly_release() {
        return this.e;
    }

    public final boolean getClickEnabled$storyly_release() {
        return this.c;
    }
}
