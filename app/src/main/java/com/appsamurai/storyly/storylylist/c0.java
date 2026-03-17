package com.appsamurai.storyly.storylylist;

import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.data.b1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 {
    public static final /* synthetic */ KProperty<Object>[] h = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(c0.class, "storylyViewSize", "getStorylyViewSize()Lcom/appsamurai/storyly/storylylist/Size;", 0))};
    public b1 a;
    public final ReadWriteProperty b;
    public n c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Function2<? super g0, ? super Boolean, Boolean> g;

    public static final class b extends ObservableProperty<n> {
        public final /* synthetic */ c0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, c0 c0Var) {
            super(obj);
            this.a = c0Var;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, n nVar, n nVar2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            if (this.a.a().a == 0.0f) {
                this.a.d = true;
            }
            if (this.a.a().b == 0.0f) {
                this.a.e = true;
            }
        }
    }

    public c0() {
        Delegates delegates = Delegates.INSTANCE;
        n nVar = n.c;
        this.b = new b(nVar, this);
        this.c = nVar;
    }

    public final n a() {
        return (n) this.b.getValue(this, h[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.appsamurai.storyly.config.STRConfig r10, com.appsamurai.storyly.data.b1 r11, com.appsamurai.storyly.storylylist.n r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylylist.c0.a(com.appsamurai.storyly.config.STRConfig, com.appsamurai.storyly.data.b1, com.appsamurai.storyly.storylylist.n, boolean):void");
    }

    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StoryGroupListOrientation.values().length];
            iArr[StoryGroupListOrientation.Vertical.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
