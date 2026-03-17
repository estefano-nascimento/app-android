package com.appsamurai.storyly.verticalfeed;

import android.os.Handler;
import android.os.Looper;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedPresenterListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class i extends Lambda implements Function1<String, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    public final void a(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Handler handler = new Handler(Looper.getMainLooper());
        final StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView = this.a;
        handler.post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.i$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                i.a(storylyVerticalFeedPresenterView, str);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        a(str);
        return Unit.INSTANCE;
    }

    public static final void a(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, String str) {
        Intrinsics.checkNotNullParameter(storylyVerticalFeedPresenterView, "");
        Intrinsics.checkNotNullParameter(str, "");
        StorylyVerticalFeedPresenterListener storylyVerticalFeedListener = storylyVerticalFeedPresenterView.getStorylyVerticalFeedListener();
        if (storylyVerticalFeedListener != null) {
            storylyVerticalFeedListener.verticalFeedLoadFailed(storylyVerticalFeedPresenterView, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(1);
        this.a = storylyVerticalFeedPresenterView;
    }
}
