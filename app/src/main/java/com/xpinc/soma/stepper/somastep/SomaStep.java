package com.xpinc.soma.stepper.somastep;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.xpinc.soma.stepper.models.SomaStepStatus;
import com.xpinc.soma.stepper.models.SomaStepVO;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0015\u0010\u0012\u001a\u00020\u000f8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0010\u001a\u00020\u00138CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0017@WX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u001d8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u0016\u001a\u0004\u0018\u00010$8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*"}, d2 = {"Lcom/xpinc/soma/stepper/somastep/SomaStep;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "Lcom/xpinc/soma/stepper/somastep/SomaStepNormal;", "FlutterError", "Lkotlin/Lazy;", "ColorUtilsCompanion", "Lcom/xpinc/soma/stepper/somastep/SomaStepSkeleton;", "IsEnabledMessageCompanion", "Landroid/view/View;", "value", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Lcom/xpinc/soma/stepper/models/SomaStepVO;", "viewObject", "Lcom/xpinc/soma/stepper/models/SomaStepVO;", "getViewObject", "()Lcom/xpinc/soma/stepper/models/SomaStepVO;", "setViewObject", "(Lcom/xpinc/soma/stepper/models/SomaStepVO;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaStep extends LinearLayoutCompat implements StateComponent {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;
    private StateComponent.State currentState;
    private View currentView;
    private SomaStepVO viewObject;

    public /* synthetic */ SomaStep(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaStep(final Context context, final AttributeSet attributeSet, final int i, final int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.stepper.somastep.SomaStep$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaStep.FlutterError(context, attributeSet, i, i2);
            }
        });
        this.ColorUtilsCompanion = lazy;
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.stepper.somastep.SomaStep$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaStep.ColorUtils(context, attributeSet, i, i2);
            }
        });
        this.currentView = (SomaStepNormal) lazy.getValue();
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        ColorUtils();
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        addView(view);
        postInvalidate();
        requestLayout();
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtils();
    }

    public final void setViewObject(SomaStepVO somaStepVO) {
        this.viewObject = somaStepVO;
        ColorUtils();
    }

    private void ColorUtils() {
        SomaStepStatus status;
        SomaStepVO somaStepVO = this.viewObject;
        if (somaStepVO != null && (status = somaStepVO.getStatus()) != null && status.isSkeleton()) {
            removeAllViews();
            setCurrentView((SomaStepSkeleton) this.FlutterError.getValue());
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            removeAllViews();
            setCurrentView((SomaStepSkeleton) this.FlutterError.getValue());
        } else if (i == 2) {
            removeAllViews();
            ((SomaStepNormal) this.ColorUtilsCompanion.getValue()).setViewObject(this.viewObject);
            setCurrentView((SomaStepNormal) this.ColorUtilsCompanion.getValue());
        }
    }

    public static /* synthetic */ SomaStepSkeleton ColorUtils(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaStepSkeleton(context, attributeSet, i, i2);
    }

    public static /* synthetic */ SomaStepNormal FlutterError(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaStepNormal(context, attributeSet, i, i2);
    }

    public final SomaStepVO getViewObject() {
        return this.viewObject;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStep(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStep(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStep(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
