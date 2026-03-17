package com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.util.o;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends RecyclerView {
    public final e a;
    public Function0<Unit> b;
    public Function0<Unit> c;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> d;
    public Function2<? super String, ? super Integer, Unit> e;
    public Function1<? super List<STRProductItem>, Unit> f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, AttributeSet attributeSet, int i, STRConfig sTRConfig) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        e eVar = new e(sTRConfig);
        this.a = eVar;
        this.f = c.a;
        setLayoutManager(new LinearLayoutManager(context, 0, false));
        eVar.a(new a());
        eVar.a(new b());
        setAdapter(eVar);
        a();
    }

    public final void a() {
        addItemDecoration(new d((int) (((double) o.b().width()) * 0.044d)));
    }

    public final Function0<Unit> getOnUserInteractionEnded$storyly_release() {
        Function0<Unit> function0 = this.c;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionStarted$storyly_release() {
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i) {
        if (i == 0) {
            getOnUserInteractionEnded$storyly_release().invoke();
        } else if (i == 1) {
            getOnUserInteractionStarted$storyly_release().invoke();
        } else if (i == 2) {
            getOnUserInteractionEnded$storyly_release().invoke();
        }
        super.onScrollStateChanged(i);
    }

    public final void setup(List<? extends List<STRProductItem>> list) {
        Intrinsics.checkNotNullParameter(list, "");
        e eVar = this.a;
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        Intrinsics.checkNotNullParameter(mutableList, "");
        eVar.e.setValue(eVar, e.h[0], mutableList);
    }

    public final void setComponentHeight$storyly_release(int i) {
        this.a.g = i;
        this.g = i;
    }

    public final void setupEntity(com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        e eVar = this.a;
        Intrinsics.checkNotNullParameter(aVar, "");
        eVar.f = aVar;
    }

    public final void setOnProductClick$storyly_release(Function1<? super List<STRProductItem>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.f = function1;
        e eVar = this.a;
        Intrinsics.checkNotNullParameter(function1, "");
        eVar.b = function1;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.d = function4;
    }

    public final void setOnUserInteractionStarted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.b = function0;
    }

    public final void setOnUserInteractionEnded$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.c = function0;
    }

    public final void setOnShowToast$storyly_release(Function2<? super String, ? super Integer, Unit> function2) {
        this.e = function2;
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.d;
    }

    public static final class c extends Lambda implements Function1<List<? extends STRProductItem>, Unit> {
        public static final c a = new c();

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(List<? extends STRProductItem> list) {
            return Unit.INSTANCE;
        }

        public c() {
            super(1);
        }
    }

    public final Function2<String, Integer, Unit> getOnShowToast$storyly_release() {
        return this.e;
    }

    public static final class a extends Lambda implements Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, ? extends Unit>, Function1<? super STRWishlistEventResult, ? extends Unit>, Unit> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, ? extends Unit> function1, Function1<? super STRWishlistEventResult, ? extends Unit> function12) {
            StorylyEvent storylyEvent2 = storylyEvent;
            STRProductItem sTRProductItem2 = sTRProductItem;
            Function1<? super STRProductItem, ? extends Unit> function13 = function1;
            Function1<? super STRWishlistEventResult, ? extends Unit> function14 = function12;
            Intrinsics.checkNotNullParameter(storylyEvent2, "");
            Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> onWishlistUpdate$storyly_release = g.this.getOnWishlistUpdate$storyly_release();
            if (onWishlistUpdate$storyly_release != 0) {
                onWishlistUpdate$storyly_release.invoke(storylyEvent2, sTRProductItem2, function13, function14);
            }
            return Unit.INSTANCE;
        }

        public a() {
            super(4);
        }
    }

    public static final class b extends Lambda implements Function2<String, Integer, Unit> {
        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(String str, Integer num) {
            String str2 = str;
            Integer num2 = num;
            Function2<String, Integer, Unit> onShowToast$storyly_release = g.this.getOnShowToast$storyly_release();
            if (onShowToast$storyly_release != null) {
                onShowToast$storyly_release.invoke(str2, num2);
            }
            return Unit.INSTANCE;
        }

        public b() {
            super(2);
        }
    }

    public final Function1<List<STRProductItem>, Unit> getOnProductClick$storyly_release() {
        return this.f;
    }

    public final int getComponentHeight$storyly_release() {
        return this.g;
    }
}
