package androidx.browser.browseractions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.browser.R;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class BrowserActionsFallbackMenuView extends LinearLayout {
    private final int ColorUtils;
    private final int IsEnabledMessage;

    public BrowserActionsFallbackMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IsEnabledMessage = getResources().getDimensionPixelOffset(R.dimen.ColorUtils);
        this.ColorUtils = getResources().getDimensionPixelOffset(R.dimen.FlutterError);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().widthPixels - (this.IsEnabledMessage * 2), this.ColorUtils), 1073741824), i2);
    }
}
