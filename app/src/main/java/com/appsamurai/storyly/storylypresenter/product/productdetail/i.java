package com.appsamurai.storyly.storylypresenter.product.productdetail;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.NestedScrollView;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRProductVariant;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.data.v0;
import com.appsamurai.storyly.storylypresenter.product.productdetail.i;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends FrameLayout {
    public static final /* synthetic */ int E = 0;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final List<STRProductItem> a;
    public final STRConfig b;
    public final Function0<Unit> c;
    public final v0 d;
    public final com.appsamurai.storyly.localization.a e;
    public BottomSheetBehavior<FrameLayout> f;
    public com.appsamurai.storyly.databinding.k g;
    public Function4<? super STRProductItem, ? super Integer, ? super Function1<? super STRCart, Unit>, ? super Function1<? super STRCartEventResult, Unit>, Unit> h;
    public Function1<? super STRProductItem, Unit> i;
    public Function0<Unit> j;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> k;
    public STRProductItem l;
    public List<? extends List<STRProductVariant>> m;
    public ObjectAnimator n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f75o;
    public com.appsamurai.storyly.storylypresenter.product.productdetail.a p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Lazy f76x;
    public final Lazy y;
    public final Lazy z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, List<STRProductItem> list, STRConfig sTRConfig, Function0<Unit> function0, v0 v0Var, com.appsamurai.storyly.localization.a aVar) throws NoSuchMethodException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(v0Var, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = list;
        this.b = sTRConfig;
        this.c = function0;
        this.d = v0Var;
        this.e = aVar;
        com.appsamurai.storyly.databinding.k kVarA = com.appsamurai.storyly.databinding.k.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(kVarA, "");
        this.g = kVarA;
        this.h = k.a;
        this.i = m.a;
        this.j = l.a;
        this.m = CollectionsKt.listOf(CollectionsKt.emptyList());
        this.p = com.appsamurai.storyly.storylypresenter.product.productdetail.a.Default;
        this.q = LazyKt.lazy(new o(context));
        this.r = LazyKt.lazy(new c(context));
        this.s = LazyKt.lazy(new g(context));
        this.t = LazyKt.lazy(new n(context));
        this.u = LazyKt.lazy(new r(context, this));
        this.v = LazyKt.lazy(new f(context));
        this.w = LazyKt.lazy(new b(context, this));
        this.f76x = LazyKt.lazy(new p(context));
        this.y = LazyKt.lazy(new e(context, this));
        this.z = LazyKt.lazy(new d(context));
        this.A = LazyKt.lazy(new a(context, this));
        this.B = LazyKt.lazy(new h(context));
        this.C = LazyKt.lazy(new C0183i(context));
        this.D = LazyKt.lazy(new j(context));
        b();
        c();
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.storylypresenter.product.productdetail.b getBottomIndicator() {
        return (com.appsamurai.storyly.storylypresenter.product.productdetail.b) this.A.getValue();
    }

    private final AppCompatImageView getCloseIcon() {
        return (AppCompatImageView) this.w.getValue();
    }

    private final LinearLayout getContentView() {
        return (LinearLayout) this.r.getValue();
    }

    private final AppCompatTextView getDescLabel() {
        return (AppCompatTextView) this.z.getValue();
    }

    private final AppCompatTextView getDescTitle() {
        return (AppCompatTextView) this.y.getValue();
    }

    private final LinearLayout getHeaderContainer() {
        return (LinearLayout) this.v.getValue();
    }

    private final LinearLayout getLinearLayout() {
        return (LinearLayout) this.s.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getMessageContainer() {
        return (LinearLayout) this.B.getValue();
    }

    private final AppCompatImageView getMessageIcon() {
        return (AppCompatImageView) this.C.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppCompatTextView getMessageText() {
        return (AppCompatTextView) this.D.getValue();
    }

    private final com.appsamurai.storyly.storylypresenter.product.imagelist.c getProductImageRecyclerView() {
        return (com.appsamurai.storyly.storylypresenter.product.imagelist.c) this.t.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NestedScrollView getScrollView() {
        return (NestedScrollView) this.q.getValue();
    }

    private final FrameLayout getSeperator() {
        return (FrameLayout) this.f76x.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.storylypresenter.product.variant.e getVariantStackView() {
        return (com.appsamurai.storyly.storylypresenter.product.variant.e) this.u.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.n;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.n;
        if (objectAnimator2 != null) {
            objectAnimator2.end();
        }
        ObjectAnimator objectAnimator3 = this.n;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        this.g.d.clearAnimation();
    }

    public static final void a(i iVar, Function0 function0) {
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.addTarget(iVar.g.b);
        autoTransition.setInterpolator(new FastOutSlowInInterpolator());
        autoTransition.setDuration(600L);
        TransitionManager.ColorUtils(iVar.g.c, autoTransition);
        function0.invoke();
        TransitionManager.IsEnabledMessage(iVar.g.b);
    }

    public static final class b extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ i b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            final i iVar = this.b;
            appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            appCompatImageView.setImageResource(R.drawable.st_dismiss);
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.product.productdetail.i$b$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i.b.m647x3cefcf1e(iVar, view);
                }
            });
            return appCompatImageView;
        }

        public static final void a(i iVar, View view) {
            Intrinsics.checkNotNullParameter(iVar, "");
            int i = i.E;
            iVar.a(com.appsamurai.storyly.storylypresenter.product.productdetail.a.Default);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroidx-appcompat-widget-AppCompatImageView-, reason: not valid java name */
        public static /* synthetic */ void m647x3cefcf1e(i iVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(iVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, i iVar) {
            super(0);
            this.a = context;
            this.b = iVar;
        }
    }

    public static final void a(i iVar, STRProductVariant sTRProductVariant) {
        List<STRProductVariant> mutableList;
        Object next;
        Object next2;
        com.appsamurai.storyly.storylypresenter.product.variant.c headerAdapter$storyly_release;
        List<STRProductVariant> variants;
        if (sTRProductVariant != null) {
            STRProductItem sTRProductItem = iVar.l;
            if (sTRProductItem == null || (variants = sTRProductItem.getVariants()) == null) {
                mutableList = null;
            } else {
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(variants, 10));
                Iterator<T> it = variants.iterator();
                while (it.hasNext()) {
                    arrayList.add(((STRProductVariant) it.next()).copy$storyly_release());
                }
                mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            }
            if (mutableList != null) {
                CollectionsKt.removeAll(mutableList, (Function1) new com.appsamurai.storyly.storylypresenter.product.productdetail.j(sTRProductVariant));
            }
            List<STRProductItem> list = iVar.a;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                STRProductItem sTRProductItem2 = (STRProductItem) obj;
                if (sTRProductItem2.getVariants().contains(sTRProductVariant) && sTRProductItem2.isAvailable$storyly_release()) {
                    arrayList2.add(obj);
                }
            }
            if (mutableList != null) {
                for (STRProductVariant sTRProductVariant2 : mutableList) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (((STRProductItem) obj2).getVariants().contains(sTRProductVariant2)) {
                            arrayList3.add(obj2);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        arrayList2 = arrayList3;
                    }
                }
            }
            STRProductItem sTRProductItem3 = (STRProductItem) CollectionsKt.firstOrNull((List) arrayList2);
            iVar.l = sTRProductItem3;
            List<STRProductVariant> variants2 = sTRProductItem3 == null ? null : sTRProductItem3.getVariants();
            if (variants2 == null) {
                variants2 = CollectionsKt.emptyList();
            }
            iVar.a(variants2);
            com.appsamurai.storyly.storylypresenter.product.imagelist.c productImageRecyclerView = iVar.getProductImageRecyclerView();
            STRProductItem sTRProductItem4 = iVar.l;
            List<String> imageUrls = sTRProductItem4 == null ? null : sTRProductItem4.getImageUrls();
            if (imageUrls == null) {
                imageUrls = CollectionsKt.emptyList();
            }
            productImageRecyclerView.setup(imageUrls);
            com.appsamurai.storyly.storylypresenter.product.variant.e variantStackView = iVar.getVariantStackView();
            List<? extends List<STRProductVariant>> list2 = iVar.m;
            STRProductItem sTRProductItem5 = iVar.l;
            List<STRProductVariant> variants3 = sTRProductItem5 == null ? null : sTRProductItem5.getVariants();
            if (variants3 == null) {
                variants3 = CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(variants3, "");
            if (list2 != null) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    List list3 = (List) it2.next();
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(((STRProductVariant) it3.next()).copy$storyly_release());
                    }
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add((STRProductVariant) it4.next());
                    }
                    Iterator<T> it5 = variantStackView.c.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it5.next();
                        String str = ((com.appsamurai.storyly.storylypresenter.product.variant.d) next).getHeaderAdapter$storyly_release().b;
                        STRProductVariant sTRProductVariant3 = (STRProductVariant) CollectionsKt.firstOrNull((List) arrayList4);
                        if (Intrinsics.areEqual(str, sTRProductVariant3 == null ? null : sTRProductVariant3.getName())) {
                            break;
                        }
                    }
                    com.appsamurai.storyly.storylypresenter.product.variant.d dVar = (com.appsamurai.storyly.storylypresenter.product.variant.d) next;
                    Iterator<T> it6 = variants3.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            next2 = it6.next();
                            if (Intrinsics.areEqual(((STRProductVariant) next2).getName(), (dVar == null || (headerAdapter$storyly_release = dVar.getHeaderAdapter$storyly_release()) == null) ? null : headerAdapter$storyly_release.b)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    STRProductVariant sTRProductVariant4 = (STRProductVariant) next2;
                    if (dVar != null) {
                        dVar.setSelectedItem(sTRProductVariant4);
                    }
                    if (dVar != null) {
                        dVar.setup(arrayList5);
                    }
                }
            }
            iVar.getBottomIndicator().a(iVar.l);
            AppCompatTextView descLabel = iVar.getDescLabel();
            STRProductItem sTRProductItem6 = iVar.l;
            descLabel.setText(sTRProductItem6 != null ? sTRProductItem6.getDesc() : null);
        }
    }

    public final void b() {
        Object next;
        Iterator<T> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((STRProductItem) next).isAvailable$storyly_release()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        STRProductItem sTRProductItem = (STRProductItem) next;
        if (sTRProductItem == null) {
            sTRProductItem = (STRProductItem) CollectionsKt.firstOrNull((List) this.a);
        }
        this.l = sTRProductItem;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = this.a.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(((STRProductItem) it2.next()).getVariants());
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listDistinct) {
            String name = ((STRProductVariant) obj).getName();
            Object arrayList2 = linkedHashMap.get(name);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(name, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        Iterator it3 = linkedHashMap.entrySet().iterator();
        while (it3.hasNext()) {
            arrayList3.add((List) ((Map.Entry) it3.next()).getValue());
        }
        this.m = arrayList3;
    }

    public final void c() throws NoSuchMethodException {
        Object next;
        Object next2;
        Iterator<T> it = this.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((STRProductItem) next).isAvailable$storyly_release()) {
                    break;
                }
            }
        }
        if (next == null) {
            getBottomIndicator().setState$storyly_release(com.appsamurai.storyly.storylypresenter.product.productdetail.c.Disabled);
        }
        int iWidth = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.033d);
        int iWidth2 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.066d);
        int iWidth3 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.033d);
        int iWidth4 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.0335d);
        int iWidth5 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.033d);
        int iWidth6 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.048d);
        int iWidth7 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.435d);
        int iWidth8 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.045d);
        this.f75o = (int) (((double) com.appsamurai.storyly.util.o.b().height()) * 0.155d);
        float fWidth = (float) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.033d);
        int iWidth9 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.033d);
        int iWidth10 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.0027d);
        float fWidth2 = (float) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.044d);
        int iWidth11 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.027d);
        int iWidth12 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.061d);
        int iWidth13 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.05d);
        int iWidth14 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.055d);
        int iWidth15 = (int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.038d);
        this.g.b.setBackground(com.appsamurai.storyly.util.ui.b.a(this, (96 & 1) != 0 ? 0 : -1, fWidth, fWidth, 0.0f, 0.0f, null, (96 & 64) != 0 ? 0 : 0));
        getMessageContainer().setBackground(com.appsamurai.storyly.util.ui.b.a(this, Color.parseColor("#E0E0E0"), fWidth2, Integer.valueOf(Color.parseColor("#E0E0E0")), iWidth10));
        getBottomIndicator().setProduct$storyly_release((STRProductItem) CollectionsKt.firstOrNull((List) this.a));
        this.f75o = (int) getBottomIndicator().a();
        RelativeLayout relativeLayout = this.g.a;
        Class cls = Integer.TYPE;
        int i = 2;
        int i2 = 0;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        addView(relativeLayout, layoutParams);
        FrameLayout frameLayout = this.g.b;
        LinearLayout contentView = getContentView();
        ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams2, "");
        Unit unit2 = Unit.INSTANCE;
        frameLayout.addView(contentView, layoutParams2);
        FrameLayout frameLayout2 = this.g.d;
        com.appsamurai.storyly.storylypresenter.product.productdetail.b bottomIndicator = getBottomIndicator();
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, Integer.valueOf(this.f75o));
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        Unit unit3 = Unit.INSTANCE;
        frameLayout2.addView(bottomIndicator, layoutParams3);
        LinearLayout contentView2 = getContentView();
        LinearLayout headerContainer = getHeaderContainer();
        ViewGroup.LayoutParams layoutParams4 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams4, "");
        Unit unit4 = Unit.INSTANCE;
        contentView2.addView(headerContainer, layoutParams4);
        LinearLayout headerContainer2 = getHeaderContainer();
        AppCompatImageView closeIcon = getCloseIcon();
        ViewGroup.LayoutParams layoutParams5 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(iWidth2), Integer.valueOf(iWidth2));
        Intrinsics.checkNotNullExpressionValue(layoutParams5, "");
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
        layoutParams6.setMarginEnd(iWidth);
        layoutParams6.topMargin = iWidth;
        layoutParams6.setMarginStart(iWidth4);
        Unit unit5 = Unit.INSTANCE;
        headerContainer2.addView(closeIcon, layoutParams5);
        FrameLayout seperator = getSeperator();
        ViewGroup.LayoutParams layoutParams7 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, 1);
        Intrinsics.checkNotNullExpressionValue(layoutParams7, "");
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) layoutParams7;
        layoutParams8.gravity = 8388613;
        layoutParams8.topMargin = iWidth3;
        Unit unit6 = Unit.INSTANCE;
        headerContainer2.addView(seperator, layoutParams7);
        Unit unit7 = Unit.INSTANCE;
        NestedScrollView scrollView = getScrollView();
        ViewGroup.LayoutParams layoutParams9 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams9, "");
        Unit unit8 = Unit.INSTANCE;
        contentView2.addView(scrollView, layoutParams9);
        NestedScrollView scrollView2 = getScrollView();
        LinearLayout linearLayout = getLinearLayout();
        ViewGroup.LayoutParams layoutParams10 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams10, "");
        Unit unit9 = Unit.INSTANCE;
        scrollView2.addView(linearLayout, layoutParams10);
        LinearLayout linearLayout2 = getLinearLayout();
        LinearLayout messageContainer = getMessageContainer();
        ViewGroup.LayoutParams layoutParams11 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams11, "");
        FrameLayout.LayoutParams layoutParams12 = (FrameLayout.LayoutParams) layoutParams11;
        layoutParams12.topMargin = iWidth9;
        layoutParams12.setMarginStart(iWidth4);
        layoutParams12.setMarginEnd(iWidth4);
        Unit unit10 = Unit.INSTANCE;
        linearLayout2.addView(messageContainer, layoutParams11);
        LinearLayout messageContainer2 = getMessageContainer();
        AppCompatImageView messageIcon = getMessageIcon();
        ViewGroup.LayoutParams layoutParams13 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(iWidth14), Integer.valueOf(iWidth14));
        Intrinsics.checkNotNullExpressionValue(layoutParams13, "");
        ((FrameLayout.LayoutParams) layoutParams13).setMarginStart(iWidth13);
        Unit unit11 = Unit.INSTANCE;
        messageContainer2.addView(messageIcon, layoutParams13);
        AppCompatTextView messageText = getMessageText();
        ViewGroup.LayoutParams layoutParams14 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams14, "");
        FrameLayout.LayoutParams layoutParams15 = (FrameLayout.LayoutParams) layoutParams14;
        layoutParams15.setMarginStart(iWidth11);
        layoutParams15.setMarginEnd(iWidth11);
        layoutParams15.topMargin = iWidth12;
        layoutParams15.bottomMargin = iWidth12;
        Unit unit12 = Unit.INSTANCE;
        messageContainer2.addView(messageText, layoutParams14);
        Unit unit13 = Unit.INSTANCE;
        com.appsamurai.storyly.storylypresenter.product.imagelist.c productImageRecyclerView = getProductImageRecyclerView();
        ViewGroup.LayoutParams layoutParams16 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, Integer.valueOf(iWidth7));
        Intrinsics.checkNotNullExpressionValue(layoutParams16, "");
        LinearLayout.LayoutParams layoutParams17 = (LinearLayout.LayoutParams) layoutParams16;
        layoutParams17.topMargin = iWidth8;
        layoutParams17.bottomMargin = iWidth8;
        Unit unit14 = Unit.INSTANCE;
        linearLayout2.addView(productImageRecyclerView, layoutParams16);
        STRProductItem sTRProductItem = this.l;
        List<STRProductVariant> variants = sTRProductItem == null ? null : sTRProductItem.getVariants();
        if (variants != null && !variants.isEmpty()) {
            View view = new View(linearLayout2.getContext());
            view.setBackgroundColor(Color.parseColor("#EEEEEE"));
            Unit unit15 = Unit.INSTANCE;
            ViewGroup.LayoutParams layoutParams18 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, 1);
            Intrinsics.checkNotNullExpressionValue(layoutParams18, "");
            Unit unit16 = Unit.INSTANCE;
            linearLayout2.addView(view, layoutParams18);
            com.appsamurai.storyly.storylypresenter.product.variant.e variantStackView = getVariantStackView();
            ViewGroup.LayoutParams layoutParams19 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
            Intrinsics.checkNotNullExpressionValue(layoutParams19, "");
            ((LinearLayout.LayoutParams) layoutParams19).gravity = 17;
            Unit unit17 = Unit.INSTANCE;
            linearLayout2.addView(variantStackView, layoutParams19);
        }
        STRProductItem sTRProductItem2 = this.l;
        String desc = sTRProductItem2 == null ? null : sTRProductItem2.getDesc();
        if (desc != null && !StringsKt.isBlank(desc) && getLayer().i) {
            AppCompatTextView descTitle = getDescTitle();
            ViewGroup.LayoutParams layoutParams20 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
            Intrinsics.checkNotNullExpressionValue(layoutParams20, "");
            FrameLayout.LayoutParams layoutParams21 = (FrameLayout.LayoutParams) layoutParams20;
            layoutParams21.setMarginStart(iWidth4);
            layoutParams21.setMarginEnd(iWidth4);
            layoutParams21.topMargin = iWidth5 * 2;
            Unit unit18 = Unit.INSTANCE;
            linearLayout2.addView(descTitle, layoutParams20);
            AppCompatTextView descLabel = getDescLabel();
            ViewGroup.LayoutParams layoutParams22 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
            Intrinsics.checkNotNullExpressionValue(layoutParams22, "");
            FrameLayout.LayoutParams layoutParams23 = (FrameLayout.LayoutParams) layoutParams22;
            layoutParams23.setMarginStart(iWidth4);
            layoutParams23.setMarginEnd(iWidth4);
            layoutParams23.topMargin = iWidth5;
            Unit unit19 = Unit.INSTANCE;
            linearLayout2.addView(descLabel, layoutParams22);
        }
        Unit unit20 = Unit.INSTANCE;
        com.appsamurai.storyly.storylypresenter.product.imagelist.c productImageRecyclerView2 = getProductImageRecyclerView();
        STRProductItem sTRProductItem3 = this.l;
        List<String> imageUrls = sTRProductItem3 == null ? null : sTRProductItem3.getImageUrls();
        if (imageUrls == null) {
            imageUrls = CollectionsKt.emptyList();
        }
        productImageRecyclerView2.setup(imageUrls);
        AppCompatTextView descTitle2 = getDescTitle();
        float f2 = (float) (((double) iWidth6) * 0.85d);
        descTitle2.setTextSize(0, f2);
        descTitle2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        Unit unit21 = Unit.INSTANCE;
        AppCompatTextView descLabel2 = getDescLabel();
        descLabel2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        STRProductItem sTRProductItem4 = this.l;
        descLabel2.setText(sTRProductItem4 == null ? null : sTRProductItem4.getDesc());
        descLabel2.setTextSize(0, f2);
        Unit unit22 = Unit.INSTANCE;
        AppCompatTextView messageText2 = getMessageText();
        messageText2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        messageText2.setTextSize(0, iWidth15);
        Unit unit23 = Unit.INSTANCE;
        STRProductItem sTRProductItem5 = this.l;
        List<STRProductVariant> variants2 = sTRProductItem5 == null ? null : sTRProductItem5.getVariants();
        if (variants2 == null) {
            variants2 = CollectionsKt.emptyList();
        }
        a(variants2);
        com.appsamurai.storyly.storylypresenter.product.variant.e variantStackView2 = getVariantStackView();
        List<? extends List<STRProductVariant>> list = this.m;
        STRProductItem sTRProductItem6 = this.l;
        List<STRProductVariant> variants3 = sTRProductItem6 == null ? null : sTRProductItem6.getVariants();
        if (variants3 == null) {
            variants3 = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(variants3, "");
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                List list2 = (List) it2.next();
                Iterator<T> it3 = variants3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                    String name = ((STRProductVariant) next2).getName();
                    STRProductVariant sTRProductVariant = (STRProductVariant) CollectionsKt.firstOrNull(list2);
                    if (Intrinsics.areEqual(name, sTRProductVariant == null ? null : sTRProductVariant.getName())) {
                        break;
                    }
                }
                STRProductVariant sTRProductVariant2 = (STRProductVariant) next2;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((STRProductVariant) it4.next()).copy$storyly_release());
                }
                double dWidth = ((double) ((int) (((double) com.appsamurai.storyly.util.o.b().width()) * 0.435d))) * 0.25d;
                Context context = variantStackView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                com.appsamurai.storyly.storylypresenter.product.variant.d dVar = new com.appsamurai.storyly.storylypresenter.product.variant.d(context, null, i2, variantStackView2.a);
                View view2 = new View(variantStackView2.getContext());
                view2.setBackgroundColor(Color.parseColor("#EEEEEE"));
                variantStackView2.c.add(dVar);
                dVar.setComponentHeight$storyly_release((int) dWidth);
                dVar.setOnVariantSelection$storyly_release(variantStackView2.b);
                List<STRProductVariant> list3 = variants3;
                Class cls2 = Integer.TYPE;
                Class[] clsArr = new Class[i];
                clsArr[0] = cls2;
                clsArr[1] = cls2;
                Constructor constructor = LinearLayout.LayoutParams.class.getConstructor(clsArr);
                Integer numValueOf = Integer.valueOf((int) (dWidth * 1.25d));
                Object[] objArr = new Object[i];
                objArr[0] = -1;
                objArr[1] = numValueOf;
                ViewGroup.LayoutParams layoutParams24 = (ViewGroup.LayoutParams) constructor.newInstance(objArr);
                Intrinsics.checkNotNullExpressionValue(layoutParams24, "");
                LinearLayout.LayoutParams layoutParams25 = (LinearLayout.LayoutParams) layoutParams24;
                int i3 = (int) (dWidth * 0.4d);
                layoutParams25.bottomMargin = (int) (((double) i3) - (dWidth * 0.10000000149011612d));
                layoutParams25.topMargin = i3;
                Unit unit24 = Unit.INSTANCE;
                variantStackView2.addView(dVar, layoutParams24);
                i = 2;
                ViewGroup.LayoutParams layoutParams26 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls2, cls2).newInstance(-1, 1);
                Intrinsics.checkNotNullExpressionValue(layoutParams26, "");
                Unit unit25 = Unit.INSTANCE;
                variantStackView2.addView(view2, layoutParams26);
                dVar.setup(arrayList);
                dVar.setSelectedItem(sTRProductVariant2);
                i2 = 0;
                variants3 = list3;
            }
        }
        this.g.c.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.product.productdetail.i$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                i.m646instrumented$0$c$V(this.f$0, view3);
            }
        });
    }

    public final void a() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(this.g.b);
        bottomSheetBehaviorFrom.setPeekHeight(((int) (((double) com.appsamurai.storyly.util.o.b().height()) * 0.9d)) - this.f75o);
        bottomSheetBehaviorFrom.setHideable(true);
        bottomSheetBehaviorFrom.setState(5);
        bottomSheetBehaviorFrom.addBottomSheetCallback(new q(bottomSheetBehaviorFrom, this));
        Unit unit = Unit.INSTANCE;
        this.f = bottomSheetBehaviorFrom;
    }

    public final void a(List<STRProductVariant> list) {
        boolean z;
        List<? extends List<STRProductVariant>> list2 = this.m;
        int i = 0;
        for (Object obj : list2) {
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (CollectionsKt.flatten(CollectionsKt.slice((List) list2, RangesKt.until(0, i))).contains((STRProductVariant) obj2)) {
                    arrayList.add(obj2);
                }
            }
            List<STRProductItem> items = getItems();
            ArrayList<STRProductItem> arrayList2 = new ArrayList();
            for (Object obj3 : items) {
                STRProductItem sTRProductItem = (STRProductItem) obj3;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!sTRProductItem.getVariants().contains((STRProductVariant) it.next())) {
                            break;
                        }
                    }
                }
                arrayList2.add(obj3);
            }
            List<STRProductVariant> list3 = (List) com.appsamurai.storyly.util.f.a(list2, Integer.valueOf(i));
            if (list3 != null) {
                for (STRProductVariant sTRProductVariant : list3) {
                    if (arrayList2.isEmpty()) {
                        z = false;
                    } else {
                        for (STRProductItem sTRProductItem2 : arrayList2) {
                            if (sTRProductItem2.getVariants().contains(sTRProductVariant) && sTRProductItem2.isAvailable$storyly_release()) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                    }
                    sTRProductVariant.setEnabled$storyly_release(z);
                }
            }
            i++;
        }
    }

    public static final void a(i iVar, View view) {
        Intrinsics.checkNotNullParameter(iVar, "");
        iVar.a(com.appsamurai.storyly.storylypresenter.product.productdetail.a.Default);
    }

    public final void a(com.appsamurai.storyly.storylypresenter.product.productdetail.a aVar) {
        this.p = aVar;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(5);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.g.d, "alpha", 1.0f, 0.0f);
        this.n = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(300L);
        }
        ObjectAnimator objectAnimator = this.n;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.k = function4;
    }

    public final void setOnProductSelected$storyly_release(Function1<? super STRProductItem, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.i = function1;
    }

    public final void setOnBuyNowSuccess$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.j = function0;
    }

    public final void setOnBuyNowClick$storyly_release(Function4<? super STRProductItem, ? super Integer, ? super Function1<? super STRCart, Unit>, ? super Function1<? super STRCartEventResult, Unit>, Unit> function4) {
        Intrinsics.checkNotNullParameter(function4, "");
        this.h = function4;
    }

    public final Function0<Unit> getResume() {
        return this.c;
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.k;
    }

    public final Function1<STRProductItem, Unit> getOnProductSelected$storyly_release() {
        return this.i;
    }

    public final Function0<Unit> getOnBuyNowSuccess$storyly_release() {
        return this.j;
    }

    public final Function4<STRProductItem, Integer, Function1<? super STRCart, Unit>, Function1<? super STRCartEventResult, Unit>, Unit> getOnBuyNowClick$storyly_release() {
        return this.h;
    }

    public final com.appsamurai.storyly.localization.a getLocalizationManager() {
        return this.e;
    }

    public final v0 getLayer() {
        return this.d;
    }

    public final List<STRProductItem> getItems() {
        return this.a;
    }

    public static final class k extends Lambda implements Function4<STRProductItem, Integer, Function1<? super STRCart, ? extends Unit>, Function1<? super STRCartEventResult, ? extends Unit>, Unit> {
        public static final k a = new k();

        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(STRProductItem sTRProductItem, Integer num, Function1<? super STRCart, ? extends Unit> function1, Function1<? super STRCartEventResult, ? extends Unit> function12) {
            Intrinsics.checkNotNullParameter(sTRProductItem, "");
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(function12, "");
            return Unit.INSTANCE;
        }

        public k() {
            super(4);
        }
    }

    public static final class l extends Lambda implements Function0<Unit> {
        public static final l a = new l();

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }

        public l() {
            super(0);
        }
    }

    public static final class m extends Lambda implements Function1<STRProductItem, Unit> {
        public static final m a = new m();

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(STRProductItem sTRProductItem) {
            return Unit.INSTANCE;
        }

        public m() {
            super(1);
        }
    }

    public final STRConfig getConfig() {
        return this.b;
    }

    public static final class a extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.product.productdetail.b> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ i b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.product.productdetail.b invoke() {
            com.appsamurai.storyly.storylypresenter.product.productdetail.b bVar = new com.appsamurai.storyly.storylypresenter.product.productdetail.b(this.a, null, 0, this.b.getConfig(), this.b.getLayer());
            i iVar = this.b;
            bVar.setOnBuyNowClick$storyly_release(new com.appsamurai.storyly.storylypresenter.product.productdetail.g(iVar, bVar));
            bVar.setOnWishlistUpdate$storyly_release(new com.appsamurai.storyly.storylypresenter.product.productdetail.h(iVar));
            return bVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, i iVar) {
            super(0);
            this.a = context;
            this.b = iVar;
        }
    }

    public static final class c extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setGravity(8388611);
            appCompatTextView.setTextColor(Color.parseColor("#212121"));
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ i b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            i iVar = this.b;
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setTextColor(Color.parseColor("#616161"));
            String upperCase = iVar.getLayer().m.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            appCompatTextView.setText(upperCase);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, i iVar) {
            super(0);
            this.a = context;
            this.b = iVar;
        }
    }

    public static final class f extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(8388613);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setVisibility(8);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.product.productdetail.i$i, reason: collision with other inner class name */
    public static final class C0183i extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setImageResource(R.drawable.st_round_error);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0183i(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class j extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setMaxLines(3);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setGravity(8388611);
            appCompatTextView.setTextColor(Color.parseColor("#212121"));
            appCompatTextView.setTextAlignment(1);
            com.appsamurai.storyly.util.e.a(appCompatTextView);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class n extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.product.imagelist.c> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.product.imagelist.c invoke() {
            return new com.appsamurai.storyly.storylypresenter.product.imagelist.c(this.a, null, 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class o extends Lambda implements Function0<NestedScrollView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final NestedScrollView invoke() {
            return new NestedScrollView(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class p extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            FrameLayout frameLayout = new FrameLayout(this.a);
            frameLayout.setBackgroundColor(Color.parseColor("#EEEEEE"));
            return frameLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class q extends BottomSheetBehavior.BottomSheetCallback {
        public final /* synthetic */ BottomSheetBehavior<FrameLayout> a;
        public final /* synthetic */ i b;

        public q(BottomSheetBehavior<FrameLayout> bottomSheetBehavior, i iVar) {
            this.a = bottomSheetBehavior;
            this.b = iVar;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onStateChanged(View view, int i) {
            Intrinsics.checkNotNullParameter(view, "");
            if (this.a.getState() == 5) {
                ViewParent parent = this.b.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(this.b);
                }
                i iVar = this.b;
                if (iVar.p == com.appsamurai.storyly.storylypresenter.product.productdetail.a.WithSuccess) {
                    iVar.getOnBuyNowSuccess$storyly_release().invoke();
                } else {
                    iVar.getResume().invoke();
                }
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onSlide(View view, float f) {
            Intrinsics.checkNotNullParameter(view, "");
        }
    }

    public static final class r extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.product.variant.e> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ i b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.product.variant.e invoke() {
            return new com.appsamurai.storyly.storylypresenter.product.variant.e(this.a, this.b.getConfig(), new com.appsamurai.storyly.storylypresenter.product.productdetail.k(this.b));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Context context, i iVar) {
            super(0);
            this.a = context;
            this.b = iVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$c$--V, reason: not valid java name */
    public static /* synthetic */ void m646instrumented$0$c$V(i iVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(iVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
