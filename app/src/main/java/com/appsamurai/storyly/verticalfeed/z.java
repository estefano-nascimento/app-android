package com.appsamurai.storyly.verticalfeed;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class z extends Lambda implements Function0<Boolean> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;
    public final /* synthetic */ Context b;

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        if (this.a.getVisibility() == 0 && this.a.getAlpha() != 0.0f && this.a.getParent() != null) {
            Rect rect = new Rect();
            this.a.getGlobalVisibleRect(rect);
            DisplayMetrics displayMetrics = this.b.getResources().getDisplayMetrics();
            return Boolean.valueOf(rect.intersect(new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels)));
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, Context context) {
        super(0);
        this.a = storylyVerticalFeedPresenterView;
        this.b = context;
    }
}
