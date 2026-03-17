package com.appsamurai.storyly;

import com.appsamurai.storyly.data.m0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h extends FunctionReferenceImpl implements Function1<m0, Boolean> {
    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(m0 m0Var) {
        return Boolean.valueOf(((com.appsamurai.storyly.data.managers.processing.g) this.receiver).a(m0Var));
    }

    public h(Object obj) {
        super(1, obj, com.appsamurai.storyly.data.managers.processing.g.class, "updateStoryCondition", "updateStoryCondition$storyly_release(Lcom/appsamurai/storyly/data/StorylyItem;)Z", 0);
    }
}
