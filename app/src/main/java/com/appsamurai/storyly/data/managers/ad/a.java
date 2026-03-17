package com.appsamurai.storyly.data.managers.ad;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends Lambda implements Function1<JsonBuilder, Unit> {
    public static final a a = new a();

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(JsonBuilder jsonBuilder) {
        JsonBuilder jsonBuilder2 = jsonBuilder;
        Intrinsics.checkNotNullParameter(jsonBuilder2, "");
        jsonBuilder2.Messages_gKt = true;
        return Unit.INSTANCE;
    }

    public a() {
        super(1);
    }
}
