package com.appsamurai.storyly;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class p extends Lambda implements Function1<String, Unit> {
    public final /* synthetic */ StorylyView a;

    public final void a(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Handler handler = new Handler(Looper.getMainLooper());
        final StorylyView storylyView = this.a;
        handler.post(new Runnable() { // from class: com.appsamurai.storyly.p$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                p.a(str, storylyView);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        a(str);
        return Unit.INSTANCE;
    }

    public static final void a(String str, StorylyView storylyView) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(storylyView, "");
        com.appsamurai.storyly.log.a.a.a(Intrinsics.stringPlus("Sending storyly load failed callback, errorMessage: ", str));
        StorylyListener storylyListener = storylyView.getStorylyListener();
        if (storylyListener != null) {
            storylyListener.storylyLoadFailed(storylyView, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(StorylyView storylyView) {
        super(1);
        this.a = storylyView;
    }
}
