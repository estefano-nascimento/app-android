package com.appsamurai.storyly.storylypresenter.storylyheader;

import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.util.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final /* synthetic */ KProperty<Object>[] j = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, "storylyGroupItem", "getStorylyGroupItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyGroupItem;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, "storylyCurrentIndex", "getStorylyCurrentIndex$storyly_release()Ljava/lang/Integer;", 0))};
    public final ViewGroup a;
    public final StorylyConfig b;
    public final ReadWriteProperty c;
    public Function2<? super Long, ? super Long, Unit> d;
    public Function0<Unit> e;
    public long f;
    public Long g;
    public final ReadWriteProperty h;
    public final List<c> i;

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
            this.a.i.clear();
            if (i0Var3 == null || i0Var3.f.size() - 1 < 0) {
                return;
            }
            int i = 0;
            do {
                i++;
                Function2<? super Long, ? super Long, Unit> function2 = null;
                c cVar = new c(new ContextThemeWrapper(this.a.a.getContext(), R.style.StorylyConfig), null, android.R.attr.progressBarStyleHorizontal, this.a.b);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f / i0Var3.f.size());
                layoutParams.setMargins(this.a.a.getResources().getDimensionPixelSize(R.dimen.st_progress_bar_gap_left_padding), this.a.a.getResources().getDimensionPixelSize(R.dimen.st_progress_bar_gap_top_padding), this.a.a.getResources().getDimensionPixelSize(R.dimen.st_progress_bar_gap_right_padding), this.a.a.getResources().getDimensionPixelSize(R.dimen.st_progress_bar_gap_bottom_padding));
                layoutParams.height = this.a.a.getResources().getDimensionPixelSize(R.dimen.st_progress_bar_height);
                cVar.setLayoutParams(layoutParams);
                Function0<Unit> function0 = this.a.e;
                if (function0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    function0 = null;
                }
                cVar.setOnTimeCompleted(function0);
                Function2<? super Long, ? super Long, Unit> function22 = this.a.d;
                if (function22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    function2 = function22;
                }
                cVar.setOnTimeUpdated(function2);
                this.a.i.add(cVar);
                this.a.a.addView(cVar);
            } while (i <= size);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyheader.b$b, reason: collision with other inner class name */
    public static final class C0195b extends ObservableProperty<Integer> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0195b(Object obj, b bVar) {
            super(null);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            c cVar;
            Intrinsics.checkNotNullParameter(kProperty, "");
            this.a.b();
            b bVar = this.a;
            Integer numA = bVar.a();
            if (numA != null) {
                int iIntValue = numA.intValue();
                int i = 0;
                for (Object obj : bVar.i) {
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    c cVar2 = (c) obj;
                    if (i < iIntValue) {
                        cVar2.a();
                    } else if (i == iIntValue) {
                        i0 i0Var = (i0) bVar.c.getValue(bVar, b.j[0]);
                        if ((i0Var == null ? null : i0Var.g) == StoryGroupType.Live) {
                            cVar2.a();
                        }
                    }
                    i++;
                }
            }
            b bVar2 = this.a;
            i0 i0Var2 = (i0) bVar2.c.getValue(bVar2, b.j[0]);
            if ((i0Var2 != null ? i0Var2.g : null) != StoryGroupType.Live) {
                b bVar3 = this.a;
                if (bVar3.f > 0 && (cVar = (c) f.a(bVar3.i, bVar3.a())) != null) {
                    b bVar4 = this.a;
                    cVar.a(bVar4.g, bVar4.f);
                }
                this.a.f = 0L;
            }
        }
    }

    public b(ViewGroup viewGroup, StorylyConfig storylyConfig) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        this.a = viewGroup;
        this.b = storylyConfig;
        Delegates delegates = Delegates.INSTANCE;
        this.c = new a(null, this);
        this.g = 0L;
        Delegates delegates2 = Delegates.INSTANCE;
        this.h = new C0195b(null, this);
        this.i = new ArrayList();
    }

    public final void a(i0 i0Var) {
        this.c.setValue(this, j[0], i0Var);
    }

    public final Integer a() {
        return (Integer) this.h.getValue(this, j[1]);
    }

    public final void a(Integer num) {
        if (num == null) {
            return;
        }
        c cVar = (c) f.a(this.i, a());
        Long lValueOf = cVar == null ? null : Long.valueOf(cVar.getCurrentPlayTime$storyly_release());
        if (lValueOf == null) {
            return;
        }
        this.f = lValueOf.longValue();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f / (this.i.size() + num.intValue()));
        layoutParams.setMargins(this.a.getResources().getDimensionPixelSize(R.dimen.st_progress_bar_gap_left_padding), this.a.getResources().getDimensionPixelSize(R.dimen.st_progress_bar_gap_top_padding), this.a.getResources().getDimensionPixelSize(R.dimen.st_progress_bar_gap_right_padding), this.a.getResources().getDimensionPixelSize(R.dimen.st_progress_bar_gap_bottom_padding));
        layoutParams.height = this.a.getResources().getDimensionPixelSize(R.dimen.st_progress_bar_height);
        int iIntValue = num.intValue();
        for (int i = 0; i < iIntValue; i++) {
            c cVar2 = new c(new ContextThemeWrapper(this.a.getContext(), R.style.StorylyConfig), null, android.R.attr.progressBarStyleHorizontal, this.b);
            Function0<Unit> function0 = this.e;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            cVar2.setOnTimeCompleted(function0);
            Function2<? super Long, ? super Long, Unit> function2 = this.d;
            if (function2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function2 = null;
            }
            cVar2.setOnTimeUpdated(function2);
            this.i.add(cVar2);
            this.a.addView(cVar2);
        }
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            ((c) it.next()).setLayoutParams(layoutParams);
        }
    }

    public final void b() {
        int i = 0;
        for (Object obj : this.i) {
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((c) obj).c();
            i++;
        }
    }

    public final void a(Function2<? super Long, ? super Long, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "");
        this.d = function2;
    }

    public final void a(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.e = function0;
    }
}
