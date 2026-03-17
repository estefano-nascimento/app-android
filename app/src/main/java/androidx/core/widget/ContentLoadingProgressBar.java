package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes6.dex */
public class ContentLoadingProgressBar extends ProgressBar {
    boolean ColorUtils;
    boolean ColorUtilsCompanion;
    private final Runnable FlutterError;
    long IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private final Runnable Messages_gKt;

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.IsEnabledMessage = -1L;
        this.IsEnabledMessageCompanion = false;
        this.ColorUtilsCompanion = false;
        this.ColorUtils = false;
        this.FlutterError = new Runnable() { // from class: androidx.core.widget.ContentLoadingProgressBar$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = this.ColorUtils;
                contentLoadingProgressBar.IsEnabledMessageCompanion = false;
                contentLoadingProgressBar.IsEnabledMessage = -1L;
                contentLoadingProgressBar.setVisibility(8);
            }
        };
        this.Messages_gKt = new Runnable() { // from class: androidx.core.widget.ContentLoadingProgressBar$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = this.IsEnabledMessage;
                contentLoadingProgressBar.ColorUtilsCompanion = false;
                if (contentLoadingProgressBar.ColorUtils) {
                    return;
                }
                contentLoadingProgressBar.IsEnabledMessage = System.currentTimeMillis();
                contentLoadingProgressBar.setVisibility(0);
            }
        };
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.FlutterError);
        removeCallbacks(this.Messages_gKt);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.FlutterError);
        removeCallbacks(this.Messages_gKt);
    }

    public static /* synthetic */ void ColorUtils(ContentLoadingProgressBar contentLoadingProgressBar) {
        contentLoadingProgressBar.ColorUtils = true;
        contentLoadingProgressBar.removeCallbacks(contentLoadingProgressBar.Messages_gKt);
        contentLoadingProgressBar.ColorUtilsCompanion = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = contentLoadingProgressBar.IsEnabledMessage;
        long j2 = jCurrentTimeMillis - j;
        if (j2 >= 500 || j == -1) {
            contentLoadingProgressBar.setVisibility(8);
        } else {
            if (contentLoadingProgressBar.IsEnabledMessageCompanion) {
                return;
            }
            contentLoadingProgressBar.postDelayed(contentLoadingProgressBar.FlutterError, 500 - j2);
            contentLoadingProgressBar.IsEnabledMessageCompanion = true;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(ContentLoadingProgressBar contentLoadingProgressBar) {
        contentLoadingProgressBar.IsEnabledMessage = -1L;
        contentLoadingProgressBar.ColorUtils = false;
        contentLoadingProgressBar.removeCallbacks(contentLoadingProgressBar.FlutterError);
        contentLoadingProgressBar.IsEnabledMessageCompanion = false;
        if (contentLoadingProgressBar.ColorUtilsCompanion) {
            return;
        }
        contentLoadingProgressBar.postDelayed(contentLoadingProgressBar.Messages_gKt, 500L);
        contentLoadingProgressBar.ColorUtilsCompanion = true;
    }
}
