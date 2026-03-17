package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import com.appsamurai.storyly.ad.StorylyAdView;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil;
import com.appsamurai.storyly.storylypresenter.storylylayer.a;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends b3 implements com.appsamurai.storyly.storylypresenter.storylylayer.a {
    public com.appsamurai.storyly.data.b0 h;
    public StorylyAdView i;
    public Function1<? super Integer, Unit> j;
    public Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final void a(com.appsamurai.storyly.data.q0 q0Var, String str, List<STRProductItem> list) {
        a.C0196a.a(this, q0Var, str, list);
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void c() {
        StorylyAdView storylyAdView = this.i;
        if (storylyAdView != null) {
            storylyAdView.pause();
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        super.e();
        removeAllViews();
        StorylyAdView storylyAdView = this.i;
        if (storylyAdView != null) {
            storylyAdView.setOnActionClicked(null);
        }
        StorylyAdView storylyAdView2 = this.i;
        if (storylyAdView2 != null) {
            storylyAdView2.reset();
        }
        this.i = null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void g() {
        StorylyAdView storylyAdView = this.i;
        if (storylyAdView != null) {
            storylyAdView.resume();
        }
    }

    public final Function1<Integer, Unit> getOnAdReady$storyly_release() {
        Function1 function1 = this.j;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> getOnUserActionClicked() {
        Function3 function3 = this.k;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void h() {
        StorylyAdView storylyAdView = this.i;
        if (storylyAdView != null) {
            storylyAdView.resume();
        }
    }

    public final void setLayers(Map<String, ? extends View> map) {
        Intrinsics.checkNotNullParameter(map, "");
        StorylyAdView storylyAdView = this.i;
        if (storylyAdView != null) {
            storylyAdView.setLayers(map);
        }
    }

    public static final void a(h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "");
        Function1<Integer, Unit> onAdReady$storyly_release = hVar.getOnAdReady$storyly_release();
        StorylyAdView storylyAdView = hVar.i;
        onAdReady$storyly_release.invoke(Integer.valueOf(storylyAdView == null ? AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND : (int) storylyAdView.load()));
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        View view = this.i;
        if (view == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt.roundToInt(fVar.b() * (getStorylyLayerItem$storyly_release().d / 100.0f)), MathKt.roundToInt(fVar.a() * (getStorylyLayerItem$storyly_release().e / 100.0f)));
        layoutParams.setMarginStart(getStorylyLayerItem$storyly_release().a().x);
        layoutParams.topMargin = getStorylyLayerItem$storyly_release().a().y;
        setLayoutParams(layoutParams);
        measure(0, 0);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.b0 b0Var = null;
        com.appsamurai.storyly.data.b0 b0Var2 = p0Var instanceof com.appsamurai.storyly.data.b0 ? (com.appsamurai.storyly.data.b0) p0Var : null;
        if (b0Var2 == null) {
            return;
        }
        this.h = b0Var2;
        setStorylyLayerItem$storyly_release(q0Var);
        com.appsamurai.storyly.data.b0 b0Var3 = this.h;
        if (b0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            b0Var = b0Var3;
        }
        StorylyAdView storylyAdView = b0Var.a;
        this.i = storylyAdView;
        if (storylyAdView != null) {
            storylyAdView.setOnActionClicked(new a(q0Var));
        }
        getOnLayerLoad$storyly_release().invoke();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.h$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                h.a(this.f$0);
            }
        }, 200L);
    }

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            a.C0196a.a(h.this, this.b, null, null, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.appsamurai.storyly.data.q0 q0Var) {
            super(0);
            this.b = q0Var;
        }
    }

    public final void setOnUserActionClicked(Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.k = function3;
    }

    public final void setOnAdReady$storyly_release(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.j = function1;
    }
}
