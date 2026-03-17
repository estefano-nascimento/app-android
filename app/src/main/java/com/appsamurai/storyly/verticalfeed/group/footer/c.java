package com.appsamurai.storyly.verticalfeed.group.footer;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.data.b1;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends ProgressBar {
    public final StorylyVerticalFeedConfig a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, AttributeSet attributeSet, int i, StorylyVerticalFeedConfig storylyVerticalFeedConfig) {
        super(context, null, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        this.a = storylyVerticalFeedConfig;
        setProgressDrawable(AppCompatResources.ColorUtilsCompanion(context, R.drawable.reels_progress_bar));
        setImportantForAccessibility(4);
        a();
        b();
    }

    private final LayerDrawable getProgressLayerDrawable() {
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            return (LayerDrawable) progressDrawable;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
    }

    public final void b() {
        setProgress(0);
        setMax(1000);
    }

    public final long getCurrentPlayTime$storyly_release() {
        return 0L;
    }

    public final void a() {
        Drawable drawableFindDrawableByLayerId = getProgressLayerDrawable().findDrawableByLayerId(android.R.id.background);
        b1 storylyStyle = this.a.getStorylyStyle();
        Integer num = storylyStyle == null ? null : storylyStyle.O;
        if (num == null) {
            num = this.a.getStory().getProgressBarColor$storyly_release().get(1);
        }
        DrawableCompat.ColorUtils(drawableFindDrawableByLayerId, num.intValue());
        Drawable drawableFindDrawableByLayerId2 = getProgressLayerDrawable().findDrawableByLayerId(android.R.id.progress);
        b1 storylyStyle2 = this.a.getStorylyStyle();
        Integer num2 = storylyStyle2 != null ? storylyStyle2.P : null;
        DrawableCompat.ColorUtils(drawableFindDrawableByLayerId2, num2 == null ? this.a.getStory().getProgressBarColor$storyly_release().get(0).intValue() : num2.intValue());
    }
}
