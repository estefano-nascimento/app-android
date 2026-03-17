package com.appsamurai.storyly.data.managers.processing;

import android.graphics.Typeface;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends Lambda implements Function1<Typeface, Unit> {
    public final /* synthetic */ g a;
    public final /* synthetic */ Function0<Unit> b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Typeface typeface) {
        Typeface typeface2 = typeface;
        Intrinsics.checkNotNullParameter(typeface2, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.a.b(), null, null, new k(this.a, typeface2, this.b, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(g gVar, Function0<Unit> function0) {
        super(1);
        this.a = gVar;
        this.b = function0;
    }
}
