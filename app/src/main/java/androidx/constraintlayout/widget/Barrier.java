package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;

/* JADX INFO: loaded from: classes2.dex */
public class Barrier extends ConstraintHelper {
    androidx.constraintlayout.solver.widgets.Barrier FlutterError;
    int IsEnabledMessage;
    private int IsEnabledMessageCompanion;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void FlutterError(androidx.constraintlayout.solver.widgets.ConstraintWidget r4, int r5, boolean r6) {
        /*
            r3 = this;
            r3.IsEnabledMessageCompanion = r5
            r5 = 1
            r0 = 0
            r1 = 6
            r2 = 5
            if (r6 == 0) goto L12
            int r6 = r3.IsEnabledMessage
            if (r6 != r2) goto Lf
        Lc:
            r3.IsEnabledMessageCompanion = r5
            goto L1c
        Lf:
            if (r6 != r1) goto L1c
            goto L16
        L12:
            int r6 = r3.IsEnabledMessage
            if (r6 != r2) goto L19
        L16:
            r3.IsEnabledMessageCompanion = r0
            goto L1c
        L19:
            if (r6 != r1) goto L1c
            goto Lc
        L1c:
            boolean r5 = r4 instanceof androidx.constraintlayout.solver.widgets.Barrier
            if (r5 == 0) goto L26
            androidx.constraintlayout.solver.widgets.Barrier r4 = (androidx.constraintlayout.solver.widgets.Barrier) r4
            int r5 = r3.IsEnabledMessageCompanion
            r4.ColorUtils = r5
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.Barrier.FlutterError(androidx.constraintlayout.solver.widgets.ConstraintWidget, int, boolean):void");
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void IsEnabledMessage(ConstraintWidget constraintWidget, boolean z) {
        FlutterError(constraintWidget, this.IsEnabledMessage, z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void ColorUtilsCompanion(AttributeSet attributeSet) {
        super.ColorUtilsCompanion(attributeSet);
        this.FlutterError = new androidx.constraintlayout.solver.widgets.Barrier();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.CoroutineDebuggingKt);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.IEngagementSignalsCallbackStub) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index != R.styleable.IEngagementSignalsCallbackStubProxy) {
                    if (index == R.styleable.IPostMessageService_Parcel) {
                        this.FlutterError.FlutterError = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    }
                } else {
                    this.FlutterError.IsEnabledMessage = typedArrayObtainStyledAttributes.getBoolean(index, true);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.FlutterError;
        FlutterError();
    }

    public void setDpMargin(int i) {
        this.FlutterError.FlutterError = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void ColorUtilsCompanion(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.ColorUtilsCompanion(constraint, helperWidget, layoutParams, sparseArray);
        if (helperWidget instanceof androidx.constraintlayout.solver.widgets.Barrier) {
            androidx.constraintlayout.solver.widgets.Barrier barrier = (androidx.constraintlayout.solver.widgets.Barrier) helperWidget;
            FlutterError(barrier, constraint.IsEnabledMessage.IPostMessageService_Parcel, ((ConstraintWidgetContainer) helperWidget.MediaBrowserCompatCallbackHandler).MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2);
            barrier.IsEnabledMessage = constraint.IsEnabledMessage.ITrustedWebActivityCallbackDefault;
            barrier.FlutterError = constraint.IsEnabledMessage.IPostMessageServiceStubProxy;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.FlutterError.IsEnabledMessage = z;
    }

    public void setMargin(int i) {
        this.FlutterError.FlutterError = i;
    }

    public void setType(int i) {
        this.IsEnabledMessage = i;
    }
}
