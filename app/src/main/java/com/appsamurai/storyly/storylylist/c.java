package com.appsamurai.storyly.storylylist;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import java.util.Collection;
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
public final class c extends o {
    public final j b;
    public final int c;
    public final int d;
    public final int e;
    public final com.appsamurai.storyly.databinding.n f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public n n;

    public static final class e implements RequestListener<Drawable> {
        public final /* synthetic */ StoryGroup b;

        public e(StoryGroup storyGroup) {
            this.b = storyGroup;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
            List<Integer> list;
            List<Integer> borderUnseenColors;
            com.appsamurai.storyly.util.ui.m storylyIconBorder = c.this.getStorylyIconBorder();
            c cVar = c.this;
            StoryGroup storyGroup = this.b;
            if (storyGroup.getSeen()) {
                list = cVar.b.d.m;
            } else {
                StoryGroupStyle style = storyGroup.getStyle();
                List<Integer> list2 = (style == null || (borderUnseenColors = style.getBorderUnseenColors()) == null) ? null : CollectionsKt.toList(borderUnseenColors);
                list = list2 == null ? cVar.b.d.n : list2;
            }
            storylyIconBorder.setBorderColor$storyly_release(CollectionsKt.filterNotNull(CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.listOf(CollectionsKt.firstOrNull((List) list)))));
            c cVar2 = c.this;
            cVar2.f.d.setVisibility(c.c(cVar2) ? 0 : 8);
            c cVar3 = c.this;
            cVar3.f.e.setVisibility(cVar3.getSettings().d.B.b ? 0 : 8);
            c cVar4 = c.this;
            cVar4.f.e.setTextColor(cVar4.a(this.b));
            u badgeView = c.this.getBadgeView();
            StoryGroupStyle style2 = this.b.getStyle();
            badgeView.a(style2 != null ? style2.getBadge() : null);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, j jVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(jVar, "");
        this.b = jVar;
        int iB = jVar.b().b();
        this.c = iB;
        int iC = jVar.b().c();
        this.d = iC;
        this.e = (int) Math.max(jVar.b().a() - (iB + (iC * 0.5f)), 0.0f);
        com.appsamurai.storyly.databinding.n nVarA = com.appsamurai.storyly.databinding.n.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(nVarA, "");
        this.f = nVarA;
        this.g = LazyKt.lazy(new a(context, this));
        this.h = LazyKt.lazy(new g(context));
        this.i = LazyKt.lazy(new f(context));
        this.j = LazyKt.lazy(new C0163c(context));
        this.k = LazyKt.lazy(new h(context, this));
        this.l = LazyKt.lazy(new d(context));
        this.m = LazyKt.lazy(new b(context, this));
        addView(nVarA.a());
        i();
        g();
        h();
        nVarA.b.addView(getBadgeView(), new FrameLayout.LayoutParams(-2, -2));
    }

    public static final boolean c(c cVar) {
        i0 storylyGroupItem;
        j0 j0Var;
        if (cVar.b.d.p && (storylyGroupItem = cVar.getStorylyGroupItem()) != null && storylyGroupItem.h) {
            i0 storylyGroupItem2 = cVar.getStorylyGroupItem();
            if (((storylyGroupItem2 == null || (j0Var = storylyGroupItem2.k) == null) ? null : j0Var.c) == null) {
                return true;
            }
        }
        return false;
    }

