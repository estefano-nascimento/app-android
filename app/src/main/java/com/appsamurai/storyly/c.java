package com.appsamurai.storyly;

import com.appsamurai.storyly.storylylist.StorylyListRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends Lambda implements Function0<Unit> {
    public final /* synthetic */ StorylyView a;
    public final /* synthetic */ Function0<Unit> b;

    public final void a() {
        final StorylyView storylyView = this.a;
        storylyView.post(new Runnable() { // from class: com.appsamurai.storyly.c$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                c.a(storylyView);
            }
        });
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        a();
        return Unit.INSTANCE;
    }

    public static final void a(StorylyView storylyView) {
        Intrinsics.checkNotNullParameter(storylyView, "");
        StorylyListRecyclerView storylyListRecyclerView = storylyView.getStorylyListRecyclerView();
        if (storylyListRecyclerView != null) {
            storylyListRecyclerView.scrollToPosition(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(StorylyView storylyView, Function0<Unit> function0) {
        super(0);
        this.a = storylyView;
        this.b = function0;
    }
}
