package com.appsamurai.storyly.util.ui.blur;

import android.content.Context;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final Lazy a;
    public Allocation c;
    public final Lazy b = LazyKt.lazy(new a());
    public int d = -1;
    public int e = -1;

    public static final class a extends Lambda implements Function0<ScriptIntrinsicBlur> {
        @Override // kotlin.jvm.functions.Function0
        public final ScriptIntrinsicBlur invoke() {
            return ScriptIntrinsicBlur.create(e.this.b(), Element.U8_4(e.this.b()));
        }

        public a() {
            super(0);
        }
    }

    public e(Context context) {
        this.a = LazyKt.lazy(new b(context));
    }

    public final ScriptIntrinsicBlur a() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        return (ScriptIntrinsicBlur) value;
    }

    public final RenderScript b() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        return (RenderScript) value;
    }

    public static final class b extends Lambda implements Function0<RenderScript> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RenderScript invoke() {
            return RenderScript.create(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }
    }
}
