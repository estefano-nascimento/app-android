package com.appsamurai.storyly.storylylist;

import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.StoryGroupSize;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.b1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public class m {
    public final StorylyConfig a;
    public final b1 b;
    public final g0 c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public static final class a extends Lambda implements Function0<StoryGroupListOrientation> {
        @Override // kotlin.jvm.functions.Function0
        public final StoryGroupListOrientation invoke() {
            StoryGroupListOrientation orientation$storyly_release = m.this.a.getBar().getOrientation$storyly_release();
            if (orientation$storyly_release == null) {
                orientation$storyly_release = k.a;
            }
            if (m.this.c() == l.None) {
                return orientation$storyly_release;
            }
            b1 b1Var = m.this.b;
            StoryGroupListOrientation storyGroupListOrientation = b1Var == null ? null : b1Var.f;
            return storyGroupListOrientation == null ? k.a : storyGroupListOrientation;
        }

        public a() {
            super(0);
        }
    }

    public m(StorylyConfig storylyConfig, b1 b1Var, g0 g0Var) {
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        this.a = storylyConfig;
        this.b = b1Var;
        this.c = g0Var;
        this.d = LazyKt.lazy(new c());
        this.e = LazyKt.lazy(new a());
        this.f = LazyKt.lazy(new b());
    }

    public final StoryGroupListOrientation a() {
        return (StoryGroupListOrientation) this.e.getValue();
    }

    public final StoryGroupSize b() {
        return (StoryGroupSize) this.f.getValue();
    }

    public final l c() {
        return (l) this.d.getValue();
    }

    public final float a(float f, float f2) {
        int iOrdinal = c().ordinal();
        if (iOrdinal == 0) {
            return f;
        }
        if (iOrdinal != 1) {
            return 0.0f;
        }
        return f2;
    }

    public final int a(int i, int i2) {
        int iOrdinal = c().ordinal();
        if (iOrdinal == 0) {
            return i;
        }
        if (iOrdinal != 1) {
            return 0;
        }
        return i2;
    }

    public static final class b extends Lambda implements Function0<StoryGroupSize> {
        @Override // kotlin.jvm.functions.Function0
        public final StoryGroupSize invoke() {
            if (m.this.c() != l.None) {
                return StoryGroupSize.Custom;
            }
            StoryGroupSize size$storyly_release = m.this.a.getGroup().getSize$storyly_release();
            return size$storyly_release == null ? StoryGroupSize.Large : size$storyly_release;
        }

        public b() {
            super(0);
        }
    }

    public static final class c extends Lambda implements Function0<l> {
        @Override // kotlin.jvm.functions.Function0
        public final l invoke() {
            l lVar = l.None;
            m mVar = m.this;
            if (mVar.c == null) {
                return lVar;
            }
            b1 b1Var = mVar.b;
            return (b1Var == null ? null : b1Var.n) != null ? l.Energized : l.Classic;
        }

        public c() {
            super(0);
        }
    }
}
