package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StorylyLayoutDirection;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.k0;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.storylypresenter.storylylayer.a;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import com.appsamurai.storyly.util.ui.STRCardView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.PreloadTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Executors;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends b3 implements com.appsamurai.storyly.storylypresenter.storylylayer.a {
    public final STRConfig h;
    public final com.appsamurai.storyly.data.i0 i;
    public final com.appsamurai.storyly.localization.a j;
    public final List<BitmapTransformation> k;
    public com.appsamurai.storyly.data.k0 l;
    public com.appsamurai.storyly.data.m0 m;
    public Function0<Unit> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> f104o;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> p;
    public Pair<Integer, Integer> q;
    public boolean r;
    public boolean s;
    public com.appsamurai.storyly.storylypresenter.storylylayer.c t;
    public ObjectAnimator u;
    public final Lazy v;
    public final Lazy w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Target<?> f105x;

    public static final class d implements RequestListener<Bitmap> {
        public d() {
        }

        public static final void a(x xVar) {
            Intrinsics.checkNotNullParameter(xVar, "");
            xVar.getOnLayerLoadFail$storyly_release().invoke();
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Bitmap> target, boolean z) {
            Handler handler = new Handler(Looper.getMainLooper());
            final x xVar = x.this;
            handler.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.x$d$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    x.d.a(xVar);
                }
            });
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onResourceReady(Bitmap bitmap, Object obj, Target<Bitmap> target, DataSource dataSource, boolean z) {
            Bitmap bitmap2 = bitmap;
            if (!z) {
                return false;
            }
            x.this.setImageInfo(bitmap2);
            x.this.getOnLayerLoad$storyly_release().invoke();
            return false;
        }
    }

    public static final class e implements RequestListener<Drawable> {
        public e() {
        }

        public static final void a(x xVar) {
            Intrinsics.checkNotNullParameter(xVar, "");
            xVar.getOnLayerLoadFail$storyly_release().invoke();
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
            Handler handler = new Handler(Looper.getMainLooper());
            final x xVar = x.this;
            handler.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.x$e$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    x.e.a(xVar);
                }
            });
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
            if (!z) {
                return false;
            }
            x.this.getOnImageReady$storyly_release().invoke();
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, STRConfig sTRConfig, com.appsamurai.storyly.data.i0 i0Var, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.h = sTRConfig;
        this.i = i0Var;
        this.j = aVar;
        this.k = CollectionsKt.listOf((Object[]) new BitmapTransformation[]{new CenterCrop(), new CenterInside(), new FitCenter()});
        this.q = new Pair<>(0, 0);
        this.v = LazyKt.lazy(new b(context));
        this.w = LazyKt.lazy(new c(context));
        com.appsamurai.storyly.util.ui.n.b(this);
    }

    private final STRCardView getContainer() {
        return (STRCardView) this.v.getValue();
    }

    private final AppCompatImageView getImageView() {
        return (AppCompatImageView) this.w.getValue();
    }

    private final Integer getPositionGravity() {
        com.appsamurai.storyly.data.t tVar = getStorylyLayer$storyly_release().b;
        switch (tVar == null ? -1 : a.$EnumSwitchMapping$1[tVar.ordinal()]) {
            case -1:
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return 51;
            case 2:
                return 49;
            case 3:
                return 53;
            case 4:
                return 19;
            case 5:
                return 17;
            case 6:
                return 21;
            case 7:
                return 83;
            case 8:
                return 81;
            case 9:
                return 85;
        }
    }

    private final void setImageFromSource(com.appsamurai.storyly.data.k0 k0Var) {
        int iOrdinal = k0Var.k.ordinal();
        if (iOrdinal == 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            com.appsamurai.storyly.data.f fVar = k0Var.e;
            gradientDrawable.setColor(fVar != null ? fVar.a : 0);
            getImageView().setBackground(gradientDrawable);
            getOnLayerLoad$storyly_release().invoke();
            return;
        }
        int[] intArray = null;
        if (iOrdinal != 1) {
            if (iOrdinal != 2 || this.i == null) {
                return;
            }
            RequestBuilder<Bitmap> requestBuilderColorUtilsCompanion = Glide.ColorUtils(getContext().getApplicationContext()).ColorUtilsCompanion();
            requestBuilderColorUtilsCompanion.ColorUtilsCompanion = k0Var.d;
            requestBuilderColorUtilsCompanion.ColorUtils = true;
            d dVar = new d();
            requestBuilderColorUtilsCompanion.IsEnabledMessage = null;
            RequestBuilder<Bitmap> requestBuilderIsEnabledMessage = requestBuilderColorUtilsCompanion.IsEnabledMessage(dVar);
            this.f105x = requestBuilderIsEnabledMessage.ColorUtilsCompanion(PreloadTarget.IsEnabledMessageCompanion(requestBuilderIsEnabledMessage.ToggleMessage, Integer.MIN_VALUE, Integer.MIN_VALUE), null, requestBuilderIsEnabledMessage, Executors.FlutterError());
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        List<com.appsamurai.storyly.data.f> list = k0Var.f;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((com.appsamurai.storyly.data.f) it.next()).a));
            }
            intArray = CollectionsKt.toIntArray(arrayList);
        }
        if (intArray == null) {
            intArray = new int[]{0};
        }
        gradientDrawable2.setColors(intArray);
        getImageView().setBackground(gradientDrawable2);
        getOnLayerLoad$storyly_release().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setImageInfo(Bitmap bitmap) {
        Pair<Integer, Integer> pair;
        Pair<Integer, Integer> pair2;
        if (bitmap == null) {
            return;
        }
        float width = bitmap.getWidth() / bitmap.getHeight();
        com.appsamurai.storyly.data.k0 storylyLayer$storyly_release = getStorylyLayer$storyly_release();
        if (storylyLayer$storyly_release.b != null && storylyLayer$storyly_release.a != null) {
            float fWidth = com.appsamurai.storyly.util.o.c().width();
            float fHeight = com.appsamurai.storyly.util.o.b().height();
            float f = fWidth / fHeight;
            this.r = true;
            if (getStorylyLayer$storyly_release().a == com.appsamurai.storyly.data.v.Fill) {
                if (width > f) {
                    pair = new Pair<>(Integer.valueOf((int) (width * fHeight)), Integer.valueOf((int) fHeight));
                } else {
                    pair2 = new Pair<>(Integer.valueOf((int) fWidth), Integer.valueOf((int) (fWidth / width)));
                    pair = pair2;
                }
            } else if (width > f) {
                pair2 = new Pair<>(Integer.valueOf((int) fWidth), Integer.valueOf((int) (fWidth / width)));
                pair = pair2;
            } else {
                pair = new Pair<>(Integer.valueOf((int) (width * fHeight)), Integer.valueOf((int) fHeight));
            }
            this.q = pair;
            return;
        }
        int iRoundToInt = MathKt.roundToInt(com.appsamurai.storyly.util.o.c().height() * (getStorylyLayerItem$storyly_release().e / 100.0f));
        if (bitmap.getHeight() == 0 || iRoundToInt == 0) {
            return;
        }
        int iRoundToInt2 = MathKt.roundToInt(com.appsamurai.storyly.util.o.c().width() * (getStorylyLayerItem$storyly_release().d / 100.0f));
        float f2 = iRoundToInt2;
        float f3 = iRoundToInt;
        float f4 = f2 / f3;
        boolean z = (getStorylyLayerItem$storyly_release().b == 0.0f && getStorylyLayerItem$storyly_release().c == 0.0f && getStorylyLayerItem$storyly_release().d == 100.0f) || getStorylyLayer$storyly_release().i;
        com.appsamurai.storyly.storylypresenter.storylylayer.c cVar = width > f4 ? com.appsamurai.storyly.storylypresenter.storylylayer.c.HORIZONTAL : com.appsamurai.storyly.storylypresenter.storylylayer.c.VERTICAL;
        this.t = cVar;
        if (cVar == com.appsamurai.storyly.storylypresenter.storylylayer.c.VERTICAL) {
            double dHeight = com.appsamurai.storyly.util.o.c().height();
            Pair<Integer, Integer> pair3 = new Pair<>(Integer.valueOf(iRoundToInt2), Integer.valueOf((int) (f2 / width)));
            this.q = pair3;
            this.s = ((double) (pair3.getSecond().intValue() - iRoundToInt)) > dHeight * 0.02d && !z;
            return;
        }
        double dWidth = com.appsamurai.storyly.util.o.c().width();
        Pair<Integer, Integer> pair4 = new Pair<>(Integer.valueOf((int) (f3 * width)), Integer.valueOf(iRoundToInt));
        this.q = pair4;
        this.s = ((double) (pair4.getFirst().intValue() - iRoundToInt2)) > dWidth * 0.02d && !z;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        Target<?> target = this.f105x;
        if (target != null) {
            Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(target);
        }
        this.f105x = null;
        ObjectAnimator objectAnimator = this.u;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.u;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        getImageView().clearAnimation();
        Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(new RequestManager.ClearTarget(getImageView()));
        removeAllViews();
        getContainer().removeAllViews();
        com.appsamurai.storyly.util.ui.n.b(this);
        this.r = false;
        this.s = false;
    }

    public final Function0<Unit> getOnImageReady$storyly_release() {
        Function0<Unit> function0 = this.n;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> getOnUserActionClicked() {
        Function3 function3 = this.f104o;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.p;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final com.appsamurai.storyly.data.k0 getStorylyLayer$storyly_release() {
        com.appsamurai.storyly.data.k0 k0Var = this.l;
        if (k0Var != null) {
            return k0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void i() {
        if (Intrinsics.areEqual(getStorylyLayerItem$storyly_release().a, "image_cta")) {
            getImageView().setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.x$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    x.m696instrumented$0$i$V(this.f$0, view);
                }
            });
            setImportantForAccessibility(1);
            AppCompatImageView imageView = getImageView();
            String strA = getStorylyLayer$storyly_release().j;
            if (strA == null) {
                strA = this.j.a(R.string.st_desc_imagecta, (2 & 2) != 0 ? new Object[0] : null);
            }
            imageView.setContentDescription(strA);
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final void a(com.appsamurai.storyly.data.q0 q0Var, String str, List<STRProductItem> list) {
        a.C0196a.a(this, q0Var, str, list);
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        String str;
        String str2 = "";
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.k0 k0Var = p0Var instanceof com.appsamurai.storyly.data.k0 ? (com.appsamurai.storyly.data.k0) p0Var : null;
        if (k0Var == null) {
            return;
        }
        setStorylyLayer$storyly_release(k0Var);
        setStorylyLayerItem$storyly_release(q0Var);
        Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(new RequestManager.ClearTarget(getImageView()));
        setImageFromSource(getStorylyLayer$storyly_release());
        i();
        setRotation(q0Var.h);
        if (getStorylyLayer$storyly_release().i) {
            setImportantForAccessibility(1);
            com.appsamurai.storyly.data.m0 m0Var = this.m;
            if (m0Var != null && (str = m0Var.d) != null) {
                str2 = str;
            }
            setContentDescription(str2);
        }
    }

    public static final void a(x xVar, View view) {
        Intrinsics.checkNotNullParameter(xVar, "");
        xVar.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.D, xVar.getStorylyLayerItem$storyly_release(), null, null, null);
        a.C0196a.a(xVar, xVar.getStorylyLayerItem$storyly_release(), xVar.getStorylyLayer$storyly_release().h, null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0144  */
    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f r10) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.storylylayer.x.a(com.appsamurai.storyly.storylypresenter.storylylayer.f):void");
    }

    public static final void a(x xVar) {
        ObjectAnimator objectAnimatorOfFloat;
        float x2;
        Intrinsics.checkNotNullParameter(xVar, "");
        if (xVar.t == com.appsamurai.storyly.storylypresenter.storylylayer.c.HORIZONTAL) {
            if (xVar.h.getLayoutDirection() == StorylyLayoutDirection.LTR) {
                x2 = xVar.getImageView().getX() - (xVar.getImageView().getWidth() - xVar.getWidth());
            } else {
                x2 = xVar.getImageView().getX() + (xVar.getImageView().getWidth() - xVar.getWidth());
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(xVar.getImageView(), "x", x2);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(xVar.getImageView(), "y", xVar.getImageView().getY() - (xVar.getImageView().getHeight() - xVar.getHeight()));
        }
        xVar.u = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setStartDelay(400L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.addListener(new z(objectAnimatorOfFloat));
            objectAnimatorOfFloat.start();
        }
    }

    public final void setStorylyLayer$storyly_release(com.appsamurai.storyly.data.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "");
        this.l = k0Var;
    }

    public final void setStorylyItem$storyly_release(com.appsamurai.storyly.data.m0 m0Var) {
        this.m = m0Var;
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.p = function5;
    }

    public final void setOnUserActionClicked(Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.f104o = function3;
    }

    public final void setOnImageReady$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.n = function0;
    }

    public static final class b extends Lambda implements Function0<STRCardView> {
        public static int ColorUtils;
        public static int FlutterError;
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final STRCardView invoke() {
            STRCardView sTRCardView = new STRCardView(this.a, null, 2, null);
            sTRCardView.setCardElevation(0.0f);
            sTRCardView.setCardBackgroundColor(0);
            sTRCardView.setClickable(false);
            return sTRCardView;
        }

        public static int ColorUtilsCompanion() {
            int i = FlutterError;
            int i2 = i % 9020653;
            FlutterError = i + 1;
            if (i2 != 0) {
                return ColorUtils;
            }
            int i3 = (int) Runtime.getRuntime().totalMemory();
            ColorUtils = i3;
            return i3;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final com.appsamurai.storyly.data.m0 getStorylyItem$storyly_release() {
        return this.m;
    }

    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[k0.b.values().length];
            iArr[0] = 1;
            iArr[1] = 2;
            iArr[2] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.appsamurai.storyly.data.t.values().length];
            com.appsamurai.storyly.data.t tVar = com.appsamurai.storyly.data.t.TopLeft;
            iArr2[0] = 1;
            com.appsamurai.storyly.data.t tVar2 = com.appsamurai.storyly.data.t.TopCenter;
            iArr2[1] = 2;
            com.appsamurai.storyly.data.t tVar3 = com.appsamurai.storyly.data.t.TopRight;
            iArr2[2] = 3;
            com.appsamurai.storyly.data.t tVar4 = com.appsamurai.storyly.data.t.Left;
            iArr2[3] = 4;
            com.appsamurai.storyly.data.t tVar5 = com.appsamurai.storyly.data.t.Center;
            iArr2[4] = 5;
            com.appsamurai.storyly.data.t tVar6 = com.appsamurai.storyly.data.t.Right;
            iArr2[5] = 6;
            com.appsamurai.storyly.data.t tVar7 = com.appsamurai.storyly.data.t.BottomLeft;
            iArr2[6] = 7;
            com.appsamurai.storyly.data.t tVar8 = com.appsamurai.storyly.data.t.BottomCenter;
            iArr2[7] = 8;
            com.appsamurai.storyly.data.t tVar9 = com.appsamurai.storyly.data.t.BottomRight;
            iArr2[8] = 9;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final class c extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setClickable(false);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$i$--V, reason: not valid java name */
    public static /* synthetic */ void m696instrumented$0$i$V(x xVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(xVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
