package com.appsamurai.storyly.verticalfeed.core;

import android.os.Handler;
import android.os.Looper;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends Lambda implements Function1<String, Unit> {
    public final /* synthetic */ STRVerticalFeedView a;

    public final void a(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Handler handler = new Handler(Looper.getMainLooper());
        final STRVerticalFeedView sTRVerticalFeedView = this.a;
        handler.post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.core.f$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                f.a(sTRVerticalFeedView, str);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        a(str);
        return Unit.INSTANCE;
    }

    public static final void a(STRVerticalFeedView sTRVerticalFeedView, String str) {
        Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
        Intrinsics.checkNotNullParameter(str, "");
        StorylyVerticalFeedListener storylyVerticalFeedListener = sTRVerticalFeedView.getStorylyVerticalFeedListener();
        if (storylyVerticalFeedListener != null) {
            storylyVerticalFeedListener.verticalFeedLoadFailed(sTRVerticalFeedView, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(STRVerticalFeedView sTRVerticalFeedView) {
        super(1);
        this.a = sTRVerticalFeedView;
    }
}
