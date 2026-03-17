package com.appsamurai.storyly.verticalfeed.group.footer;

import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.util.f;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public static final /* synthetic */ KProperty<Object>[] h = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, "storylyGroupItem", "getStorylyGroupItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyGroupItem;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, "storylyCurrentIndex", "getStorylyCurrentIndex$storyly_release()Ljava/lang/Integer;", 0))};
    public final ViewGroup a;
    public final StorylyVerticalFeedConfig b;
    public long c;
    public Long d;
    public final List<c> e;
    public final ReadWriteProperty f;
    public final ReadWriteProperty g;

    public static final class a extends ObservableProperty<i0> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, b bVar) {
            super(null);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, i0 i0Var, i0 i0Var2) {
            int size;
            Intrinsics.checkNotNullParameter(kProperty, "");
            i0 i0Var3 = i0Var2;
            this.a.a.removeAllViews();
            this.a.e.clear();
            if (i0Var3 == null || i0Var3.f.size() - 1 < 0) {
                return;
            }
            int i = 0;
            do {
                i++;
                c cVar = new c(new ContextThemeWrapper(this.a.a.getContext(), R.style.StorylyConfig), null, android.R.attr.progressBarStyleHorizontal, this.a.b);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f / i0Var3.f.size());
                layoutParams.setMargins(this.a.a.getResources().getDimensionPixelSize(R.dimen.reels_progress_bar_gap_left_padding), this.a.a.getResources().getDimensionPixelSize(R.dimen.reels_progress_bar_gap_top_padding), this.a.a.getResources().getDimensionPixelSize(R.dimen.reels_progress_bar_gap_right_padding), this.a.a.getResources().getDimensionPixelSize(R.dimen.reels_progress_bar_gap_bottom_padding));
                layoutParams.height = this.a.a.getResources().getDimensionPixelSize(R.dimen.reels_progress_bar_height);
                cVar.setLayoutParams(layoutParams);
                this.a.e.add(cVar);
                this.a.a.addView(cVar);
            } while (i <= size);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.group.footer.b$b, reason: collision with other inner class name */
    public static final class C0212b extends ObservableProperty<Integer> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0212b(Object obj, b bVar) {
            super(null);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            c cVar;
            Intrinsics.checkNotNullParameter(kProperty, "");
            int i = 0;
            for (Object obj : this.a.e) {
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((c) obj).b();
                i++;
            }
            b bVar = this.a;
            Integer numA = bVar.a();
            if (numA != null) {
                int iIntValue = numA.intValue();
                int i2 = 0;
                for (Object obj2 : bVar.e) {
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    c cVar2 = (c) obj2;
                    if (i2 <= iIntValue) {
                        cVar2.setProgress(cVar2.getMax());
                    }
                    i2++;
                }
            }
            b bVar2 = this.a;
            i0 i0Var = (i0) bVar2.f.getValue(bVar2, b.h[0]);
            if ((i0Var == null ? null : i0Var.g) != StoryGroupType.Live) {
                b bVar3 = this.a;
                if (bVar3.c > 0 && (cVar = (c) f.a(bVar3.e, bVar3.a())) != null) {
                    Long l = this.a.d;
                    cVar.setProgress(cVar.getMax());
                }
                this.a.c = 0L;
            }
        }
    }

    public b(ViewGroup viewGroup, StorylyVerticalFeedConfig storylyVerticalFeedConfig) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        this.a = viewGroup;
        this.b = storylyVerticalFeedConfig;
        this.d = 0L;
        this.e = new ArrayList();
        Delegates delegates = Delegates.INSTANCE;
        this.f = new a(null, this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.g = new C0212b(null, this);
    }

    public final Integer a() {
        return (Integer) this.g.getValue(this, h[1]);
    }
}
