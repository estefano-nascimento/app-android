package com.appsamurai.storyly.storylypresenter.storylycenter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.databinding.o;
import com.appsamurai.storyly.util.m;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final /* synthetic */ KProperty<Object>[] f = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "storylyItem", "getStorylyItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyItem;", 0))};
    public final ViewGroup a;
    public final com.appsamurai.storyly.localization.a b;
    public C0186a c;
    public Handler d;
    public final ReadWriteProperty e;

    public static final class d extends ObservableProperty<m0> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, a aVar) {
            super(null);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, m0 m0Var, m0 m0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            m0 m0Var3 = m0Var2;
            this.a.a.setVisibility(8);
            if (m0Var3 != null) {
                this.a.a.removeAllViews();
                a aVar = this.a;
                m0 m0Var4 = (m0) aVar.e.getValue(aVar, a.f[0]);
                b bVar = null;
                StoryType storyType = m0Var4 == null ? null : m0Var4.j;
                if (storyType != null && c.$EnumSwitchMapping$0[storyType.ordinal()] == 1) {
                    Context context = aVar.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    View viewInflate = LayoutInflater.from(aVar.a.getContext()).inflate(R.layout.st_long_video_center_view, (ViewGroup) null, false);
                    int i = R.id.st_seek_backward_text;
                    TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (textView != null) {
                        i = R.id.st_seek_forward_text;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (textView2 != null) {
                            o oVar = new o((RelativeLayout) viewInflate, textView, textView2);
                            Intrinsics.checkNotNullExpressionValue(oVar, "");
                            bVar = new b(aVar, context, oVar);
                        }
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
                }
                if (bVar != null) {
                    aVar.c = bVar;
                    a aVar2 = this.a;
                    C0186a c0186a = aVar2.c;
                    if (c0186a != null) {
                        aVar2.a.addView(c0186a.a);
                    }
                }
            }
        }
    }

    public a(ViewGroup viewGroup, com.appsamurai.storyly.localization.a aVar) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = viewGroup;
        this.b = aVar;
        this.d = new Handler(Looper.getMainLooper());
        Delegates delegates = Delegates.INSTANCE;
        this.e = new d(null, this);
    }

    public static final void c(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        aVar.a();
    }

    public final void a() {
        this.a.animate().cancel();
        this.a.animate().alpha(0.0f).setDuration(400L).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylycenter.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                a.a(this.f$0);
            }
        });
    }

    public final void b() {
        this.d.removeCallbacksAndMessages(null);
        this.a.animate().cancel();
        this.a.setAlpha(0.0f);
        this.a.setVisibility(0);
        this.a.animate().alpha(1.0f).setDuration(400L).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylycenter.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                a.b(this.f$0);
            }
        });
    }

    public final class b extends C0186a {
        public final o b;
        public int c;
        public Boolean d;
        public final /* synthetic */ a e;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(a aVar, Context context, o oVar) {
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(oVar, "");
            this.e = aVar;
            RelativeLayout relativeLayoutA = oVar.a();
            Intrinsics.checkNotNullExpressionValue(relativeLayoutA, "");
            super(relativeLayoutA);
            this.b = oVar;
            Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(context, R.drawable.st_video_fast_forward_right);
            Drawable drawableColorUtilsCompanion2 = AppCompatResources.ColorUtilsCompanion(context, R.drawable.st_video_fast_forward_left);
            TextView textView = oVar.c;
            RelativeLayout relativeLayoutA2 = oVar.a();
            Intrinsics.checkNotNullExpressionValue(relativeLayoutA2, "");
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, m.a(relativeLayoutA2) ? drawableColorUtilsCompanion : drawableColorUtilsCompanion2, (Drawable) null, (Drawable) null);
            TextView textView2 = oVar.b;
            RelativeLayout relativeLayoutA3 = oVar.a();
            Intrinsics.checkNotNullExpressionValue(relativeLayoutA3, "");
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, m.a(relativeLayoutA3) ? drawableColorUtilsCompanion2 : drawableColorUtilsCompanion, (Drawable) null, (Drawable) null);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylycenter.a.C0186a
        public final void a(long j) {
            boolean z = j <= 0;
            Boolean bool = this.d;
            if (bool == null) {
                a aVar = this.e;
                this.c = 10;
            } else if (bool.booleanValue() == z) {
                this.c += 10;
            } else {
                this.c = 10;
            }
            this.d = Boolean.valueOf(z);
            if (j <= 0) {
                this.b.b.setVisibility(0);
                this.b.c.setVisibility(8);
            } else {
                this.b.b.setVisibility(8);
                this.b.c.setVisibility(0);
            }
            if (j <= 0) {
                this.b.b.setText(this.e.b.a(R.string.st_video_backward_forward_info, Integer.valueOf(this.c)));
            } else {
                this.b.c.setText(this.e.b.a(R.string.st_video_backward_forward_info, Integer.valueOf(this.c)));
            }
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylycenter.a.C0186a
        public final void a() {
            this.c = 0;
            this.d = null;
        }
    }

    public static final void a(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        aVar.a.setVisibility(8);
        C0186a c0186a = aVar.c;
        if (c0186a != null) {
            c0186a.a();
        }
    }

    public static final void b(final a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        aVar.d.removeCallbacksAndMessages(null);
        aVar.d.postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylycenter.a$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                a.c(this.f$0);
            }
        }, 1200L);
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylycenter.a$a, reason: collision with other inner class name */
    public static class C0186a {
        public final ViewGroup a;

        public C0186a(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "");
            this.a = viewGroup;
        }

        public void a(long j) {
            throw null;
        }

        public void a() {
            throw null;
        }
    }

    public final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StoryType.values().length];
            iArr[StoryType.LongVideo.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
