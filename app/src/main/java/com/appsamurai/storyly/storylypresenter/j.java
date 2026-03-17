package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends Lambda implements Function1<Float, Unit> {
    public final /* synthetic */ c a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Float f) {
        this.a.getBackgroundLayout().setBackgroundColor(com.appsamurai.storyly.util.g.a(-16777216, 255 - ((int) ((f.floatValue() / this.a.getHeight()) * 255.0f))));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(c cVar) {
        super(1);
        this.a = cVar;
    }
}
