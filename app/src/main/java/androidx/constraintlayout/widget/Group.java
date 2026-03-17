package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes2.dex */
public class Group extends ConstraintHelper {
    public Group(Context context) {
        super(context);
    }

    public Group(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Group(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void ColorUtilsCompanion(AttributeSet attributeSet) {
        super.ColorUtilsCompanion(attributeSet);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ColorUtils();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        ColorUtils();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        ColorUtils();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void IsEnabledMessageCompanion() {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.MediaBrowserCompatCustomActionResultReceiver.WakelockPlusApi(0);
        layoutParams.MediaBrowserCompatCustomActionResultReceiver.ColorUtilsCompanion(0);
    }
}
