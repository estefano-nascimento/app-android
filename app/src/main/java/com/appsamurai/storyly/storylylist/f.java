package com.appsamurai.storyly.storylylist;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StoryGroupAnimation;
import com.appsamurai.storyly.StoryGroupStyle;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.j0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.exoplayer2.common.video.VideoSize;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.util.ui.STRCardView;
import com.appsamurai.storyly.util.ui.m;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends o {
    public final com.appsamurai.storyly.storylylist.j b;
    public final com.appsamurai.storyly.databinding.m c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final int h;
    public final int i;
    public final int j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f65o;
    public final Lazy p;
    public Animator q;
    public Animator r;

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.f$f, reason: collision with other inner class name */
    public static final class C0169f implements RequestListener<Drawable> {
        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final /* bridge */ /* synthetic */ boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
            return false;
        }
    }

    public static final class g implements RequestListener<Drawable> {
        public final /* synthetic */ StoryGroup b;

        public g(StoryGroup storyGroup) {
            this.b = storyGroup;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
            f.this.b(this.b);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, com.appsamurai.storyly.storylylist.j jVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(jVar, "");
        this.b = jVar;
        com.appsamurai.storyly.databinding.m mVarA = com.appsamurai.storyly.databinding.m.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(mVarA, "");
        this.c = mVarA;
        this.d = LazyKt.lazy(new j(context, this));
        this.e = LazyKt.lazy(new l(context));
        this.f = LazyKt.lazy(new m(context));
        this.g = LazyKt.lazy(new k(context, this));
        int iB = jVar.b().b();
        this.h = iB;
        int iC = jVar.b().c();
        this.i = iC;
        this.j = (int) Math.max(jVar.b().a() - (iB + (iC * 0.5f)), 0.0f);
        this.k = LazyKt.lazy(new b(context, this));
        this.l = LazyKt.lazy(new h(context));
        this.m = LazyKt.lazy(new d(context));
        this.n = LazyKt.lazy(new i(context, this));
        this.f65o = LazyKt.lazy(new e(context));
        this.p = LazyKt.lazy(new c(context, this));
        j();
        m();
        n();
        h();
        i();
        g();
        addView(mVarA.a(), new FrameLayout.LayoutParams(jVar.c().b(), jVar.c().a()));
    }

    private final STRCardView getAvatarCardView() {
        return (STRCardView) this.k.getValue();
    }

    private final u getBadgeView() {
        return (u) this.p.getValue();
    }

    private final m0 getCurrentStory() {
        List<m0> list;
        i0 storylyGroupItem = getStorylyGroupItem();
        Integer numValueOf = storylyGroupItem == null ? null : Integer.valueOf(storylyGroupItem.d());
        if (numValueOf == null) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        i0 storylyGroupItem2 = getStorylyGroupItem();
        if (storylyGroupItem2 == null || (list = storylyGroupItem2.f) == null) {
            return null;
        }
        return (m0) CollectionsKt.getOrNull(list, iIntValue);
    }

    private final FrameLayout getGroupIconWrapper() {
        return (FrameLayout) this.m.getValue();
    }

    private final String getIconPath() {
        i0 storylyGroupItem = getStorylyGroupItem();
        if (storylyGroupItem == null) {
            return null;
        }
        return storylyGroupItem.c;
    }

    private final AppCompatImageView getPinIcon() {
        return (AppCompatImageView) this.f65o.getValue();
    }

    private final AppCompatImageView getStorylyIcon() {
        return (AppCompatImageView) this.l.getValue();
    }

    private final com.appsamurai.storyly.util.ui.m getStorylyIconBorder() {
        return (com.appsamurai.storyly.util.ui.m) this.n.getValue();
    }

    private final STRCardView getThumbnailCardView() {
        return (STRCardView) this.d.getValue();
    }

    private final FrameLayout getThumbnailGradientView() {
        return (FrameLayout) this.g.getValue();
    }

    private final AppCompatImageView getThumbnailIcon() {
        return (AppCompatImageView) this.e.getValue();
    }

    private final String getThumbnailIconPath() {
        m0 currentStory = getCurrentStory();
        String str = currentStory == null ? null : currentStory.g;
        if (str != null) {
            return str;
        }
        m0 currentStory2 = getCurrentStory();
        String str2 = currentStory2 != null ? currentStory2.e : null;
        return str2 == null ? getIconPath() : str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String getThumbnailVideoPath() {
        /*
            r3 = this;
            com.appsamurai.storyly.data.m0 r0 = r3.getCurrentStory()
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.String r2 = r0.e
            if (r2 != 0) goto Lc
            r0 = r1
        Lc:
            if (r0 != 0) goto Lf
            goto L12
        Lf:
            java.lang.String r0 = r0.f
            goto L13
        L12:
            r0 = r1
        L13:
            if (r0 != 0) goto L2d
            com.appsamurai.storyly.data.i0 r0 = r3.getStorylyGroupItem()
            if (r0 != 0) goto L1c
            goto L2e
        L1c:
            java.lang.String r0 = r0.d
            if (r0 != 0) goto L21
            goto L2e
        L21:
            com.appsamurai.storyly.data.m0 r2 = r3.getCurrentStory()
            if (r2 != 0) goto L29
            r2 = r1
            goto L2b
        L29:
            java.lang.String r2 = r2.g
        L2b:
            if (r2 != 0) goto L2e
        L2d:
            r1 = r0
        L2e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylylist.f.getThumbnailVideoPath():java.lang.String");
    }

    private final s getThumbnailVideoView() {
        return (s) this.f.getValue();
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final boolean a(ExoPlayer exoPlayer) {
        Boolean bool;
        boolean zBooleanValue;
        String thumbnailVideoPath = getThumbnailVideoPath();
        if (thumbnailVideoPath == null) {
            bool = null;
        } else {
            getThumbnailVideoView().a(exoPlayer, thumbnailVideoPath);
            bool = Boolean.TRUE;
        }
        if (bool == null) {
            o();
            zBooleanValue = false;
        } else {
            zBooleanValue = bool.booleanValue();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.c.d, "alpha", 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "");
        objectAnimatorOfFloat.addListener(new com.appsamurai.storyly.storylylist.g(this));
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        Unit unit = Unit.INSTANCE;
        this.q = objectAnimatorOfFloat;
        return zBooleanValue;
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void b() {
        com.appsamurai.storyly.util.ui.m storylyIconBorder = getStorylyIconBorder();
        storylyIconBorder.H = false;
        m.a aVar = storylyIconBorder.n;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void c() {
        getThumbnailVideoView().a();
        l();
        k();
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void d() {
        getThumbnailVideoView().a();
        l();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.c.d, "alpha", 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "");
        objectAnimatorOfFloat.addListener(new com.appsamurai.storyly.storylylist.h(this));
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        Unit unit = Unit.INSTANCE;
        this.q = objectAnimatorOfFloat;
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void e() {
        o();
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void f() {
        getStorylyIconBorder().c();
    }

    public final void g() {
        this.c.b.addView(getBadgeView(), new FrameLayout.LayoutParams(-2, -2));
    }

    public final void h() {
        getAvatarCardView().addView(getStorylyIcon());
        com.appsamurai.storyly.storylylist.b bVar = this.b.d;
        float f = bVar.b;
        float f2 = (this.h + (this.i * 0.5f)) * 2.0f;
        float f3 = bVar.c;
        FrameLayout groupIconWrapper = getGroupIconWrapper();
        STRCardView avatarCardView = getAvatarCardView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (f - f2), (int) (f3 - f2));
        layoutParams.gravity = 17;
        Unit unit = Unit.INSTANCE;
        groupIconWrapper.addView(avatarCardView, layoutParams);
        FrameLayout groupIconWrapper2 = getGroupIconWrapper();
        com.appsamurai.storyly.util.ui.m storylyIconBorder = getStorylyIconBorder();
        com.appsamurai.storyly.storylylist.b bVar2 = this.b.d;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(bVar2.b, bVar2.c);
        layoutParams2.gravity = 17;
        Unit unit2 = Unit.INSTANCE;
        groupIconWrapper2.addView(storylyIconBorder, layoutParams2);
        getStorylyIconBorder().setAvatarBackgroundColor$storyly_release(0);
        this.c.e.removeAllViews();
        FrameLayout frameLayout = this.c.e;
        FrameLayout groupIconWrapper3 = getGroupIconWrapper();
        com.appsamurai.storyly.storylylist.b bVar3 = this.b.d;
        frameLayout.addView(groupIconWrapper3, 0, new ViewGroup.LayoutParams(bVar3.b, bVar3.c));
    }

    public final void i() {
        int i2;
        this.c.f.setVisibility(8);
        int iOrdinal = this.b.d.q.ordinal();
        if (iOrdinal == 0) {
            i2 = R.drawable.st_pin_pin_icon;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R.drawable.st_pin_star_icon;
        }
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), i2);
        if (drawableColorUtilsCompanion == null) {
            drawableColorUtilsCompanion = null;
        } else {
            DrawableCompat.ColorUtils(drawableColorUtilsCompanion, getSettings().d.s);
        }
        getPinIcon().setImageDrawable(drawableColorUtilsCompanion);
        getPinIcon().setBackground(com.appsamurai.storyly.util.ui.b.a(this, this.b.d.r, r2.v, null, 0, 12));
        int i3 = (int) (this.b.d.u * 0.15f);
        getPinIcon().setPadding(i3, i3, i3, i3);
        this.c.f.removeAllViews();
        FrameLayout frameLayout = this.c.f;
        AppCompatImageView pinIcon = getPinIcon();
        int i4 = this.b.d.u;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i4, i4);
        layoutParams.setMargins(0, 0, 0, 0);
        switch (getSettings().d.w) {
            case TopLeft:
            case TopCenter:
            case TopRight:
                layoutParams.gravity = 48;
                layoutParams.topMargin = (int) getSettings().d.t.y;
                break;
            case Left:
            case Center:
            case Right:
                layoutParams.gravity = 16;
                break;
            case BottomLeft:
            case BottomCenter:
            case BottomRight:
                layoutParams.gravity = 80;
                layoutParams.bottomMargin = (int) getSettings().d.t.y;
                break;
        }
        switch (getSettings().d.w) {
            case TopLeft:
            case Left:
            case BottomLeft:
                layoutParams.gravity |= 3;
                layoutParams.leftMargin = (int) getSettings().d.t.x;
                break;
            case TopCenter:
            case Center:
            case BottomCenter:
                layoutParams.gravity = 1 | layoutParams.gravity;
                break;
            case TopRight:
            case Right:
            case BottomRight:
                layoutParams.gravity |= 5;
                layoutParams.rightMargin = (int) getSettings().d.t.x;
                break;
        }
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(pinIcon, layoutParams);
    }

    public final void j() {
        STRCardView thumbnailCardView = getThumbnailCardView();
        AppCompatImageView thumbnailIcon = getThumbnailIcon();
        com.appsamurai.storyly.storylylist.e eVar = this.b.e;
        thumbnailCardView.addView(thumbnailIcon, new FrameLayout.LayoutParams(eVar.a, eVar.b));
        STRCardView thumbnailCardView2 = getThumbnailCardView();
        s thumbnailVideoView = getThumbnailVideoView();
        com.appsamurai.storyly.storylylist.e eVar2 = this.b.e;
        thumbnailCardView2.addView(thumbnailVideoView, new FrameLayout.LayoutParams(eVar2.a, eVar2.b));
        STRCardView thumbnailCardView3 = getThumbnailCardView();
        FrameLayout thumbnailGradientView = getThumbnailGradientView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.b.e.a, (int) (r2.b * 0.33f));
        layoutParams.gravity = getSettings().e.d == com.appsamurai.storyly.data.x.Top ? 48 : 80;
        Unit unit = Unit.INSTANCE;
        thumbnailCardView3.addView(thumbnailGradientView, layoutParams);
        FrameLayout frameLayout = this.c.h;
        STRCardView thumbnailCardView4 = getThumbnailCardView();
        com.appsamurai.storyly.storylylist.e eVar3 = this.b.e;
        frameLayout.addView(thumbnailCardView4, new FrameLayout.LayoutParams(eVar3.a, eVar3.b));
    }

    public final void k() {
        Animator animator = this.q;
        if (animator != null) {
            animator.end();
        }
        this.q = null;
        RelativeLayout relativeLayout = this.c.c;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
        relativeLayout.setVisibility(0);
        this.c.c.setAlpha(1.0f);
    }

    public final void l() {
        getThumbnailIcon().setScaleX(1.0f);
        getThumbnailIcon().setScaleY(1.0f);
        Animator animator = this.r;
        if (animator != null) {
            animator.end();
        }
        this.r = null;
        getThumbnailIcon().setScaleX(1.0f);
        getThumbnailIcon().setScaleY(1.0f);
    }

    public final void m() {
        int i2;
        ViewGroup.LayoutParams layoutParams = this.c.d.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = null;
        FrameLayout.LayoutParams layoutParams3 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams3 != null) {
            int i3 = a.$EnumSwitchMapping$0[getSettings().e.d.ordinal()];
            if (i3 == 1) {
                i2 = 49;
            } else if (i3 == 2) {
                i2 = 17;
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = 81;
            }
            layoutParams3.gravity = i2;
            layoutParams3.width = getSettings().d.b;
            layoutParams3.topMargin = getSettings().e.f;
            layoutParams3.bottomMargin = getSettings().e.f;
            layoutParams2 = layoutParams3;
        }
        this.c.d.setLayoutParams(layoutParams2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void n() {
        AppCompatTextView appCompatTextView = this.c.g;
        appCompatTextView.setVisibility(getSettings().d.B.b ? 0 : 8);
        appCompatTextView.setTypeface(getSettings().d.B.a);
        appCompatTextView.setGravity(getSettings().d.B.c);
        appCompatTextView.setTextAlignment(1);
        appCompatTextView.setTextSize(0, getSettings().d.B.d);
        appCompatTextView.setLineHeight((int) getSettings().d.B.e);
        i0 storylyGroupItem = getStorylyGroupItem();
        LinearLayout.LayoutParams layoutParams = null;
        appCompatTextView.setTextColor(a(storylyGroupItem == null ? null : storylyGroupItem.e()));
        appCompatTextView.setLines(getSettings().d.B.f);
        appCompatTextView.setIncludeFontPadding(false);
        appCompatTextView.setMinLines(getSettings().d.B.g);
        appCompatTextView.setMaxLines(getSettings().d.B.h);
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "");
        com.appsamurai.storyly.util.e.a(appCompatTextView);
        ViewGroup.LayoutParams layoutParams2 = appCompatTextView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 != null) {
            layoutParams3.topMargin = getSettings().d.h;
            Unit unit = Unit.INSTANCE;
            layoutParams = layoutParams3;
        }
        appCompatTextView.setLayoutParams(layoutParams);
    }

    public final void o() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.1f);
        valueAnimatorOfFloat.setDuration(2500L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylylist.f$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.a(this.f$0, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
        Unit unit = Unit.INSTANCE;
        this.r = valueAnimatorOfFloat;
    }

    @Override // com.appsamurai.storyly.storylylist.o, com.appsamurai.storyly.config.styling.group.StoryGroupView
    public final void populateView(StoryGroup storyGroup) {
        j0 j0Var;
        RequestOptions requestOptionsIsEnabledMessageCompanion;
        j0 j0Var2;
        getStorylyIconBorder().setTheme(this.b.d.f61o);
        Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(new RequestManager.ClearTarget(getStorylyIcon()));
        Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(new RequestManager.ClearTarget(getThumbnailIcon()));
        k();
        l();
        getGroupIconWrapper().setVisibility(0);
        if (storyGroup == null) {
            this.c.g.setText("");
            getStorylyIconBorder().setBorderColor$storyly_release(CollectionsKt.listOf((Object[]) new Integer[]{0, 0}));
            this.c.f.setVisibility(4);
            getBadgeView().a();
            return;
        }
        this.c.g.setText(storyGroup.getTitle());
        RequestOptions requestOptionsIsEnabledMessageCompanion2 = this.b.e.c > 0 ? RequestOptions.IsEnabledMessageCompanion(new MultiTransformation(new com.appsamurai.storyly.util.ui.h(new com.appsamurai.storyly.data.m((Float) null, (Float) null, (Float) null, 7)), new RoundedCorners(this.b.e.c))) : RequestOptions.IsEnabledMessageCompanion(new MultiTransformation(new com.appsamurai.storyly.util.ui.h(new com.appsamurai.storyly.data.m((Float) null, (Float) null, (Float) null, 7))));
        Intrinsics.checkNotNullExpressionValue(requestOptionsIsEnabledMessageCompanion2, "");
        RequestBuilder<Drawable> requestBuilderIsEnabledMessageCompanion = Glide.ColorUtils(getContext().getApplicationContext()).IsEnabledMessageCompanion(getThumbnailIconPath()).IsEnabledMessageCompanion(requestOptionsIsEnabledMessageCompanion2);
        C0169f c0169f = new C0169f();
        requestBuilderIsEnabledMessageCompanion.IsEnabledMessage = null;
        requestBuilderIsEnabledMessageCompanion.IsEnabledMessage(c0169f).ColorUtils(getThumbnailIcon());
        if (!this.b.e.e) {
            getGroupIconWrapper().setVisibility(4);
            b(storyGroup);
            return;
        }
        if (this.j > 0) {
            Transformation[] transformationArr = new Transformation[2];
            i0 storylyGroupItem = getStorylyGroupItem();
            transformationArr[0] = new com.appsamurai.storyly.util.ui.h((storylyGroupItem == null || (j0Var2 = storylyGroupItem.k) == null) ? null : j0Var2.d);
            transformationArr[1] = new RoundedCorners(this.j);
            requestOptionsIsEnabledMessageCompanion = RequestOptions.IsEnabledMessageCompanion(new MultiTransformation(transformationArr));
        } else {
            Transformation[] transformationArr2 = new Transformation[1];
            i0 storylyGroupItem2 = getStorylyGroupItem();
            transformationArr2[0] = new com.appsamurai.storyly.util.ui.h((storylyGroupItem2 == null || (j0Var = storylyGroupItem2.k) == null) ? null : j0Var.d);
            requestOptionsIsEnabledMessageCompanion = RequestOptions.IsEnabledMessageCompanion(new MultiTransformation(transformationArr2));
        }
        Intrinsics.checkNotNullExpressionValue(requestOptionsIsEnabledMessageCompanion, "");
        RequestBuilder<Drawable> requestBuilderIsEnabledMessageCompanion2 = Glide.ColorUtils(getContext().getApplicationContext()).IsEnabledMessageCompanion(getIconPath()).IsEnabledMessageCompanion(requestOptionsIsEnabledMessageCompanion);
        g gVar = new g(storyGroup);
        requestBuilderIsEnabledMessageCompanion2.IsEnabledMessage = null;
        requestBuilderIsEnabledMessageCompanion2.IsEnabledMessage(gVar).ColorUtils(getStorylyIcon());
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.appsamurai.storyly.StoryGroup r7) {
        /*
            r6 = this;
            com.appsamurai.storyly.util.ui.m r0 = r6.getStorylyIconBorder()
            boolean r1 = r7.getSeen()
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L13
            com.appsamurai.storyly.storylylist.j r1 = r6.b
            com.appsamurai.storyly.storylylist.b r1 = r1.d
            java.util.List<java.lang.Integer> r1 = r1.m
            goto L2e
        L13:
            com.appsamurai.storyly.StoryGroupStyle r1 = r7.getStyle()
            if (r1 == 0) goto L25
            java.util.List r1 = r1.getBorderUnseenColors()
            if (r1 != 0) goto L20
            goto L25
        L20:
            java.util.List r1 = kotlin.collections.CollectionsKt.toList(r1)
            goto L26
        L25:
            r1 = r2
        L26:
            if (r1 != 0) goto L2e
            com.appsamurai.storyly.storylylist.j r1 = r6.b
            com.appsamurai.storyly.storylylist.b r1 = r1.d
            java.util.List<java.lang.Integer> r1 = r1.n
        L2e:
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            java.util.List r4 = kotlin.collections.CollectionsKt.listOf(r4)
            java.util.List r1 = kotlin.collections.CollectionsKt.plus(r1, r4)
            java.util.List r1 = kotlin.collections.CollectionsKt.filterNotNull(r1)
            r0.setBorderColor$storyly_release(r1)
            com.appsamurai.storyly.databinding.m r0 = r6.c
            android.widget.FrameLayout r0 = r0.f
            com.appsamurai.storyly.storylylist.j r1 = r6.b
            com.appsamurai.storyly.storylylist.b r1 = r1.d
            boolean r1 = r1.p
            r4 = 0
            r5 = 8
            if (r1 == 0) goto L6d
            com.appsamurai.storyly.data.i0 r1 = r6.getStorylyGroupItem()
            if (r1 == 0) goto L6d
            boolean r1 = r1.h
            if (r1 != r3) goto L6d
            com.appsamurai.storyly.data.i0 r1 = r6.getStorylyGroupItem()
            if (r1 == 0) goto L68
            com.appsamurai.storyly.data.j0 r1 = r1.k
            if (r1 != 0) goto L65
            goto L68
        L65:
            com.appsamurai.storyly.data.h0 r1 = r1.c
            goto L69
        L68:
            r1 = r2
        L69:
            if (r1 != 0) goto L6d
            r1 = r4
            goto L6e
        L6d:
            r1 = r5
        L6e:
            r0.setVisibility(r1)
            com.appsamurai.storyly.databinding.m r0 = r6.c
            androidx.appcompat.widget.AppCompatTextView r0 = r0.g
            com.appsamurai.storyly.storylylist.j r1 = r6.b
            com.appsamurai.storyly.storylylist.b r1 = r1.d
            com.appsamurai.storyly.storylylist.d0 r1 = r1.B
            boolean r1 = r1.b
            if (r1 == 0) goto L80
            goto L81
        L80:
            r4 = r5
        L81:
            r0.setVisibility(r4)
            com.appsamurai.storyly.databinding.m r0 = r6.c
            androidx.appcompat.widget.AppCompatTextView r0 = r0.g
            int r1 = r6.a(r7)
            r0.setTextColor(r1)
            com.appsamurai.storyly.storylylist.u r0 = r6.getBadgeView()
            com.appsamurai.storyly.StoryGroupStyle r7 = r7.getStyle()
            if (r7 != 0) goto L9a
            goto L9e
        L9a:
            com.appsamurai.storyly.StoryGroupBadgeStyle r2 = r7.getBadge()
        L9e:
            r0.a(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylylist.f.b(com.appsamurai.storyly.StoryGroup):void");
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void a() {
        l();
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void a(VideoSize videoSize) {
        getThumbnailVideoView().a(videoSize, new com.appsamurai.storyly.data.m((Float) null, (Float) null, (Float) null, 7));
    }

    public static final void a(f fVar, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(fVar, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            float fFloatValue = ((Float) animatedValue).floatValue();
            fVar.getThumbnailIcon().setScaleX(fFloatValue);
            fVar.getThumbnailIcon().setScaleY(fFloatValue);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
    }

    public final int a(StoryGroup storyGroup) {
        StoryGroupStyle style;
        Integer textUnseenColor = null;
        if (Intrinsics.areEqual(storyGroup == null ? null : Boolean.valueOf(storyGroup.getSeen()), Boolean.TRUE)) {
            return this.b.d.k;
        }
        if (storyGroup != null && (style = storyGroup.getStyle()) != null) {
            textUnseenColor = style.getTextUnseenColor();
        }
        if (textUnseenColor == null) {
            return this.b.d.l;
        }
        return textUnseenColor.intValue();
    }

    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[com.appsamurai.storyly.data.x.values().length];
            com.appsamurai.storyly.data.x xVar = com.appsamurai.storyly.data.x.Top;
            iArr[0] = 1;
            com.appsamurai.storyly.data.x xVar2 = com.appsamurai.storyly.data.x.Center;
            iArr[1] = 2;
            com.appsamurai.storyly.data.x xVar3 = com.appsamurai.storyly.data.x.Bottom;
            iArr[2] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.appsamurai.storyly.data.s.values().length];
            com.appsamurai.storyly.data.s sVar = com.appsamurai.storyly.data.s.Star;
            iArr2[1] = 1;
            com.appsamurai.storyly.data.s sVar2 = com.appsamurai.storyly.data.s.Pin;
            iArr2[0] = 2;
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[com.appsamurai.storyly.data.t.values().length];
            com.appsamurai.storyly.data.t tVar = com.appsamurai.storyly.data.t.TopLeft;
            iArr3[0] = 1;
            com.appsamurai.storyly.data.t tVar2 = com.appsamurai.storyly.data.t.TopCenter;
            iArr3[1] = 2;
            com.appsamurai.storyly.data.t tVar3 = com.appsamurai.storyly.data.t.TopRight;
            iArr3[2] = 3;
            com.appsamurai.storyly.data.t tVar4 = com.appsamurai.storyly.data.t.Left;
            iArr3[3] = 4;
            com.appsamurai.storyly.data.t tVar5 = com.appsamurai.storyly.data.t.Center;
            iArr3[4] = 5;
            com.appsamurai.storyly.data.t tVar6 = com.appsamurai.storyly.data.t.Right;
            iArr3[5] = 6;
            com.appsamurai.storyly.data.t tVar7 = com.appsamurai.storyly.data.t.BottomLeft;
            iArr3[6] = 7;
            com.appsamurai.storyly.data.t tVar8 = com.appsamurai.storyly.data.t.BottomCenter;
            iArr3[7] = 8;
            com.appsamurai.storyly.data.t tVar9 = com.appsamurai.storyly.data.t.BottomRight;
            iArr3[8] = 9;
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static final class b extends Lambda implements Function0<STRCardView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ f b;

        @Override // kotlin.jvm.functions.Function0
        public final STRCardView invoke() {
            STRCardView sTRCardView = new STRCardView(this.a, null, 2, null);
            f fVar = this.b;
            sTRCardView.setCardElevation(0.0f);
            sTRCardView.setRadius(fVar.j);
            sTRCardView.setCardBackgroundColor(fVar.getSettings().d.i);
            return sTRCardView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, f fVar) {
            super(0);
            this.a = context;
            this.b = fVar;
        }
    }

    public static final class c extends Lambda implements Function0<u> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ f b;

        @Override // kotlin.jvm.functions.Function0
        public final u invoke() {
            return new u(this.a, this.b.getSettings());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, f fVar) {
            super(0);
            this.a = context;
            this.b = fVar;
        }
    }

    public static final class d extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return new FrameLayout(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            return new AppCompatImageView(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setScaleType(ImageView.ScaleType.MATRIX);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class i extends Lambda implements Function0<com.appsamurai.storyly.util.ui.m> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ f b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.util.ui.m invoke() {
            com.appsamurai.storyly.util.ui.m mVar = new com.appsamurai.storyly.util.ui.m(this.a, this.b.getSettings().d.f61o == StoryGroupAnimation.Disabled);
            f fVar = this.b;
            mVar.set_borderDistance(Integer.valueOf(fVar.h));
            mVar.set_borderThickness(Integer.valueOf(fVar.i));
            mVar.set_borderRadius(Integer.valueOf(fVar.getSettings().d.e));
            return mVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context, f fVar) {
            super(0);
            this.a = context;
            this.b = fVar;
        }
    }

    public static final class j extends Lambda implements Function0<STRCardView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ f b;

        @Override // kotlin.jvm.functions.Function0
        public final STRCardView invoke() {
            STRCardView sTRCardView = new STRCardView(this.a, null, 2, null);
            f fVar = this.b;
            sTRCardView.setCardElevation(0.0f);
            sTRCardView.setRadius(fVar.getSettings().e.c);
            sTRCardView.setCardBackgroundColor(0);
            return sTRCardView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context, f fVar) {
            super(0);
            this.a = context;
            this.b = fVar;
        }
    }

    public static final class k extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ f b;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            FrameLayout frameLayout = new FrameLayout(this.a);
            GradientDrawable gradientDrawable = new GradientDrawable(this.b.getSettings().e.d == com.appsamurai.storyly.data.x.Top ? GradientDrawable.Orientation.BOTTOM_TOP : GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216});
            gradientDrawable.setGradientType(0);
            Unit unit = Unit.INSTANCE;
            frameLayout.setBackground(gradientDrawable);
            frameLayout.setAlpha(0.4f);
            return frameLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context, f fVar) {
            super(0);
            this.a = context;
            this.b = fVar;
        }
    }

    public static final class l extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setScaleType(ImageView.ScaleType.MATRIX);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class m extends Lambda implements Function0<s> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final s invoke() {
            s sVar = new s(this.a);
            sVar.setVisibility(8);
            return sVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final com.appsamurai.storyly.storylylist.j getSettings() {
        return this.b;
    }
}