    private final STRCardView getAvatarCardView() {
        return (STRCardView) this.g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u getBadgeView() {
        return (u) this.m.getValue();
    }

    private final FrameLayout getGroupIconWrapper() {
        return (FrameLayout) this.j.getValue();
    }

    private final String getIconPath() {
        i0 storylyGroupItem = getStorylyGroupItem();
        if (storylyGroupItem == null) {
            return null;
        }
        return storylyGroupItem.c;
    }

    private final AppCompatImageView getPinIcon() {
        return (AppCompatImageView) this.l.getValue();
    }

    private final s getStoryGroupVideoView() {
        return (s) this.i.getValue();
    }

    private final AppCompatImageView getStorylyIcon() {
        return (AppCompatImageView) this.h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.util.ui.m getStorylyIconBorder() {
        return (com.appsamurai.storyly.util.ui.m) this.k.getValue();
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void d() {
        getStoryGroupVideoView().a();
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void f() {
        getStorylyIconBorder().c();
    }

    public final void g() {
        getGroupIconWrapper().addView(getAvatarCardView());
        getGroupIconWrapper().addView(getStorylyIconBorder());
        getAvatarCardView().addView(getStorylyIcon());
        getAvatarCardView().addView(getStoryGroupVideoView());
        this.f.c.addView(getGroupIconWrapper());
        n nVarA = this.b.d.a(null);
        this.n = nVarA;
        a(nVarA);
    }

    public final void h() {
        int i;
        this.f.d.setVisibility(8);
        int iOrdinal = this.b.d.q.ordinal();
        if (iOrdinal == 0) {
            i = R.drawable.st_pin_pin_icon;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.drawable.st_pin_star_icon;
        }
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), i);
        if (drawableColorUtilsCompanion == null) {
            drawableColorUtilsCompanion = null;
        } else {
            DrawableCompat.ColorUtils(drawableColorUtilsCompanion, getSettings().d.s);
        }
        getPinIcon().setImageDrawable(drawableColorUtilsCompanion);
        getPinIcon().setBackground(com.appsamurai.storyly.util.ui.b.a(this, this.b.d.r, r2.v, null, 0, 12));
        int i2 = (int) (this.b.d.u * 0.15f);
        getPinIcon().setPadding(i2, i2, i2, i2);
        this.f.d.removeAllViews();
        FrameLayout frameLayout = this.f.d;
        AppCompatImageView pinIcon = getPinIcon();
        int i3 = this.b.d.u;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i3);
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
    public final void i() {
        AppCompatTextView appCompatTextView = this.f.e;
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
        appCompatTextView.setPadding(0, 0, 0, 0);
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

    /* JADX WARN: Removed duplicated region for block: B:9:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.appsamurai.storyly.storylylist.n r8) {
        /*
            r7 = this;
            float r0 = r8.a
            int r1 = r7.c
            float r1 = (float) r1
            int r2 = r7.d
            float r2 = (float) r2
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 * r3
            float r1 = r1 + r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 * r2
            float r2 = r8.b
            com.appsamurai.storyly.util.ui.STRCardView r4 = r7.getAvatarCardView()
            float r0 = r0 - r1
            int r0 = (int) r0
            float r2 = r2 - r1
            int r1 = (int) r2
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r2.<init>(r0, r1)
            r5 = 17
            r2.gravity = r5
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            r4.setLayoutParams(r2)
            androidx.appcompat.widget.AppCompatImageView r2 = r7.getStorylyIcon()
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            r4.<init>(r0, r1)
            r2.setLayoutParams(r4)
            com.appsamurai.storyly.storylylist.s r2 = r7.getStoryGroupVideoView()
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            r4.<init>(r0, r1)
            r2.setLayoutParams(r4)
            com.appsamurai.storyly.util.ui.m r0 = r7.getStorylyIconBorder()
            float r1 = r8.a
            int r1 = (int) r1
            float r2 = r8.b
            int r2 = (int) r2
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            r4.<init>(r1, r2)
            r4.gravity = r5
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r0.setLayoutParams(r4)
            android.widget.FrameLayout r0 = r7.getGroupIconWrapper()
            float r1 = r8.a
            int r1 = (int) r1
            float r2 = r8.b
            int r2 = (int) r2
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            r4.<init>(r1, r2)
            r0.setLayoutParams(r4)
            com.appsamurai.storyly.databinding.n r0 = r7.f
            android.widget.LinearLayout r0 = r0.a
            float r1 = r8.a
            int r1 = (int) r1
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r4 = -1
            r2.<init>(r1, r4)
            r0.setLayoutParams(r2)
            com.appsamurai.storyly.util.ui.m r0 = r7.getStorylyIconBorder()
            com.appsamurai.storyly.storylylist.j r1 = r7.b
            com.appsamurai.storyly.storylylist.b r1 = r1.d
            com.appsamurai.storyly.StoryGroupAnimation r2 = r1.f61o
            com.appsamurai.storyly.StoryGroupAnimation r4 = com.appsamurai.storyly.StoryGroupAnimation.Disabled
            if (r2 == r4) goto L95
            float r2 = r8.a
            float r8 = r8.b
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 != 0) goto L95
            float r2 = r2 * r3
            int r8 = (int) r2
            int r1 = r1.e
            if (r8 != r1) goto L95
            r8 = 0
            goto L96
        L95:
            r8 = 1
        L96:
            r0.setRect$storyly_release(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylylist.c.a(com.appsamurai.storyly.storylylist.n):void");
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

    @Override // com.appsamurai.storyly.storylylist.o, com.appsamurai.storyly.config.styling.group.StoryGroupView
    public final void populateView(StoryGroup storyGroup) {
        j0 j0Var;
        RequestOptions requestOptionsIsEnabledMessageCompanion;
        j0 j0Var2;
        n nVarA = this.b.d.a(getStorylyGroupItem());
        if (!Intrinsics.areEqual(nVarA, this.n)) {
            this.n = nVarA;
            a(nVarA);
        }
        Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(new RequestManager.ClearTarget(getStorylyIcon()));
        if (storyGroup == null) {
            this.f.e.setText("");
            getStorylyIconBorder().setBorderColor$storyly_release(CollectionsKt.listOf((Object[]) new Integer[]{0, 0}));
            this.f.d.setVisibility(4);
            getBadgeView().a();
            return;
        }
        getStorylyIconBorder().setTheme(this.b.d.f61o);
        this.f.e.setText(storyGroup.getTitle());
        if (this.e > 0) {
            Transformation[] transformationArr = new Transformation[2];
            i0 storylyGroupItem = getStorylyGroupItem();
            transformationArr[0] = new com.appsamurai.storyly.util.ui.h((storylyGroupItem == null || (j0Var2 = storylyGroupItem.k) == null) ? null : j0Var2.d);
            transformationArr[1] = new RoundedCorners(this.e);
            requestOptionsIsEnabledMessageCompanion = RequestOptions.IsEnabledMessageCompanion(new MultiTransformation(transformationArr));
        } else {
            Transformation[] transformationArr2 = new Transformation[1];
            i0 storylyGroupItem2 = getStorylyGroupItem();
            transformationArr2[0] = new com.appsamurai.storyly.util.ui.h((storylyGroupItem2 == null || (j0Var = storylyGroupItem2.k) == null) ? null : j0Var.d);
            requestOptionsIsEnabledMessageCompanion = RequestOptions.IsEnabledMessageCompanion(new MultiTransformation(transformationArr2));
        }
        Intrinsics.checkNotNullExpressionValue(requestOptionsIsEnabledMessageCompanion, "");
        RequestBuilder<Drawable> requestBuilderIsEnabledMessageCompanion = Glide.ColorUtils(getContext().getApplicationContext()).IsEnabledMessageCompanion(getIconPath()).IsEnabledMessageCompanion(requestOptionsIsEnabledMessageCompanion);
        e eVar = new e(storyGroup);
        requestBuilderIsEnabledMessageCompanion.IsEnabledMessage = null;
        requestBuilderIsEnabledMessageCompanion.IsEnabledMessage(eVar).ColorUtils(getStorylyIcon());
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final boolean a(ExoPlayer exoPlayer) {
        String str;
        i0 storylyGroupItem = getStorylyGroupItem();
        if (storylyGroupItem == null || (str = storylyGroupItem.d) == null) {
            return false;
        }
        getStoryGroupVideoView().a(exoPlayer, str);
        return true;
    }

    @Override // com.appsamurai.storyly.storylylist.o
    public final void a(VideoSize videoSize) {
        j0 j0Var;
        s storyGroupVideoView = getStoryGroupVideoView();
        i0 storylyGroupItem = getStorylyGroupItem();
        storyGroupVideoView.a(videoSize, (storylyGroupItem == null || (j0Var = storylyGroupItem.k) == null) ? null : j0Var.d);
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

    public static final class a extends Lambda implements Function0<STRCardView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ c b;

        @Override // kotlin.jvm.functions.Function0
        public final STRCardView invoke() {
            STRCardView sTRCardView = new STRCardView(this.a, null, 2, null);
            c cVar = this.b;
            sTRCardView.setCardElevation(0.0f);
            sTRCardView.setRadius(cVar.e);
            sTRCardView.setCardBackgroundColor(cVar.getSettings().d.i);
            return sTRCardView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, c cVar) {
            super(0);
            this.a = context;
            this.b = cVar;
        }
    }

    public static final class b extends Lambda implements Function0<u> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ c b;

        @Override // kotlin.jvm.functions.Function0
        public final u invoke() {
            return new u(this.a, this.b.getSettings());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, c cVar) {
            super(0);
            this.a = context;
            this.b = cVar;
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.c$c, reason: collision with other inner class name */
    public static final class C0163c extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return new FrameLayout(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0163c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            return new AppCompatImageView(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class f extends Lambda implements Function0<s> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final s invoke() {
            s sVar = new s(this.a);
            sVar.setVisibility(8);
            return sVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setScaleType(ImageView.ScaleType.MATRIX);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<com.appsamurai.storyly.util.ui.m> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ c b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.util.ui.m invoke() {
            com.appsamurai.storyly.util.ui.m mVar = new com.appsamurai.storyly.util.ui.m(this.a, this.b.getSettings().d.f61o == StoryGroupAnimation.Disabled);
            c cVar = this.b;
            mVar.set_borderDistance(Integer.valueOf(cVar.c));
            mVar.set_borderThickness(Integer.valueOf(cVar.d));
            mVar.set_borderRadius(Integer.valueOf(cVar.getSettings().d.e));
            return mVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, c cVar) {
            super(0);
            this.a = context;
            this.b = cVar;
        }
    }

    public final j getSettings() {
        return this.b;
    }
}
