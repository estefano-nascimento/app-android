package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.data.m0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class l extends FunctionReferenceImpl implements Function1<m0, Boolean> {
    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(m0 m0Var) {
        return Boolean.valueOf(((com.appsamurai.storyly.data.managers.processing.g) this.receiver).a(m0Var));
    }

    public l(Object obj) {
        super(1, obj, com.appsamurai.storyly.data.managers.processing.g.class, "updateStoryCondition", "updateStoryCondition$storyly_release(Lcom/appsamurai/storyly/data/StorylyItem;)Z", 0);
    }
}
