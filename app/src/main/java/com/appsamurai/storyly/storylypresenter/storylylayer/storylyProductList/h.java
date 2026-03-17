package com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.data.p0;
import com.appsamurai.storyly.data.q0;
import com.appsamurai.storyly.data.v0;
import com.appsamurai.storyly.data.w0;
import com.appsamurai.storyly.data.y;
import com.appsamurai.storyly.storylypresenter.storylylayer.a;
import com.appsamurai.storyly.storylypresenter.storylylayer.b3;
import com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.e;
import com.appsamurai.storyly.util.o;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends b3 implements com.appsamurai.storyly.storylypresenter.storylylayer.a {
    public final STRConfig h;
    public w0 i;
    public boolean j;
    public Toast k;
    public Function0<Unit> l;
    public Function0<Unit> m;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> f101o;
    public Function3<? super q0, ? super String, ? super List<STRProductItem>, Unit> p;
    public final Lazy q;
    public final Lazy r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, STRConfig sTRConfig) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.h = sTRConfig;
        this.q = LazyKt.lazy(new b(context, this));
        this.r = LazyKt.lazy(new a(context, this));
    }

    private final com.appsamurai.storyly.verticalfeed.layer.a getFadingEdgeLayout() {
        return (com.appsamurai.storyly.verticalfeed.layer.a) this.r.getValue();
    }

    private final g getRecyclerView() {
        return (g) this.q.getValue();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final void a(q0 q0Var, String str, List<STRProductItem> list) {
        a.C0196a.a(this, q0Var, str, list);
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void d() {
        setVisibility(4);
        Toast toast = this.k;
        if (toast != null) {
            toast.cancel();
        }
        this.k = null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        super.e();
        removeAllViews();
        Toast toast = this.k;
        if (toast != null) {
            toast.cancel();
        }
        this.k = null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final Function3<q0, String, List<STRProductItem>, Unit> getOnUserActionClicked() {
        Function3 function3 = this.p;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionEnded$storyly_release() {
        Function0<Unit> function0 = this.m;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionStarted$storyly_release() {
        Function0<Unit> function0 = this.l;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.n;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        Function4 function4 = this.f101o;
        if (function4 != null) {
            return function4;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void h() {
        setVisibility(0);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 100.0f, 0.0f);
        translateAnimation.setDuration(400L);
        translateAnimation.setStartOffset(400L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(600L);
        alphaAnimation.setStartOffset(400L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        startAnimation(animationSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.g] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final void a(q0 q0Var) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(q0Var, "");
        p0 p0Var = q0Var.j;
        ?? B = 0;
        B = 0;
        w0 w0Var = p0Var instanceof w0 ? (w0) p0Var : null;
        if (w0Var == null) {
            return;
        }
        this.i = w0Var;
        setStorylyLayerItem$storyly_release(q0Var);
        setStorylyProductLayerItem$storyly_release(q0Var.k);
        g recyclerView = getRecyclerView();
        w0 w0Var2 = this.i;
        if (w0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            w0Var2 = null;
        }
        com.appsamurai.storyly.data.f fVar = w0Var2.a;
        if (fVar == null) {
            fVar = new com.appsamurai.storyly.data.f(-1);
        }
        int i = fVar.a;
        w0 w0Var3 = this.i;
        if (w0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            w0Var3 = null;
        }
        com.appsamurai.storyly.data.f fVarB = w0Var3.b;
        if (fVarB == null) {
            fVarB = com.appsamurai.storyly.config.styling.a.COLOR_EEEEEE.b();
        }
        int i2 = fVarB.a;
        w0 w0Var4 = this.i;
        if (w0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            w0Var4 = null;
        }
        com.appsamurai.storyly.data.f fVar2 = w0Var4.d;
        if (fVar2 == null) {
            fVar2 = new com.appsamurai.storyly.data.f(-16777216);
        }
        int i3 = fVar2.a;
        w0 w0Var5 = this.i;
        if (w0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            w0Var5 = null;
        }
        com.appsamurai.storyly.data.f fVar3 = w0Var5.e;
        if (fVar3 == null) {
            fVar3 = new com.appsamurai.storyly.data.f(-1);
        }
        int i4 = fVar3.a;
        w0 w0Var6 = this.i;
        if (w0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            w0Var6 = null;
        }
        com.appsamurai.storyly.data.f fVarB2 = w0Var6.f;
        if (fVarB2 == null) {
            fVarB2 = com.appsamurai.storyly.config.styling.a.COLOR_9E9E9E.b();
        }
        int i5 = fVarB2.a;
        w0 w0Var7 = this.i;
        if (w0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            w0Var7 = null;
        }
        com.appsamurai.storyly.data.f fVar4 = w0Var7.c;
        if (fVar4 == null) {
            fVar4 = new com.appsamurai.storyly.data.f(-16777216);
        }
        int i6 = fVar4.a;
        w0 w0Var8 = this.i;
        if (w0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            w0Var8 = null;
        }
        Boolean bool2 = w0Var8.k;
        boolean zBooleanValue = bool2 == null ? true : bool2.booleanValue();
        w0 w0Var9 = this.i;
        if (w0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            w0Var9 = null;
        }
        Boolean bool3 = w0Var9.j;
        boolean zBooleanValue2 = bool3 == null ? true : bool3.booleanValue();
        w0 w0Var10 = this.i;
        if (w0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            w0Var10 = null;
        }
        Boolean bool4 = w0Var10.h;
        boolean zBooleanValue3 = bool4 == null ? true : bool4.booleanValue();
        w0 w0Var11 = this.i;
        if (w0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            w0Var11 = null;
        }
        String str = w0Var11.g;
        String str2 = str == null ? "" : str;
        v0 storylyProductLayerItem$storyly_release = getStorylyProductLayerItem$storyly_release();
        boolean zBooleanValue4 = (storylyProductLayerItem$storyly_release == null || (bool = storylyProductLayerItem$storyly_release.z) == null) ? false : bool.booleanValue();
        v0 storylyProductLayerItem$storyly_release2 = getStorylyProductLayerItem$storyly_release();
        String str3 = storylyProductLayerItem$storyly_release2 == null ? null : storylyProductLayerItem$storyly_release2.B;
        v0 storylyProductLayerItem$storyly_release3 = getStorylyProductLayerItem$storyly_release();
        String str4 = storylyProductLayerItem$storyly_release3 == null ? null : storylyProductLayerItem$storyly_release3.A;
        v0 storylyProductLayerItem$storyly_release4 = getStorylyProductLayerItem$storyly_release();
        recyclerView.setupEntity(new com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a(i2, i, i6, i3, i4, i5, str2, zBooleanValue2, zBooleanValue, zBooleanValue3, Boolean.valueOf(zBooleanValue4), str4, str3, storylyProductLayerItem$storyly_release4 == null ? null : storylyProductLayerItem$storyly_release4.c()));
        if (this.i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        if (getStorylyProductLayerItem$storyly_release() == null) {
            w0 w0Var12 = this.i;
            if (w0Var12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                w0Var12 = null;
            }
            List<y> list = w0Var12.i;
            if (list != null) {
                B = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (y yVar : list) {
                    List<String> list2 = yVar.e;
                    String str5 = yVar.a;
                    String str6 = str5 == null ? "" : str5;
                    String str7 = yVar.d;
                    STRProductItem sTRProductItem = new STRProductItem("", "", str6, str7 == null ? "" : str7, "", 0.0f, null, "", list2, CollectionsKt.emptyList(), null, null, 3072, null);
                    sTRProductItem.setFormattedPrice$storyly_release(yVar.b);
                    sTRProductItem.setFormattedSalesPrice$storyly_release(yVar.c);
                    B.add(CollectionsKt.listOf(sTRProductItem));
                }
            }
        } else {
            v0 storylyProductLayerItem$storyly_release5 = getStorylyProductLayerItem$storyly_release();
            if (storylyProductLayerItem$storyly_release5 != null) {
                B = storylyProductLayerItem$storyly_release5.b();
            }
        }
        ?? recyclerView2 = getRecyclerView();
        ?? EmptyList = B;
        if (B == 0) {
            EmptyList = CollectionsKt.emptyList();
        }
        recyclerView2.setup(EmptyList);
        getOnLayerLoad$storyly_release().invoke();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        setVisibility(4);
        float fB = fVar.b();
        float fA = fVar.a();
        float f = getStorylyLayerItem$storyly_release().e == 100.0f ? 14.0f : getStorylyLayerItem$storyly_release().e;
        int iRoundToInt = MathKt.roundToInt(((double) fB) * (((double) getStorylyLayerItem$storyly_release().d) / 100.0d));
        STRConfig sTRConfig = this.h;
        StorylyVerticalFeedConfig storylyVerticalFeedConfig = sTRConfig instanceof StorylyVerticalFeedConfig ? (StorylyVerticalFeedConfig) sTRConfig : null;
        if (storylyVerticalFeedConfig != null && storylyVerticalFeedConfig.hasSidebar$storyly_release()) {
            iRoundToInt -= (int) (getResources().getDimensionPixelSize(R.dimen.reels_sidebar_view_width) * 0.8f);
        }
        int iRoundToInt2 = MathKt.roundToInt(((double) fA) * (((double) f) / 100.0d));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iRoundToInt, iRoundToInt2);
        layoutParams.leftMargin = getStorylyLayerItem$storyly_release().a().x;
        layoutParams.gravity = 0;
        layoutParams.topMargin = getStorylyLayerItem$storyly_release().a().y != 0 ? getStorylyLayerItem$storyly_release().a().y : (o.b().height() - iRoundToInt2) - (this.j ? getResources().getDimensionPixelSize(!this.h.getStory().isTitleVisible$storyly_release() ? R.dimen.reels_footer_view_height_without_title : R.dimen.reels_footer_view_height) : (int) (((double) o.b().height()) * 0.025d));
        Unit unit = Unit.INSTANCE;
        setLayoutParams(layoutParams);
        getRecyclerView().setComponentHeight$storyly_release(iRoundToInt2);
        com.appsamurai.storyly.verticalfeed.layer.a fadingEdgeLayout = getFadingEdgeLayout();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams2, "");
        Unit unit2 = Unit.INSTANCE;
        addView(fadingEdgeLayout, layoutParams2);
        com.appsamurai.storyly.verticalfeed.layer.a fadingEdgeLayout2 = getFadingEdgeLayout();
        View recyclerView = getRecyclerView();
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        Unit unit3 = Unit.INSTANCE;
        fadingEdgeLayout2.addView(recyclerView, layoutParams3);
    }

    public final void a(STRProductItem sTRProductItem) {
        STRProductItem productItem$storyly_release;
        RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iFindFirstVisibleItemPosition = linearLayoutManager == null ? 0 : linearLayoutManager.findFirstVisibleItemPosition();
        RecyclerView.LayoutManager layoutManager2 = getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
        int iFindLastVisibleItemPosition = linearLayoutManager2 == null ? 0 : linearLayoutManager2.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = getRecyclerView().findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            e.a aVar = viewHolderFindViewHolderForAdapterPosition instanceof e.a ? (e.a) viewHolderFindViewHolderForAdapterPosition : null;
            View view = aVar == null ? null : aVar.a;
            f fVar = view instanceof f ? (f) view : null;
            if (Intrinsics.areEqual((fVar == null || (productItem$storyly_release = fVar.getProductItem$storyly_release()) == null) ? null : productItem$storyly_release.getProductId(), sTRProductItem == null ? null : sTRProductItem.getProductId()) && fVar != null) {
                fVar.a(sTRProductItem, fVar.c, false);
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    public final void setVerticalFeed$storyly_release(boolean z) {
        this.j = z;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        Intrinsics.checkNotNullParameter(function4, "");
        this.f101o = function4;
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.n = function5;
    }

    public final void setOnUserInteractionStarted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.l = function0;
    }

    public static final class a extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.layer.a> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ h b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.layer.a invoke() {
            com.appsamurai.storyly.verticalfeed.layer.a aVar = new com.appsamurai.storyly.verticalfeed.layer.a(this.a);
            STRConfig sTRConfig = this.b.h;
            StorylyVerticalFeedConfig storylyVerticalFeedConfig = sTRConfig instanceof StorylyVerticalFeedConfig ? (StorylyVerticalFeedConfig) sTRConfig : null;
            if (storylyVerticalFeedConfig != null && storylyVerticalFeedConfig.hasSidebar$storyly_release()) {
                aVar.setGradientSizeRight$storyly_release((int) (o.b().width() * 0.05f));
            }
            return aVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, h hVar) {
            super(0);
            this.a = context;
            this.b = hVar;
        }
    }

    public static final class b extends Lambda implements Function0<g> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ h b;

        @Override // kotlin.jvm.functions.Function0
        public final g invoke() {
            g gVar = new g(this.a, null, 0, this.b.h);
            h hVar = this.b;
            Context context = this.a;
            gVar.setOnUserInteractionStarted$storyly_release(hVar.getOnUserInteractionStarted$storyly_release());
            gVar.setOnUserInteractionEnded$storyly_release(hVar.getOnUserInteractionEnded$storyly_release());
            gVar.setOnWishlistUpdate$storyly_release(new i(hVar));
            gVar.setOnShowToast$storyly_release(new j(hVar, context));
            gVar.setOnProductClick$storyly_release(new k(hVar));
            return gVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, h hVar) {
            super(0);
            this.a = context;
            this.b = hVar;
        }
    }

    public final void setOnUserInteractionEnded$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.m = function0;
    }

    public final void setOnUserActionClicked(Function3<? super q0, ? super String, ? super List<STRProductItem>, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.p = function3;
    }
}
