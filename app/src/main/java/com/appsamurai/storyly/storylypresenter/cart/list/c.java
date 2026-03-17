package com.appsamurai.storyly.storylypresenter.cart.list;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.util.o;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends RecyclerView.Adapter<a> implements h {
    public static final /* synthetic */ KProperty<Object>[] d = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(c.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    public final STRConfig a;
    public final ReadWriteProperty b;
    public Function3<? super STRCartItem, ? super Integer, ? super Function0<Unit>, Unit> c;

    public final class a extends RecyclerView.ViewHolder {
        public final d a;
        public final /* synthetic */ c b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, d dVar) {
            super(dVar);
            Intrinsics.checkNotNullParameter(cVar, "");
            Intrinsics.checkNotNullParameter(dVar, "");
            this.b = cVar;
            this.a = dVar;
        }
    }

    public static final class b extends ObservableProperty<List<? extends STRCartItem>> {
        public final /* synthetic */ c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, c cVar) {
            super(obj);
            this.a = cVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<? extends STRCartItem> list, List<? extends STRCartItem> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            List<? extends STRCartItem> list3 = list2;
            List<? extends STRCartItem> list4 = list;
            c cVar = this.a;
            Intrinsics.checkNotNullParameter(cVar, "");
            Intrinsics.checkNotNullParameter(cVar, "");
            Intrinsics.checkNotNullParameter(list4, "");
            Intrinsics.checkNotNullParameter(list3, "");
            DiffUtil.DiffResult diffResultColorUtilsCompanion = DiffUtil.ColorUtilsCompanion(new g(list4, list3, cVar));
            Intrinsics.checkNotNullExpressionValue(diffResultColorUtilsCompanion, "");
            diffResultColorUtilsCompanion.IsEnabledMessage(new AdapterListUpdateCallback(cVar));
        }
    }

    public c(STRConfig sTRConfig) {
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.a = sTRConfig;
        Delegates delegates = Delegates.INSTANCE;
        this.b = new b(CollectionsKt.emptyList(), this);
    }

    public final boolean a(STRCartItem sTRCartItem, STRCartItem sTRCartItem2) {
        STRProductItem item;
        Intrinsics.checkNotNullParameter(this, "");
        if (sTRCartItem != null && (item = sTRCartItem.getItem()) != null) {
            if (item.isContentSame$storyly_release(sTRCartItem2 == null ? null : sTRCartItem2.getItem())) {
                int quantity = sTRCartItem.getQuantity();
                if (sTRCartItem2 != null && quantity == sTRCartItem2.getQuantity() && Intrinsics.areEqual(sTRCartItem.getTotalPrice(), sTRCartItem2.getTotalPrice()) && Intrinsics.areEqual(sTRCartItem.getOldTotalPrice(), sTRCartItem2.getOldTotalPrice())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((List) this.b.getValue(this, d[0])).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "");
        STRCartItem sTRCartItem = (STRCartItem) ((List) this.b.getValue(this, d[0])).get(i);
        Intrinsics.checkNotNullParameter(sTRCartItem, "");
        d dVar = aVar.a;
        c cVar = aVar.b;
        dVar.a();
        dVar.setupView$storyly_release(sTRCartItem);
        dVar.setOnUpdateCart$storyly_release(cVar.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        d dVar = new d(context, this.a);
        int iHeight = (int) (((double) o.b().height()) * 0.025d);
        int iHeight2 = (int) (((double) o.b().height()) * 0.189d);
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, Integer.valueOf(iHeight2));
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = iHeight;
        layoutParams2.rightMargin = iHeight;
        Unit unit = Unit.INSTANCE;
        dVar.setLayoutParams(layoutParams);
        return new a(this, dVar);
    }
}
