package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class s extends FunctionReferenceImpl implements Function2<i0, m0, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(i0 i0Var, m0 m0Var) {
        ((com.appsamurai.storyly.data.managers.processing.g) this.receiver).a(i0Var, m0Var);
        return Unit.INSTANCE;
    }

    public s(Object obj) {
        super(2, obj, com.appsamurai.storyly.data.managers.processing.g.class, "updateStoryProducts", "updateStoryProducts(Lcom/appsamurai/storyly/data/StorylyGroupItem;Lcom/appsamurai/storyly/data/StorylyItem;)V", 0);
    }
}
