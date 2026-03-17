package com.appsamurai.storyly.storylypresenter.storylyheader;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.ShareType;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.a0;
import com.appsamurai.storyly.data.b1;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.j0;
import com.appsamurai.storyly.data.m;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.databinding.l;
import com.appsamurai.storyly.storylypresenter.storylyheader.a;
import com.appsamurai.storyly.util.o;
import com.appsamurai.storyly.util.q;
import com.appsamurai.storyly.util.ui.STRCardView;
import com.appsamurai.storyly.util.ui.h;
import com.appsamurai.storyly.util.ui.n;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final /* synthetic */ KProperty<Object>[] n = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "storylyGroupItem", "getStorylyGroupItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyGroupItem;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "storylyCurrentIndex", "getStorylyCurrentIndex$storyly_release()Ljava/lang/Integer;", 0))};
    public final ViewGroup a;
    public final StorylyConfig b;
    public final com.appsamurai.storyly.localization.a c;
    public c d;
    public final int e;
    public final int f;
    public final int g;
    public final ReadWriteProperty h;
    public final ReadWriteProperty i;
    public Function0<Unit> j;
    public Function2<? super Long, ? super Long, Unit> k;
    public Function0<Unit> l;
    public Function0<Unit> m;

    public class c {
        public static final /* synthetic */ KProperty<Object>[] k = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(c.class, "storylyItem", "getStorylyItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyItem;", 0))};
        public final b a;
        public final Lazy b;
        public final Lazy c;
        public final Lazy d;
        public final Lazy e;
        public final Lazy f;
        public final Lazy g;
        public final ReadWriteProperty h;
        public Integer i;
        public final /* synthetic */ a j;

        public static final class b extends Lambda implements Function0<Drawable> {
            @Override // kotlin.jvm.functions.Function0
            public final Drawable invoke() {
                return AppCompatResources.ColorUtilsCompanion(c.this.a.a.getRoot().getContext(), R.drawable.st_close);
            }

            public b() {
                super(0);
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyheader.a$c$c, reason: collision with other inner class name */
        public static final class C0193c extends Lambda implements Function0<Drawable> {
            @Override // kotlin.jvm.functions.Function0
            public final Drawable invoke() {
                return AppCompatResources.ColorUtilsCompanion(c.this.a.a.getRoot().getContext(), R.drawable.st_share_icon);
            }

            public C0193c() {
                super(0);
            }
        }

        public static final class f extends ObservableProperty<m0> {
            public final /* synthetic */ c a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Object obj, c cVar, a aVar) {
                super(null);
                this.a = cVar;
                this.b = aVar;
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> kProperty, m0 m0Var, m0 m0Var2) {
                List<m0> list;
                Intrinsics.checkNotNullParameter(kProperty, "");
                c cVar = this.a;
                TextView textView = cVar.a.c;
                m0 m0VarJ = cVar.j();
                textView.setText(m0VarJ == null ? null : m0VarJ.b);
                com.appsamurai.storyly.localization.a aVar = this.b.c;
                int i = R.string.st_desc_story_index;
                Object[] objArr = new Object[2];
                Integer numI = this.a.i();
                objArr[0] = numI == null ? null : Integer.valueOf(numI.intValue() + 1);
                i0 i0VarC = this.b.c();
                objArr[1] = (i0VarC == null || (list = i0VarC.f) == null) ? null : Integer.valueOf(list.size());
                String strA = aVar.a(i, objArr);
                c cVar2 = this.a;
                RelativeLayout relativeLayout = cVar2.a.b;
                com.appsamurai.storyly.localization.a aVar2 = this.b.c;
                int i2 = R.string.st_desc_title_text;
                Object[] objArr2 = new Object[2];
                objArr2[0] = strA;
                m0 m0VarJ2 = cVar2.j();
                objArr2[1] = m0VarJ2 != null ? m0VarJ2.b : null;
                relativeLayout.setContentDescription(aVar2.a(i2, objArr2));
                n.a(this.a.a.b);
            }
        }

        public c(final a aVar, b bVar) {
            RequestOptions requestOptionsIsEnabledMessageCompanion;
            j0 j0VarF;
            j0 j0VarF2;
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(bVar, "");
            this.j = aVar;
            this.a = bVar;
            this.b = LazyKt.lazy(new C0192a(aVar));
            this.c = LazyKt.lazy(new g());
            this.d = LazyKt.lazy(new d());
            this.e = LazyKt.lazy(new e());
            this.f = LazyKt.lazy(new b());
            this.g = LazyKt.lazy(new C0193c());
            Delegates delegates = Delegates.INSTANCE;
            m mVarA = null;
            this.h = new f(null, this, aVar);
            RelativeLayout relativeLayoutC = bVar.c();
            relativeLayoutC.setImportantForAccessibility(1);
            n.a(relativeLayoutC, new com.appsamurai.storyly.util.ui.f());
            relativeLayoutC.setContentDescription("");
            bVar.e().setImportantForAccessibility(2);
            FrameLayout frameLayoutB = bVar.b();
            b1 storylyStyle = aVar.b.getStorylyStyle();
            Boolean boolB = storylyStyle == null ? null : storylyStyle.b();
            frameLayoutB.setVisibility(boolB == null ? aVar.b.getStoryStyling$storyly_release().getIsHeaderIconVisible() : boolB.booleanValue() ? 0 : 8);
            TextView textViewE = bVar.e();
            b1 storylyStyle2 = aVar.b.getStorylyStyle();
            Boolean boolD = storylyStyle2 == null ? null : storylyStyle2.d();
            textViewE.setVisibility(boolD == null ? aVar.b.getStory().isTitleVisible$storyly_release() : boolD.booleanValue() ? 0 : 8);
            ImageView imageViewA = bVar.a();
            b1 storylyStyle3 = aVar.b.getStorylyStyle();
            Boolean boolA = storylyStyle3 == null ? null : storylyStyle3.a();
            imageViewA.setVisibility(boolA == null ? aVar.b.getStory().isCloseButtonVisible$storyly_release() : boolA.booleanValue() ? 0 : 8);
            ImageView imageViewA2 = bVar.a();
            Drawable closeButtonIcon$storyly_release = aVar.b.getStory().getCloseButtonIcon$storyly_release();
            imageViewA2.setImageDrawable(closeButtonIcon$storyly_release == null ? b() : closeButtonIcon$storyly_release);
            bVar.e().setTextColor(aVar.b.getStoryStyling$storyly_release().getTitleColor());
            bVar.e().setTypeface(aVar.b.getStory().getTitleTypeface$storyly_release());
            g().e().setTextSize(aVar.b.getStory().getTitleTextSize$storyly_release().component1().intValue(), r1.component2().intValue());
            a().addView(h(), new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayoutD = d();
            STRCardView sTRCardViewA = a();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            int i = aVar.e + aVar.f;
            layoutParams.setMargins(i, i, i, i);
            Unit unit = Unit.INSTANCE;
            frameLayoutD.addView(sTRCardViewA, layoutParams);
            bVar.b().addView(d(), -1, -1);
            e().setBorderColor$storyly_release(aVar.b.getStoryStyling$storyly_release().getHeaderIconBorderColor$storyly_release());
            e().setAvatarBackgroundColor$storyly_release(0);
            bVar.a().setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylyheader.a$c$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.c.m660x8c27eba2(aVar, view);
                }
            });
            d().addView(e());
            View root = bVar.d().getRoot();
            b1 storylyStyle4 = aVar.b.getStorylyStyle();
            root.setBackground((storylyStyle4 == null || !Intrinsics.areEqual(storylyStyle4.c(), Boolean.FALSE)) ? AppCompatResources.ColorUtilsCompanion(bVar.getRoot().getContext(), R.drawable.st_header_gradient) : null);
            o();
            if (aVar.g > 0) {
                Transformation[] transformationArr = new Transformation[2];
                i0 i0VarC = aVar.c();
                if (i0VarC != null && (j0VarF2 = i0VarC.f()) != null) {
                    mVarA = j0VarF2.a();
                }
                transformationArr[0] = new h(mVarA);
                transformationArr[1] = new RoundedCorners(aVar.g);
                requestOptionsIsEnabledMessageCompanion = RequestOptions.IsEnabledMessageCompanion(new MultiTransformation(transformationArr));
            } else {
                Transformation[] transformationArr2 = new Transformation[1];
                i0 i0VarC2 = aVar.c();
                if (i0VarC2 != null && (j0VarF = i0VarC2.f()) != null) {
                    mVarA = j0VarF.a();
                }
                transformationArr2[0] = new h(mVarA);
                requestOptionsIsEnabledMessageCompanion = RequestOptions.IsEnabledMessageCompanion(new MultiTransformation(transformationArr2));
            }
            Intrinsics.checkNotNullExpressionValue(requestOptionsIsEnabledMessageCompanion, "");
            Glide.ColorUtils(bVar.getRoot().getContext().getApplicationContext()).IsEnabledMessageCompanion(f()).IsEnabledMessageCompanion(requestOptionsIsEnabledMessageCompanion).ColorUtils(h());
        }

        public static final void a(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "");
        }

        public static final void a(a aVar, View view) {
            Intrinsics.checkNotNullParameter(aVar, "");
            Function0<Unit> function0 = aVar.j;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
        }

        public static final void b(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "");
            cVar.a.a.getRoot().setVisibility(8);
        }

        public void a(long j) {
        }

        public void a(Integer num) {
        }

        public void b(long j) {
        }

        public final Drawable c() {
            return (Drawable) this.g.getValue();
        }

        public final FrameLayout d() {
            return (FrameLayout) this.d.getValue();
        }

        public final com.appsamurai.storyly.util.ui.m e() {
            return (com.appsamurai.storyly.util.ui.m) this.e.getValue();
        }

        public final String f() {
            i0 i0VarC = this.j.c();
            if (i0VarC == null) {
                return null;
            }
            return i0VarC.c;
        }

        public final ImageView h() {
            return (ImageView) this.c.getValue();
        }

        public m0 j() {
            return (m0) this.h.getValue(this, k[0]);
        }

        public void l() {
        }

        public void m() {
        }

        public void n() {
        }

        public final void o() {
            i0 i0VarC = this.j.c();
            boolean z = (i0VarC == null ? null : i0VarC.g) == StoryGroupType.Ad;
            i0 i0VarC2 = this.j.c();
            final a0 a0Var = i0VarC2 == null ? null : i0VarC2.f43o;
            if (z || a0Var != null) {
                this.a.d.setVisibility(0);
                this.a.e.setTypeface(this.j.b.getStory().getTitleTypeface$storyly_release());
            } else {
                this.a.d.setVisibility(8);
            }
            if (a0Var == null) {
                if (z) {
                    this.a.e.setText(this.j.c.a(R.string.sponsored_text, (2 & 2) != 0 ? new Object[0] : null));
                }
            } else {
                final a aVar = this.j;
                this.a.e.setText(a0Var.a);
                this.a.f.setVisibility(0);
                LinearLayout linearLayout = this.a.d;
                linearLayout.setBackground(com.appsamurai.storyly.util.ui.b.a(linearLayout, Color.parseColor("#33000000"), o.a(12), null, 0, 12));
                this.a.d.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylyheader.a$c$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        a.c.m661instrumented$0$o$V(aVar, a0Var, view);
                    }
                });
            }
        }

        public void k() {
            this.a.a.getRoot().animate().cancel();
            this.a.a.getRoot().animate().alpha(0.0f).setDuration(400L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylyheader.a$c$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    a.c.a(this.f$0);
                }
            }).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylyheader.a$c$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    a.c.b(this.f$0);
                }
            });
        }

        public void p() {
            this.a.a.getRoot().animate().cancel();
            this.a.a.getRoot().animate().alpha(1.0f).setDuration(400L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylyheader.a$c$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    a.c.c(this.f$0);
                }
            });
        }

        public static final void c(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "");
            cVar.a.a.getRoot().setVisibility(0);
        }

        public final STRCardView a() {
            return (STRCardView) this.b.getValue();
        }

        public void a(m0 m0Var) {
            this.h.setValue(this, k[0], m0Var);
        }

        public final Drawable b() {
            return (Drawable) this.f.getValue();
        }

        public static final void a(a aVar, a0 a0Var, View view) {
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(a0Var, "");
            Context context = aVar.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            new com.appsamurai.storyly.storylypresenter.sponsored.a(context, aVar.b, a0Var).show();
        }

        public void a(Long l) {
            p();
        }

        public Integer i() {
            return this.i;
        }

        public final b g() {
            return this.a;
        }

        public void b(Integer num) {
            this.i = num;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$o$--V, reason: not valid java name */
        public static /* synthetic */ void m661instrumented$0$o$V(a aVar, a0 a0Var, View view) {
            Callback.onClick_enter(view);
            try {
                a(aVar, a0Var, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$new$-Lcom-appsamurai-storyly-storylypresenter-storylyheader-a-Lcom-appsamurai-storyly-storylypresenter-storylyheader-a$b--V, reason: not valid java name */
        public static /* synthetic */ void m660x8c27eba2(a aVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(aVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyheader.a$c$a, reason: collision with other inner class name */
        public static final class C0192a extends Lambda implements Function0<STRCardView> {
            public final /* synthetic */ a b;

            @Override // kotlin.jvm.functions.Function0
            public final STRCardView invoke() {
                Context context = c.this.a.a.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                STRCardView sTRCardView = new STRCardView(context, null, 2, null);
                a aVar = this.b;
                sTRCardView.setCardElevation(0.0f);
                sTRCardView.setRadius(aVar.g);
                sTRCardView.setCardBackgroundColor(0);
                return sTRCardView;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0192a(a aVar) {
                super(0);
                this.b = aVar;
            }
        }

        public static final class d extends Lambda implements Function0<FrameLayout> {
            @Override // kotlin.jvm.functions.Function0
            public final FrameLayout invoke() {
                return new FrameLayout(c.this.a.a.getRoot().getContext());
            }

            public d() {
                super(0);
            }
        }

        public static final class e extends Lambda implements Function0<com.appsamurai.storyly.util.ui.m> {
            @Override // kotlin.jvm.functions.Function0
            public final com.appsamurai.storyly.util.ui.m invoke() {
                Context context = c.this.a.a.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                return new com.appsamurai.storyly.util.ui.m(context, true);
            }

            public e() {
                super(0);
            }
        }

        public static final class g extends Lambda implements Function0<ImageView> {
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                ImageView imageView = new ImageView(c.this.a.a.getRoot().getContext());
                imageView.setScaleType(ImageView.ScaleType.MATRIX);
                return imageView;
            }

            public g() {
                super(0);
            }
        }
    }

    public final class d extends c {
        public static final /* synthetic */ KProperty<Object>[] p = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(d.class, "storylyItem", "getStorylyItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyItem;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d.class, "storylyCurrentIndex", "getStorylyCurrentIndex$storyly_release()Ljava/lang/Integer;", 0))};
        public final l l;
        public final Lazy m;
        public final ReadWriteProperty n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final ReadWriteProperty f78o;

        public static final class b extends ObservableProperty<m0> {
            public final /* synthetic */ d a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Object obj, d dVar, a aVar) {
                super(null);
                this.a = dVar;
                this.b = aVar;
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> kProperty, m0 m0Var, m0 m0Var2) {
                Intrinsics.checkNotNullParameter(kProperty, "");
                d dVar = this.a;
                dVar.h.setValue(dVar, c.k[0], dVar.j());
                d dVar2 = this.a;
                dVar2.l.f.setVisibility(a.a(this.b, dVar2.j()) ? 0 : 8);
            }
        }

        public static final class c extends ObservableProperty<Integer> {
            public final /* synthetic */ d a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Object obj, d dVar, a aVar) {
                super(null);
                this.a = dVar;
                this.b = aVar;
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
                List<m0> list;
                Intrinsics.checkNotNullParameter(kProperty, "");
                d dVar = this.a;
                dVar.i = dVar.i();
                com.appsamurai.storyly.storylypresenter.storylyheader.b bVarQ = this.a.q();
                bVarQ.h.setValue(bVarQ, com.appsamurai.storyly.storylypresenter.storylyheader.b.j[1], this.a.i());
                com.appsamurai.storyly.localization.a aVar = this.b.c;
                int i = R.string.st_desc_story_index;
                Object[] objArr = new Object[2];
                Integer numI = this.a.i();
                Integer numValueOf = null;
                objArr[0] = numI == null ? null : Integer.valueOf(numI.intValue() + 1);
                i0 i0VarC = this.b.c();
                if (i0VarC != null && (list = i0VarC.f) != null) {
                    numValueOf = Integer.valueOf(list.size());
                }
                objArr[1] = numValueOf;
                this.a.l.c.setContentDescription(aVar.a(i, objArr));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(final a aVar, l lVar) {
            super(aVar, new b(lVar));
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(lVar, "");
            this.l = lVar;
            this.m = LazyKt.lazy(new C0194a(aVar));
            Delegates delegates = Delegates.INSTANCE;
            this.n = new b(null, this, aVar);
            Delegates delegates2 = Delegates.INSTANCE;
            this.f78o = new c(null, this, aVar);
            q().a(aVar.a());
            q().a(aVar.b());
            q().a(aVar.c());
            lVar.b.setContentDescription(aVar.c.a(R.string.st_desc_story_close, (2 & 2) != 0 ? new Object[0] : null));
            lVar.f.setContentDescription(aVar.c.a(R.string.st_desc_story_share, (2 & 2) != 0 ? new Object[0] : null));
            ImageView imageView = lVar.f;
            Drawable shareButtonIcon$storyly_release = aVar.b.getStory().getShareButtonIcon$storyly_release();
            imageView.setImageDrawable(shareButtonIcon$storyly_release == null ? c() : shareButtonIcon$storyly_release);
            lVar.f.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylyheader.a$d$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.d.m662x119de4d6(aVar, view);
                }
            });
        }

        public static final void b(a aVar, View view) {
            Intrinsics.checkNotNullParameter(aVar, "");
            Function0<Unit> function0 = aVar.m;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void a(m0 m0Var) {
            this.n.setValue(this, p[0], m0Var);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final Integer i() {
            return (Integer) this.f78o.getValue(this, p[1]);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final m0 j() {
            return (m0) this.n.getValue(this, p[0]);
        }

        public final com.appsamurai.storyly.storylypresenter.storylyheader.b q() {
            return (com.appsamurai.storyly.storylypresenter.storylyheader.b) this.m.getValue();
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void a(Integer num) {
            q().a(num);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void b(Integer num) {
            this.f78o.setValue(this, p[1], num);
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyheader.a$d$a, reason: collision with other inner class name */
        public static final class C0194a extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.storylyheader.b> {
            public final /* synthetic */ a b;

            @Override // kotlin.jvm.functions.Function0
            public final com.appsamurai.storyly.storylypresenter.storylyheader.b invoke() {
                LinearLayout linearLayout = d.this.l.c;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "");
                return new com.appsamurai.storyly.storylypresenter.storylyheader.b(linearLayout, this.b.b);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0194a(a aVar) {
                super(0);
                this.b = aVar;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$new$-Lcom-appsamurai-storyly-storylypresenter-storylyheader-a-Lcom-appsamurai-storyly-databinding-l--V, reason: not valid java name */
        public static /* synthetic */ void m662x119de4d6(a aVar, View view) {
            Callback.onClick_enter(view);
            try {
                b(aVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public static final class f extends ObservableProperty<i0> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Object obj, a aVar) {
            super(null);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, i0 i0Var, i0 i0Var2) {
            c c0190a;
            Intrinsics.checkNotNullParameter(kProperty, "");
            i0 i0Var3 = i0Var2;
            if (i0Var3 != null) {
                this.a.a.setVisibility(8);
                this.a.a.removeAllViews();
                a aVar = this.a;
                if (e.$EnumSwitchMapping$0[i0Var3.g.ordinal()] == 1) {
                    l lVarA = l.a(LayoutInflater.from(aVar.a.getContext()));
                    Intrinsics.checkNotNullExpressionValue(lVarA, "");
                    c0190a = new d(aVar, lVarA);
                } else {
                    l lVarA2 = l.a(LayoutInflater.from(aVar.a.getContext()));
                    Intrinsics.checkNotNullExpressionValue(lVarA2, "");
                    c0190a = new C0190a(aVar, lVarA2);
                }
                aVar.d = c0190a;
                a aVar2 = this.a;
                ViewGroup viewGroup = aVar2.a;
                c cVar = aVar2.d;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    cVar = null;
                }
                viewGroup.addView(cVar.a.a.getRoot());
                this.a.a.setVisibility(0);
            }
        }
    }

    public static final class g extends ObservableProperty<Integer> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Object obj, a aVar) {
            super(null);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            List<m0> list;
            Intrinsics.checkNotNullParameter(kProperty, "");
            Integer num3 = num2;
            if (num3 != null) {
                c cVar = this.a.d;
                m0 m0Var = null;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    cVar = null;
                }
                a aVar = this.a;
                cVar.b((Integer) aVar.i.getValue(aVar, a.n[1]));
                c cVar2 = this.a.d;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    cVar2 = null;
                }
                i0 i0VarC = this.a.c();
                if (i0VarC != null && (list = i0VarC.f) != null) {
                    m0Var = list.get(num3.intValue());
                }
                cVar2.a(m0Var);
            }
        }
    }

    public a(ViewGroup viewGroup, StorylyConfig storylyConfig, com.appsamurai.storyly.localization.a aVar) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = viewGroup;
        this.b = storylyConfig;
        this.c = aVar;
        this.e = viewGroup.getResources().getDimensionPixelSize(R.dimen.st_story_group_icon_distance_to_border);
        this.f = viewGroup.getResources().getDimensionPixelSize(R.dimen.st_story_group_icon_border_thickness);
        this.g = (int) Math.max(o.a((Number) 40) - (r3 + r2), 0.0f);
        Delegates delegates = Delegates.INSTANCE;
        this.h = new f(null, this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.i = new g(null, this);
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyheader.a$a, reason: collision with other inner class name */
    public final class C0190a extends c {
        public static final /* synthetic */ KProperty<Object>[] p = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(C0190a.class, "storylyItem", "getStorylyItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyItem;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(C0190a.class, "storylyCurrentIndex", "getStorylyCurrentIndex$storyly_release()Ljava/lang/Integer;", 0))};
        public final l l;
        public final Lazy m;
        public final ReadWriteProperty n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final ReadWriteProperty f77o;

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyheader.a$a$b */
        public static final class b extends ObservableProperty<m0> {
            public final /* synthetic */ C0190a a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Object obj, C0190a c0190a, a aVar) {
                super(null);
                this.a = c0190a;
                this.b = aVar;
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> kProperty, m0 m0Var, m0 m0Var2) {
                Intrinsics.checkNotNullParameter(kProperty, "");
                C0190a c0190a = this.a;
                c0190a.h.setValue(c0190a, c.k[0], c0190a.j());
                C0190a c0190a2 = this.a;
                c0190a2.l.f.setVisibility(a.a(this.b, c0190a2.j()) ? 0 : 8);
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyheader.a$a$c */
        public static final class c extends ObservableProperty<Integer> {
            public final /* synthetic */ C0190a a;
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Object obj, C0190a c0190a, a aVar) {
                super(null);
                this.a = c0190a;
                this.b = aVar;
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
                List<m0> list;
                Intrinsics.checkNotNullParameter(kProperty, "");
                C0190a c0190a = this.a;
                c0190a.i = c0190a.i();
                com.appsamurai.storyly.storylypresenter.storylyheader.b bVarQ = this.a.q();
                bVarQ.h.setValue(bVarQ, com.appsamurai.storyly.storylypresenter.storylyheader.b.j[1], this.a.i());
                com.appsamurai.storyly.localization.a aVar = this.b.c;
                int i = R.string.st_desc_story_index;
                Object[] objArr = new Object[2];
                Integer numI = this.a.i();
                Integer numValueOf = null;
                objArr[0] = numI == null ? null : Integer.valueOf(numI.intValue() + 1);
                i0 i0VarC = this.b.c();
                if (i0VarC != null && (list = i0VarC.f) != null) {
                    numValueOf = Integer.valueOf(list.size());
                }
                objArr[1] = numValueOf;
                this.a.l.c.setContentDescription(aVar.a(i, objArr));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0190a(final a aVar, l lVar) {
            super(aVar, new b(lVar));
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(lVar, "");
            this.l = lVar;
            this.m = LazyKt.lazy(new C0191a(aVar));
            Delegates delegates = Delegates.INSTANCE;
            this.n = new b(null, this, aVar);
            Delegates delegates2 = Delegates.INSTANCE;
            this.f77o = new c(null, this, aVar);
            q().a(aVar.a());
            q().a(aVar.b());
            q().a(aVar.c());
            lVar.b.setContentDescription(aVar.c.a(R.string.st_desc_story_close, (2 & 2) != 0 ? new Object[0] : null));
            lVar.f.setContentDescription(aVar.c.a(R.string.st_desc_story_share, (2 & 2) != 0 ? new Object[0] : null));
            ImageView imageView = lVar.f;
            Drawable shareButtonIcon$storyly_release = aVar.b.getStory().getShareButtonIcon$storyly_release();
            imageView.setImageDrawable(shareButtonIcon$storyly_release == null ? c() : shareButtonIcon$storyly_release);
            lVar.f.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylyheader.a$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.C0190a.m657x119de4d6(aVar, view);
                }
            });
        }

        public static final void b(a aVar, View view) {
            Intrinsics.checkNotNullParameter(aVar, "");
            Function0<Unit> function0 = aVar.m;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void a(Long l) {
            p();
            com.appsamurai.storyly.storylypresenter.storylyheader.b bVarQ = q();
            Integer numA = bVarQ.a();
            if (numA != null) {
                int iIntValue = numA.intValue();
                bVarQ.g = l;
                com.appsamurai.storyly.storylypresenter.storylyheader.c cVar = bVarQ.i.get(iIntValue);
                int i = com.appsamurai.storyly.storylypresenter.storylyheader.c.j;
                cVar.a(l, 0L);
            }
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final Integer i() {
            return (Integer) this.f77o.getValue(this, p[1]);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final m0 j() {
            return (m0) this.n.getValue(this, p[0]);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void l() {
            com.appsamurai.storyly.storylypresenter.storylyheader.b bVarQ = q();
            Integer numA = bVarQ.a();
            if (numA != null) {
                com.appsamurai.storyly.storylypresenter.storylyheader.c cVar = bVarQ.i.get(numA.intValue());
                ObjectAnimator objectAnimator = cVar.e;
                if (objectAnimator != null) {
                    cVar.g = objectAnimator.getCurrentPlayTime();
                    objectAnimator.cancel();
                }
                q qVar = cVar.d;
                if (qVar != null) {
                    qVar.c();
                }
                cVar.i = true;
            }
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void m() {
            q().b();
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void n() {
            ObjectAnimator objectAnimator;
            com.appsamurai.storyly.storylypresenter.storylyheader.b bVarQ = q();
            Integer numA = bVarQ.a();
            if (numA != null) {
                com.appsamurai.storyly.storylypresenter.storylyheader.c cVar = bVarQ.i.get(numA.intValue());
                if (cVar.i && (objectAnimator = cVar.e) != null) {
                    objectAnimator.start();
                    objectAnimator.setCurrentPlayTime(cVar.g);
                    cVar.g = 0L;
                    cVar.i = false;
                }
                q qVar = cVar.d;
                if (qVar != null) {
                    qVar.d();
                }
            }
        }

        public final com.appsamurai.storyly.storylypresenter.storylyheader.b q() {
            return (com.appsamurai.storyly.storylypresenter.storylyheader.b) this.m.getValue();
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void b(Integer num) {
            this.f77o.setValue(this, p[1], num);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void b(long j) {
            com.appsamurai.storyly.storylypresenter.storylyheader.b bVarQ = q();
            Integer numA = bVarQ.a();
            if (numA != null) {
                com.appsamurai.storyly.storylypresenter.storylyheader.c cVar = bVarQ.i.get(numA.intValue());
                cVar.c();
                cVar.a(cVar.f, j);
            }
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void a(m0 m0Var) {
            this.n.setValue(this, p[0], m0Var);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void a(Integer num) {
            q().a(num);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyheader.a.c
        public final void a(long j) {
            com.appsamurai.storyly.storylypresenter.storylyheader.b bVarQ = q();
            Integer numA = bVarQ.a();
            if (numA != null) {
                com.appsamurai.storyly.storylypresenter.storylyheader.c cVar = bVarQ.i.get(numA.intValue());
                Long l = cVar.f;
                if (l != null) {
                    long jLongValue = l.longValue();
                    cVar.c();
                    long currentPlayTime$storyly_release = cVar.getCurrentPlayTime$storyly_release() + j;
                    if (currentPlayTime$storyly_release > jLongValue) {
                        cVar.a(Long.valueOf(jLongValue), jLongValue);
                    } else if (currentPlayTime$storyly_release < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        cVar.a(Long.valueOf(jLongValue), 0L);
                    } else {
                        cVar.a(Long.valueOf(jLongValue), currentPlayTime$storyly_release);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyheader.a$a$a, reason: collision with other inner class name */
        public static final class C0191a extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.storylyheader.b> {
            public final /* synthetic */ a b;

            @Override // kotlin.jvm.functions.Function0
            public final com.appsamurai.storyly.storylypresenter.storylyheader.b invoke() {
                LinearLayout linearLayout = C0190a.this.l.c;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "");
                return new com.appsamurai.storyly.storylypresenter.storylyheader.b(linearLayout, this.b.b);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0191a(a aVar) {
                super(0);
                this.b = aVar;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$new$-Lcom-appsamurai-storyly-storylypresenter-storylyheader-a-Lcom-appsamurai-storyly-databinding-l--V, reason: not valid java name */
        public static /* synthetic */ void m657x119de4d6(a aVar, View view) {
            Callback.onClick_enter(view);
            try {
                b(aVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public final Function2<Long, Long, Unit> b() {
        Function2 function2 = this.k;
        if (function2 != null) {
            return function2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final i0 c() {
        return (i0) this.h.getValue(this, n[0]);
    }

    public static final boolean a(a aVar, m0 m0Var) {
        if ((m0Var == null ? null : m0Var.h) == ShareType.Disabled) {
            return false;
        }
        if ((m0Var != null ? m0Var.h : null) == null) {
            return false;
        }
        if (m0Var.h != ShareType.Link) {
            StoryType storyType = StoryType.LongVideo;
            StoryType storyType2 = StoryType.Live;
            if (CollectionsKt.listOf((Object[]) new StoryType[]{StoryType.Video, storyType, storyType2}).contains(m0Var.j) && (CollectionsKt.listOf((Object[]) new StoryType[]{storyType, storyType2}).contains(m0Var.j) || aVar.b.getShare().getFacebookAppID$storyly_release() == null)) {
                return false;
            }
        }
        return true;
    }

    public static final class b implements ViewBinding {
        public final ViewBinding a;
        public final RelativeLayout b;
        public final TextView c;
        public final LinearLayout d;
        public final TextView e;
        public final AppCompatImageView f;
        public final FrameLayout g;
        public final ImageView h;

        public b(ViewBinding viewBinding, RelativeLayout relativeLayout, TextView textView, LinearLayout linearLayout, TextView textView2, AppCompatImageView appCompatImageView, FrameLayout frameLayout, ImageView imageView) {
            Intrinsics.checkNotNullParameter(viewBinding, "");
            Intrinsics.checkNotNullParameter(relativeLayout, "");
            Intrinsics.checkNotNullParameter(textView, "");
            Intrinsics.checkNotNullParameter(linearLayout, "");
            Intrinsics.checkNotNullParameter(textView2, "");
            Intrinsics.checkNotNullParameter(appCompatImageView, "");
            Intrinsics.checkNotNullParameter(frameLayout, "");
            Intrinsics.checkNotNullParameter(imageView, "");
            this.a = viewBinding;
            this.b = relativeLayout;
            this.c = textView;
            this.d = linearLayout;
            this.e = textView2;
            this.f = appCompatImageView;
            this.g = frameLayout;
            this.h = imageView;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public b(l lVar) {
            Intrinsics.checkNotNullParameter(lVar, "");
            RelativeLayout relativeLayout = lVar.e;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
            TextView textView = lVar.j;
            Intrinsics.checkNotNullExpressionValue(textView, "");
            LinearLayout linearLayout = lVar.h;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            TextView textView2 = lVar.i;
            Intrinsics.checkNotNullExpressionValue(textView2, "");
            AppCompatImageView appCompatImageView = lVar.g;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            FrameLayout frameLayout = lVar.d;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            ImageView imageView = lVar.b;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            this(lVar, relativeLayout, textView, linearLayout, textView2, appCompatImageView, frameLayout, imageView);
        }

        @Override // androidx.viewbinding.ViewBinding
        public final View getRoot() {
            return this.a.getRoot();
        }

        public final TextView e() {
            return this.c;
        }

        public final ViewBinding d() {
            return this.a;
        }

        public final RelativeLayout c() {
            return this.b;
        }

        public final FrameLayout b() {
            return this.g;
        }

        public final ImageView a() {
            return this.h;
        }
    }

    public final Function0<Unit> a() {
        Function0<Unit> function0 = this.l;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final /* synthetic */ class e {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StoryGroupType.values().length];
            iArr[StoryGroupType.Live.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
