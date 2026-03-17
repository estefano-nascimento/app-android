package com.appsamurai.storyly.storylypresenter.product.imagelist;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends RecyclerView.Adapter<a> implements e {
    public static final /* synthetic */ KProperty<Object>[] b = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    public final ReadWriteProperty a;

    public final class a extends RecyclerView.ViewHolder {
        public final f a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, f fVar) {
            super(fVar);
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(fVar, "");
            this.a = fVar;
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.product.imagelist.b$b, reason: collision with other inner class name */
    public static final class C0181b extends ObservableProperty<List<? extends String>> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0181b(Object obj, b bVar) {
            super(obj);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<? extends String> list, List<? extends String> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            List<? extends String> list3 = list2;
            List<? extends String> list4 = list;
            b bVar = this.a;
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(list4, "");
            Intrinsics.checkNotNullParameter(list3, "");
            DiffUtil.DiffResult diffResultColorUtilsCompanion = DiffUtil.ColorUtilsCompanion(new d(list4, list3, bVar));
            Intrinsics.checkNotNullExpressionValue(diffResultColorUtilsCompanion, "");
            diffResultColorUtilsCompanion.IsEnabledMessage(new AdapterListUpdateCallback(bVar));
        }
    }

    public b() {
        Delegates delegates = Delegates.INSTANCE;
        this.a = new C0181b(CollectionsKt.emptyList(), this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((List) this.a.getValue(this, b[0])).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "");
        String str = (String) ((List) this.a.getValue(this, b[0])).get(i);
        Intrinsics.checkNotNullParameter(str, "");
        aVar.a.a();
        aVar.a.setupView(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        return new a(this, new f(context));
    }
}
