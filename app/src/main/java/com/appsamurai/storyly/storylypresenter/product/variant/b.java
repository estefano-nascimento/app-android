package com.appsamurai.storyly.storylypresenter.product.variant;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductVariant;
import com.appsamurai.storyly.storylypresenter.product.variant.b;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends RecyclerView.Adapter<a> implements g {
    public static final /* synthetic */ KProperty<Object>[] g = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, "selectedIndex", "getSelectedIndex()I", 0))};
    public final STRConfig a;
    public final ReadWriteProperty b;
    public int c;
    public boolean d;
    public Function1<? super STRProductVariant, Unit> e;
    public final ReadWriteProperty f;

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.product.variant.b$b, reason: collision with other inner class name */
    public static final class C0184b extends ObservableProperty<List<? extends STRProductVariant>> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0184b(Object obj, b bVar) {
            super(obj);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<? extends STRProductVariant> list, List<? extends STRProductVariant> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            List<? extends STRProductVariant> list3 = list2;
            List<? extends STRProductVariant> list4 = list;
            b bVar = this.a;
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(list4, "");
            Intrinsics.checkNotNullParameter(list3, "");
            DiffUtil.DiffResult diffResultColorUtilsCompanion = DiffUtil.ColorUtilsCompanion(new f(list4, list3, bVar));
            Intrinsics.checkNotNullExpressionValue(diffResultColorUtilsCompanion, "");
            diffResultColorUtilsCompanion.IsEnabledMessage(new AdapterListUpdateCallback(bVar));
        }
    }

    public static final class c extends ObservableProperty<Integer> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, b bVar) {
            super(obj);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            int iIntValue = num2.intValue();
            this.a.notifyItemChanged(num.intValue());
            this.a.notifyItemChanged(iIntValue);
        }
    }

    public b(STRConfig sTRConfig) {
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.a = sTRConfig;
        Delegates delegates = Delegates.INSTANCE;
        this.b = new C0184b(new ArrayList(), this);
        this.d = true;
        Delegates delegates2 = Delegates.INSTANCE;
        this.f = new c(0, this);
    }

    public final boolean a(STRProductVariant sTRProductVariant, STRProductVariant sTRProductVariant2) {
        Intrinsics.checkNotNullParameter(this, "");
        if (Intrinsics.areEqual(sTRProductVariant == null ? null : sTRProductVariant.getValue(), sTRProductVariant2 == null ? null : sTRProductVariant2.getValue())) {
            if (Intrinsics.areEqual(sTRProductVariant == null ? null : Boolean.valueOf(sTRProductVariant.getIsEnabled()), sTRProductVariant2 != null ? Boolean.valueOf(sTRProductVariant2.getIsEnabled()) : null)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return a().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "");
        aVar.a(a().get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        h hVar = new h(context, this.a);
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        hVar.setLayoutParams(layoutParams);
        return new a(this, hVar);
    }

    public final class a extends RecyclerView.ViewHolder {
        public final h a;
        public final /* synthetic */ b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, h hVar) {
            super(hVar);
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(hVar, "");
            this.b = bVar;
            this.a = hVar;
        }

        public static final void a(b bVar, a aVar, View view) {
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            if (bVar.d) {
                bVar.f.setValue(bVar, b.g[1], Integer.valueOf(aVar.getBindingAdapterPosition()));
                Function1<? super STRProductVariant, Unit> function1 = bVar.e;
                if (function1 != null) {
                    function1.invoke(aVar.a.getVariantItem());
                }
            }
        }

        public final void a(STRProductVariant sTRProductVariant) {
            Intrinsics.checkNotNullParameter(sTRProductVariant, "");
            int bindingAdapterPosition = getBindingAdapterPosition();
            b bVar = this.b;
            boolean z = bindingAdapterPosition == ((Number) bVar.f.getValue(bVar, b.g[1])).intValue();
            h hVar = this.a;
            final b bVar2 = this.b;
            hVar.a();
            if (sTRProductVariant.getSourceType() == com.appsamurai.storyly.data.managers.product.d.Raw) {
                hVar.b(sTRProductVariant, bVar2.c, z);
            } else {
                hVar.a(sTRProductVariant, bVar2.c, z);
            }
            hVar.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.product.variant.b$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.a.m648xca96b026(bVar2, this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$-Lcom-appsamurai-storyly-data-managers-product-STRProductVariant--V, reason: not valid java name */
        public static /* synthetic */ void m648xca96b026(b bVar, a aVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(bVar, aVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public final List<STRProductVariant> a() {
        return (List) this.b.getValue(this, g[0]);
    }

    public final void a(int i) {
        this.f.setValue(this, g[1], Integer.valueOf(i));
    }
}
