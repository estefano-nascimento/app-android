package com.appsamurai.storyly.verticalfeed.reelslist;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.StoryGroupStyle;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.j0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.exoplayer2.common.video.VideoSize;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.storylylist.s;
import com.appsamurai.storyly.util.ui.STRCardView;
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
import com.dynatrace.android.agent.AdkSettings;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends com.appsamurai.storyly.storylylist.o {
    public final com.appsamurai.storyly.verticalfeed.reelslist.g b;
    public final com.appsamurai.storyly.databinding.f c;
    public float d;
    public Pair<Integer, Integer> e;
    public final int f;
    public Pair<Integer, Integer> g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f121o;

    public static final class d implements RequestListener<Drawable> {
        public final /* synthetic */ StoryGroup b;

        public d(StoryGroup storyGroup) {
            this.b = storyGroup;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
            a aVar = a.this;
            aVar.c.f.setVisibility(aVar.getSettings().c.f.b ? 0 : 8);
            a aVar2 = a.this;
            aVar2.c.f.setTextColor(aVar2.getSettings().c.i);
            com.appsamurai.storyly.verticalfeed.reelslist.c badgeView = a.this.getBadgeView();
            StoryGroupStyle style = this.b.getStyle();
            badgeView.a(style == null ? null : style.getBadge());
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, com.appsamurai.storyly.verticalfeed.reelslist.g gVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(gVar, "");
        this.b = gVar;
        com.appsamurai.storyly.databinding.f fVarA = com.appsamurai.storyly.databinding.f.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(fVarA, "");
        this.c = fVarA;
        this.d = 12.0f;
        this.f = (int) Math.max(gVar.b().a(), 0.0f);
        this.h = LazyKt.lazy(new C0218a(context, this));
        this.i = LazyKt.lazy(new i(context));
        this.j = LazyKt.lazy(new h(context));
        this.k = LazyKt.lazy(new e(context));
        this.l = LazyKt.lazy(new g());
        this.m = LazyKt.lazy(new f());
        this.n = LazyKt.lazy(new c(context));
        this.f121o = LazyKt.lazy(new b(context, this));
        setGroupSize$storyly_release(getGroupSize());
        getReelsIconContainerView().a(getGroupSize$storyly_release());
        this.d = (float) (getGroupSize$storyly_release().getSecond().doubleValue() * 0.049d);
        addView(fVarA.a(), new FrameLayout.LayoutParams(getGroupSize$storyly_release().getFirst().intValue(), getGroupSize$storyly_release().getSecond().intValue()));
        g();
        j();
        m();
        l();
        k();
        i();
    }

    private final STRCardView getAvatarCardView() {
        return (STRCardView) this.h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.verticalfeed.reelslist.c getBadgeView() {
        return (com.appsamurai.storyly.verticalfeed.reelslist.c) this.f121o.getValue();
    }

    private final FrameLayout getGroupIconWrapper() {
        return (FrameLayout) this.n.getValue();
    }

    private final String getIconPath() {
        i0 storylyGroupItem = getStorylyGroupItem();
        if (storylyGroupItem == null) {
            return null;
        }
        return storylyGroupItem.c;
    }

    private final FrameLayout getReelsGradientView() {
        return (FrameLayout) this.k.getValue();
    }

    private final com.appsamurai.storyly.verticalfeed.reelslist.f getReelsIconContainerView() {
        return (com.appsamurai.storyly.verticalfeed.reelslist.f) this.m.getValue();
    }

    private final q getReelsTypeIndicatorView() {
        return (q) this.l.getValue();
    }

    private final s getStoryGroupVideoView() {
        return (s) this.j.getValue();
    }

    private final AppCompatImageView getStorylyIcon() {
        return (AppCompatImageView) this.i.getValue();
    }

    public final void g() {
        getAvatarCardView().addView(getStorylyIcon(), new FrameLayout.LayoutParams(-1, -1));
        getAvatarCardView().addView(getStoryGroupVideoView(), new FrameLayout.LayoutParams(-1, -1));
        getGroupIconWrapper().addView(getAvatarCardView(), new FrameLayout.LayoutParams(-1, -1));
        this.c.e.removeAllViews();
        this.c.e.addView(getGroupIconWrapper(), 0, new ViewGroup.LayoutParams(getGroupSize$storyly_release().getFirst().intValue(), getGroupSize$storyly_release().getSecond().intValue()));
    }

    public final Pair<Integer, Integer> getGroupSize$storyly_release() {
        Pair<Integer, Integer> pair = this.e;
        if (pair != null) {
            return pair;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void h() {
        getStoryGroupVideoView().a();
    }

    public final void i() {
        getBadgeView().setFontSize$storyly_release(this.d);
        this.c.d.addView(getBadgeView(), new FrameLayout.LayoutParams(-2, -2));
    }

    public final void j() {
        getReelsGradientView().setBackground(ContextCompat.getDrawable(getContext(), R.drawable.reels_list_view_gradient));
        getAvatarCardView().addView(getReelsGradientView(), new FrameLayout.LayoutParams(-1, -1));
        getReelsGradientView().bringToFront();
    }

    public final void k() {
        int iDoubleValue = (int) (getGroupSize$storyly_release().getSecond().doubleValue() * 0.0345d);
        int iDoubleValue2 = (int) (getGroupSize$storyly_release().getSecond().doubleValue() * 0.0345d);
        FrameLayout frameLayout = this.c.b;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = iDoubleValue;
        layoutParams2.leftMargin = iDoubleValue2;
        layoutParams2.rightMargin = iDoubleValue2;
        frameLayout.setLayoutParams(layoutParams2);
    }

    public final void l() {
        int iDoubleValue = (int) ((getGroupSize$storyly_release().getSecond().doubleValue() * 0.0345d) / 2.0d);
        int iDoubleValue2 = (int) (getGroupSize$storyly_release().getSecond().doubleValue() * 0.0345d);
        FrameLayout frameLayout = this.c.c;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        frameLayout.setVisibility(this.b.c.l ? 0 : 8);
        FrameLayout frameLayout2 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
        ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = iDoubleValue;
        layoutParams2.leftMargin = iDoubleValue2;
        layoutParams2.rightMargin = iDoubleValue2;
        frameLayout2.setLayoutParams(layoutParams2);
    }

    public final void m() {
        int iDoubleValue = (int) ((getGroupSize$storyly_release().getSecond().doubleValue() * 0.0345d) / 2.0d);
        int iDoubleValue2 = (int) (getGroupSize$storyly_release().getSecond().doubleValue() * 0.0345d);
        TextView textView = this.c.f;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = iDoubleValue;
        layoutParams2.leftMargin = iDoubleValue2;
        layoutParams2.rightMargin = iDoubleValue2;
        textView.setLayoutParams(layoutParams2);
        this.c.f.setVisibility(this.b.c.f.b ? 0 : 8);
        this.c.f.setTypeface(this.b.c.f.a);
        this.c.f.setTextColor(this.b.c.i);
        this.c.f.setTextSize(0, this.d);
        this.c.f.setLines(2);
        TextView textView2 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(textView2, "");
        com.appsamurai.storyly.util.e.a(textView2);
    }

    public final void setupVideoView$storyly_release(ExoPlayer exoPlayer) {
        s storyGroupVideoView = getStoryGroupVideoView();
        i0 storylyGroupItem = getStorylyGroupItem();
        storyGroupVideoView.a(exoPlayer, storylyGroupItem == null ? null : storylyGroupItem.d);
    }

    private final Pair<Integer, Integer> getGroupSize() {
        if (this.b.b.a != StoryGroupListOrientation.Vertical) {
            return new Pair<>(Integer.valueOf(this.b.c.b), Integer.valueOf(this.b.c.a));
        }
        int iWidth = com.appsamurai.storyly.util.o.b().width();
        com.appsamurai.storyly.verticalfeed.reelslist.d dVar = this.b.b;
        int i2 = dVar.b;
        int i3 = ((iWidth - ((i2 - 1) * dVar.c)) - (dVar.g * 2)) / i2;
        return new Pair<>(Integer.valueOf(i3), Integer.valueOf((int) (((double) i3) / 0.666d)));
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void a(VideoSize videoSize) {
        j0 j0Var;
        s storyGroupVideoView = getStoryGroupVideoView();
        i0 storylyGroupItem = getStorylyGroupItem();
        storyGroupVideoView.a(videoSize, (storylyGroupItem == null || (j0Var = storylyGroupItem.k) == null) ? null : j0Var.d);
    }

    @Override // com.appsamurai.storyly.storylylist.o, com.appsamurai.storyly.config.styling.group.StoryGroupView
    public final void populateView(StoryGroup storyGroup) {
        RequestOptions requestOptionsIsEnabledMessageCompanion;
        j0 j0Var;
        m0 m0Var;
        String string;
        List<m0> list;
        Object next;
        j0 j0Var2;
        Pair<Integer, Integer> pair = this.g;
        if (pair != null && (pair.getFirst().intValue() != getGroupSize$storyly_release().getFirst().intValue() || pair.getSecond().intValue() != getGroupSize$storyly_release().getSecond().intValue())) {
            m();
            g();
            removeAllViews();
            addView(this.c.a, new FrameLayout.LayoutParams(getGroupSize$storyly_release().getFirst().intValue(), getGroupSize$storyly_release().getSecond().intValue()));
        }
        this.g = new Pair<>(getGroupSize$storyly_release().getFirst(), getGroupSize$storyly_release().getSecond());
        Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(new RequestManager.ClearTarget(getStorylyIcon()));
        if (storyGroup == null) {
            this.c.f.setText("");
            getBadgeView().a();
            return;
        }
        this.c.f.setText(storyGroup.getTitle());
        if (this.f > 0) {
            Transformation[] transformationArr = new Transformation[2];
            i0 storylyGroupItem = getStorylyGroupItem();
            transformationArr[0] = new com.appsamurai.storyly.util.ui.h((storylyGroupItem == null || (j0Var2 = storylyGroupItem.k) == null) ? null : j0Var2.d);
            transformationArr[1] = new RoundedCorners(this.f);
            requestOptionsIsEnabledMessageCompanion = RequestOptions.IsEnabledMessageCompanion(new MultiTransformation(transformationArr));
        } else {
            Transformation[] transformationArr2 = new Transformation[1];
            i0 storylyGroupItem2 = getStorylyGroupItem();
            transformationArr2[0] = new com.appsamurai.storyly.util.ui.h((storylyGroupItem2 == null || (j0Var = storylyGroupItem2.k) == null) ? null : j0Var.d);
            requestOptionsIsEnabledMessageCompanion = RequestOptions.IsEnabledMessageCompanion(new MultiTransformation(transformationArr2));
        }
        Intrinsics.checkNotNullExpressionValue(requestOptionsIsEnabledMessageCompanion, "");
        RequestBuilder<Drawable> requestBuilderIsEnabledMessageCompanion = Glide.ColorUtils(getContext().getApplicationContext()).IsEnabledMessageCompanion(getIconPath()).IsEnabledMessageCompanion(requestOptionsIsEnabledMessageCompanion);
        d dVar = new d(storyGroup);
        requestBuilderIsEnabledMessageCompanion.IsEnabledMessage = null;
        requestBuilderIsEnabledMessageCompanion.IsEnabledMessage(dVar).ColorUtils(getStorylyIcon());
        q reelsTypeIndicatorView = getReelsTypeIndicatorView();
        i0 storylyGroupItem3 = getStorylyGroupItem();
        int iIntValue = getGroupSize$storyly_release().getSecond().intValue();
        float f2 = this.d;
        if (storylyGroupItem3 == null || (list = storylyGroupItem3.f) == null) {
            m0Var = null;
        } else {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                StoryType storyType = ((m0) next).j;
                if (storyType == StoryType.Video || storyType == StoryType.LongVideo) {
                    break;
                }
            }
            m0Var = (m0) next;
        }
        boolean z = m0Var != null;
        TextView textView = reelsTypeIndicatorView.b.c;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        textView.setVisibility(z ? 0 : 8);
        ImageView imageView = reelsTypeIndicatorView.b.b;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        imageView.setVisibility(z ^ true ? 0 : 8);
        if (z) {
            if ((m0Var == null ? null : m0Var.i) == null) {
                string = reelsTypeIndicatorView.getContext().getString(R.string.st_default_long_video_time_text);
                Intrinsics.checkNotNullExpressionValue(string, "");
            } else {
                int iLongValue = (int) ((r1.longValue() / 1000.0f) % 60.0f);
                StringBuilder sb = new StringBuilder();
                sb.append((int) ((r1.longValue() / 1000.0f) / 60.0f));
                sb.append(':');
                sb.append(iLongValue < 10 ? Intrinsics.stringPlus(AdkSettings.PLATFORM_TYPE_MOBILE, Integer.valueOf(iLongValue)) : String.valueOf(iLongValue));
                string = sb.toString();
            }
            reelsTypeIndicatorView.b.c.setText(string);
            reelsTypeIndicatorView.b.c.setTextColor(reelsTypeIndicatorView.a.c.i);
            reelsTypeIndicatorView.b.c.setTypeface(reelsTypeIndicatorView.a.c.f.a);
            reelsTypeIndicatorView.b.c.setTextSize(0, f2);
        } else {
            int i2 = (int) (((double) iIntValue) * 0.079d);
            ImageView imageView2 = reelsTypeIndicatorView.b.b;
            Intrinsics.checkNotNullExpressionValue(imageView2, "");
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            if (layoutParams == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = i2;
            layoutParams.height = i2;
            imageView2.setLayoutParams(layoutParams);
        }
        com.appsamurai.storyly.verticalfeed.reelslist.f reelsIconContainerView = getReelsIconContainerView();
        i0 storylyGroupItem4 = getStorylyGroupItem();
        float f3 = this.d;
        if (storylyGroupItem4 != null) {
            Pair<Integer, Integer> pair2 = reelsIconContainerView.b;
            Integer second = pair2 == null ? null : pair2.getSecond();
            int iIntValue2 = (int) (((double) (second == null ? reelsIconContainerView.a.c.a : second.intValue())) * 0.06d);
            Pair<Integer, Integer> pair3 = reelsIconContainerView.b;
            Integer second2 = pair3 == null ? null : pair3.getSecond();
            int iIntValue3 = (int) (((double) (second2 == null ? reelsIconContainerView.a.c.a : second2.intValue())) * 0.01d);
            Pair<Integer, Integer> pair4 = reelsIconContainerView.b;
            Integer second3 = pair4 != null ? pair4.getSecond() : null;
            int iIntValue4 = (int) (((double) (second3 == null ? reelsIconContainerView.a.c.a : second3.intValue())) * 0.0345d);
            reelsIconContainerView.c.c.setTextSize(0, f3);
            reelsIconContainerView.c.f.setTextSize(0, f3);
            reelsIconContainerView.c.f.setTypeface(reelsIconContainerView.a.c.f.a);
            reelsIconContainerView.c.c.setTypeface(reelsIconContainerView.a.c.f.a);
            Drawable drawable = reelsIconContainerView.a.c.h;
            if (drawable != null) {
                reelsIconContainerView.c.g.setImageDrawable(drawable);
            }
            Drawable drawable2 = reelsIconContainerView.a.c.g;
            if (drawable2 != null) {
                reelsIconContainerView.c.d.setImageDrawable(drawable2);
            }
            int i3 = reelsIconContainerView.a.c.i;
            reelsIconContainerView.c.f.setTextColor(i3);
            reelsIconContainerView.c.c.setTextColor(i3);
            ImageView imageView3 = reelsIconContainerView.c.d;
            Intrinsics.checkNotNullExpressionValue(imageView3, "");
            ViewGroup.LayoutParams layoutParams2 = imageView3.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
            layoutParams3.width = iIntValue2;
            layoutParams3.height = iIntValue2;
            layoutParams3.setMarginEnd(iIntValue3);
            imageView3.setLayoutParams(layoutParams3);
            ImageView imageView4 = reelsIconContainerView.c.g;
            Intrinsics.checkNotNullExpressionValue(imageView4, "");
            ViewGroup.LayoutParams layoutParams4 = imageView4.getLayoutParams();
            if (layoutParams4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams4;
            layoutParams5.width = iIntValue2;
            layoutParams5.height = iIntValue2;
            layoutParams5.setMarginEnd(iIntValue3);
            imageView4.setLayoutParams(layoutParams5);
            LinearLayout linearLayout = reelsIconContainerView.c.b;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            ViewGroup.LayoutParams layoutParams6 = linearLayout.getLayoutParams();
            if (layoutParams6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams6;
            layoutParams7.setMarginEnd(iIntValue4);
            linearLayout.setLayoutParams(layoutParams7);
            reelsIconContainerView.c.b.setVisibility(storylyGroupItem4.q >= ((long) reelsIconContainerView.a.c.j) ? 0 : 8);
            reelsIconContainerView.c.c.setText(com.appsamurai.storyly.util.l.a(storylyGroupItem4.q));
            reelsIconContainerView.c.e.setVisibility(storylyGroupItem4.r < ((long) reelsIconContainerView.a.c.k) ? 8 : 0);
            reelsIconContainerView.c.f.setText(com.appsamurai.storyly.util.l.a(storylyGroupItem4.r));
        }
    }

    public final void setGroupSize$storyly_release(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "");
        this.e = pair;
    }

    public final void setFontSize$storyly_release(float f2) {
        this.d = f2;
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.reelslist.a$a, reason: collision with other inner class name */
    public static final class C0218a extends Lambda implements Function0<STRCardView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ a b;

        @Override // kotlin.jvm.functions.Function0
        public final STRCardView invoke() {
            STRCardView sTRCardView = new STRCardView(this.a, null, 2, null);
            a aVar = this.b;
            sTRCardView.setCardElevation(0.0f);
            sTRCardView.setRadius(aVar.f);
            sTRCardView.setCardBackgroundColor(aVar.getSettings().c.c);
            return sTRCardView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0218a(Context context, a aVar) {
            super(0);
            this.a = context;
            this.b = aVar;
        }
    }

    public static final class b extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.reelslist.c> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ a b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.reelslist.c invoke() {
            return new com.appsamurai.storyly.verticalfeed.reelslist.c(this.a, this.b.getSettings());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, a aVar) {
            super(0);
            this.a = context;
            this.b = aVar;
        }
    }

    public static final class c extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return new FrameLayout(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return new FrameLayout(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class f extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.reelslist.f> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.reelslist.f invoke() {
            FrameLayout frameLayout = a.this.c.b;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            return new com.appsamurai.storyly.verticalfeed.reelslist.f(frameLayout, a.this.getSettings());
        }

        public f() {
            super(0);
        }
    }

    public static final class g extends Lambda implements Function0<q> {
        @Override // kotlin.jvm.functions.Function0
        public final q invoke() {
            FrameLayout frameLayout = a.this.c.c;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            return new q(frameLayout, a.this.getSettings());
        }

        public g() {
            super(0);
        }
    }

    public static final class h extends Lambda implements Function0<s> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final s invoke() {
            s sVar = new s(this.a);
            sVar.setVisibility(8);
            return sVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class i extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setScaleType(ImageView.ScaleType.MATRIX);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final com.appsamurai.storyly.verticalfeed.reelslist.g getSettings() {
        return this.b;
    }

    public final float getFontSize$storyly_release() {
        return this.d;
    }
}
