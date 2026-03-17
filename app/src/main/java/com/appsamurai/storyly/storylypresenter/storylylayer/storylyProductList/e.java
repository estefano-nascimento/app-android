package com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.e;
import com.appsamurai.storyly.util.o;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends RecyclerView.Adapter<a> implements com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.c {
    public static final /* synthetic */ KProperty<Object>[] h = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(e.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    public final STRConfig a;
    public Function1<? super List<STRProductItem>, Unit> b;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> c;
    public Function2<? super String, ? super Integer, Unit> d;
    public final ReadWriteProperty e;
    public com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a f;
    public int g;

    public static final class c extends ObservableProperty<List<? extends List<? extends STRProductItem>>> {
        public final /* synthetic */ e a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, e eVar) {
            super(obj);
            this.a = eVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<? extends List<? extends STRProductItem>> list, List<? extends List<? extends STRProductItem>> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            List<? extends List<? extends STRProductItem>> list3 = list2;
            List<? extends List<? extends STRProductItem>> list4 = list;
            e eVar = this.a;
            Intrinsics.checkNotNullParameter(eVar, "");
            Intrinsics.checkNotNullParameter(eVar, "");
            Intrinsics.checkNotNullParameter(list4, "");
            Intrinsics.checkNotNullParameter(list3, "");
            DiffUtil.DiffResult diffResultColorUtilsCompanion = DiffUtil.ColorUtilsCompanion(new com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.b(list4, list3, eVar));
            Intrinsics.checkNotNullExpressionValue(diffResultColorUtilsCompanion, "");
            diffResultColorUtilsCompanion.IsEnabledMessage(new AdapterListUpdateCallback(eVar));
        }
    }

    public e(STRConfig sTRConfig) {
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.a = sTRConfig;
        this.b = b.a;
        Delegates delegates = Delegates.INSTANCE;
        this.e = new c(CollectionsKt.emptyList(), this);
        this.f = new com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a(0, 0, 0, 0, 0, 0, null, false, false, false, null, null, null, null, 16383);
    }

    public final boolean a(List<STRProductItem> list, List<STRProductItem> list2) {
        Intrinsics.checkNotNullParameter(this, "");
        STRProductItem sTRProductItem = list == null ? null : (STRProductItem) CollectionsKt.firstOrNull((List) list);
        STRProductItem sTRProductItem2 = list2 == null ? null : (STRProductItem) CollectionsKt.firstOrNull((List) list2);
        if (Intrinsics.areEqual(sTRProductItem == null ? null : sTRProductItem.getTitle(), sTRProductItem2 == null ? null : sTRProductItem2.getTitle())) {
            if (Intrinsics.areEqual(sTRProductItem == null ? null : sTRProductItem.getImageUrls(), sTRProductItem2 == null ? null : sTRProductItem2.getImageUrls())) {
                if (Intrinsics.areEqual(sTRProductItem == null ? null : Float.valueOf(sTRProductItem.getPrice()), sTRProductItem2 == null ? null : Float.valueOf(sTRProductItem2.getPrice()))) {
                    if (Intrinsics.areEqual(sTRProductItem == null ? null : sTRProductItem.getSalesPrice(), sTRProductItem2 != null ? sTRProductItem2.getSalesPrice() : null)) {
                        return true;
                    }
                }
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
        int iMin;
        STRProductItem sTRProductItem;
        String title;
        STRProductItem sTRProductItem2;
        List<String> imageUrls;
        Resources resources;
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "");
        List<STRProductItem> list = a().get(i);
        Intrinsics.checkNotNullParameter(list, "");
        View view = aVar.a;
        f fVar = view instanceof f ? (f) view : null;
        if (fVar != null) {
            fVar.a();
        }
        if (fVar != null) {
            e eVar = aVar.b;
            Context context = fVar.getContext();
            Integer numValueOf = (context == null || (resources = context.getResources()) == null) ? null : Integer.valueOf(resources.getDimensionPixelSize(R.dimen.reels_sidebar_view_width));
            STRConfig sTRConfig = eVar.a;
            StorylyVerticalFeedConfig storylyVerticalFeedConfig = sTRConfig instanceof StorylyVerticalFeedConfig ? (StorylyVerticalFeedConfig) sTRConfig : null;
            if (eVar.a().size() == 1) {
                iMin = (int) (((double) o.b().width()) * 0.9d);
                if (storylyVerticalFeedConfig != null && storylyVerticalFeedConfig.hasSidebar$storyly_release() && numValueOf != null) {
                    iMin -= numValueOf.intValue();
                }
            } else {
                float f = eVar.g;
                float f2 = 0.09f * f * 2.0f;
                int iWidth = (int) (((double) o.b().width()) * 0.2d);
                int iWidth2 = (int) (((double) o.b().width()) * 0.4d);
                List list2 = (List) CollectionsKt.firstOrNull((List) eVar.a());
                int i2 = (list2 == null || (sTRProductItem2 = (STRProductItem) CollectionsKt.firstOrNull(list2)) == null || (imageUrls = sTRProductItem2.getImageUrls()) == null || imageUrls.isEmpty()) ? 0 : (int) ((0.82f * f) + f2);
                List list3 = (List) CollectionsKt.firstOrNull((List) eVar.a());
                if ((list3 == null || (sTRProductItem = (STRProductItem) CollectionsKt.firstOrNull(list3)) == null || (title = sTRProductItem.getTitle()) == null || title.length() != 0) && eVar.f.j) {
                    i2 += (int) ((f * 2.05f) + f2);
                } else {
                    if (eVar.f.g.length() > 0) {
                        i2 += iWidth2;
                    }
                    if (eVar.f.h) {
                        i2 += iWidth;
                    }
                }
                iMin = i2;
                if (storylyVerticalFeedConfig != null && storylyVerticalFeedConfig.hasSidebar$storyly_release()) {
                    iMin = Math.min((int) (o.b().width() * 0.7f), iMin);
                }
            }
            int i3 = aVar.b.g;
            Class cls = Integer.TYPE;
            ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(iMin), Integer.valueOf(i3));
            Intrinsics.checkNotNullExpressionValue(layoutParams, "");
            Unit unit = Unit.INSTANCE;
            fVar.setLayoutParams(layoutParams);
        }
        if (fVar != null) {
            fVar.a(aVar.b.g, (STRProductItem) CollectionsKt.firstOrNull((List) list), aVar.b.f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        return new a(this, new f(context, null, 0, this.a));
    }

    public final List<List<STRProductItem>> a() {
        return (List) this.e.getValue(this, h[0]);
    }

    public final class a extends RecyclerView.ViewHolder {
        public final View a;
        public final /* synthetic */ e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(final e eVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(eVar, "");
            Intrinsics.checkNotNullParameter(view, "");
            this.b = eVar;
            this.a = view;
            f fVar = (f) view;
            fVar.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.e$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    e.a.m693xe1199cd4(eVar, this, view2);
                }
            });
            fVar.setOnWishlistUpdate$storyly_release(new C0202a(eVar));
            fVar.setOnShowToast$storyly_release(new b(eVar));
        }

        public static final void a(e eVar, a aVar, View view) {
            Intrinsics.checkNotNullParameter(eVar, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            eVar.b.invoke(eVar.a().get(aVar.getBindingAdapterPosition()));
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.e$a$a, reason: collision with other inner class name */
        public static final class C0202a extends Lambda implements Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, ? extends Unit>, Function1<? super STRWishlistEventResult, ? extends Unit>, Unit> {
            public final /* synthetic */ e a;

            @Override // kotlin.jvm.functions.Function4
            public final Unit invoke(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, ? extends Unit> function1, Function1<? super STRWishlistEventResult, ? extends Unit> function12) {
                StorylyEvent storylyEvent2 = storylyEvent;
                STRProductItem sTRProductItem2 = sTRProductItem;
                Function1<? super STRProductItem, ? extends Unit> function13 = function1;
                Function1<? super STRWishlistEventResult, ? extends Unit> function14 = function12;
                Intrinsics.checkNotNullParameter(storylyEvent2, "");
                Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4 = this.a.c;
                if (function4 != null) {
                    function4.invoke(storylyEvent2, sTRProductItem2, function13, function14);
                }
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0202a(e eVar) {
                super(4);
                this.a = eVar;
            }
        }

        public static final class b extends Lambda implements Function2<String, Integer, Unit> {
            public final /* synthetic */ e a;

            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(String str, Integer num) {
                String str2 = str;
                Integer num2 = num;
                Function2<? super String, ? super Integer, Unit> function2 = this.a.d;
                if (function2 != null) {
                    function2.invoke(str2, num2);
                }
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(e eVar) {
                super(2);
                this.a = eVar;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$new$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-storylyProductList-e-Landroid-view-View--V, reason: not valid java name */
        public static /* synthetic */ void m693xe1199cd4(e eVar, a aVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(eVar, aVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public static final class b extends Lambda implements Function1<List<? extends STRProductItem>, Unit> {
        public static final b a = new b();

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(List<? extends STRProductItem> list) {
            return Unit.INSTANCE;
        }

        public b() {
            super(1);
        }
    }

    public final void a(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.c = function4;
    }

    public final void a(Function2<? super String, ? super Integer, Unit> function2) {
        this.d = function2;
    }
}
