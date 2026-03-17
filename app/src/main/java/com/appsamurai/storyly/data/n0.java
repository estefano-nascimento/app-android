package com.appsamurai.storyly.data;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends Lambda implements Function1<JsonBuilder, Unit> {
    public static final n0 a = new n0();

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(JsonBuilder jsonBuilder) {
        JsonBuilder jsonBuilder2 = jsonBuilder;
        Intrinsics.checkNotNullParameter(jsonBuilder2, "");
        jsonBuilder2.Messages_gKt = true;
        return Unit.INSTANCE;
    }

    public n0() {
        super(1);
    }
}
