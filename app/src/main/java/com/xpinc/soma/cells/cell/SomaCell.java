package com.xpinc.soma.cells.cell;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.xpinc.soma.cells.R;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0015\u0010\u0010\u001a\u00020\u000f8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0014\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010,\u001a\u00020+2\u0006\u0010\u0016\u001a\u00020+8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCell;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "Lcom/xpinc/soma/cells/cell/SomaCellNormal;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "Lcom/xpinc/soma/cells/cell/SomaCellSkeleton;", "ColorUtils", "FlutterError", "Lcom/xpinc/soma/cells/cell/SomaCellVO;", "value", "somaCellVO", "Lcom/xpinc/soma/cells/cell/SomaCellVO;", "getSomaCellVO", "()Lcom/xpinc/soma/cells/cell/SomaCellVO;", "setSomaCellVO", "(Lcom/xpinc/soma/cells/cell/SomaCellVO;)V", "Lcom/xpinc/soma/cells/cell/SomaCellSkeletonVO;", "somaCellSkeletonVO", "Lcom/xpinc/soma/cells/cell/SomaCellSkeletonVO;", "getSomaCellSkeletonVO", "()Lcom/xpinc/soma/cells/cell/SomaCellSkeletonVO;", "setSomaCellSkeletonVO", "(Lcom/xpinc/soma/cells/cell/SomaCellSkeletonVO;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCell extends LinearLayout implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError;
    private final Lazy ColorUtilsCompanion;
    private StateComponent.State currentState;
    private View currentView;
    private SomaCellSkeletonVO somaCellSkeletonVO;
    private SomaCellVO somaCellVO;

    public /* synthetic */ SomaCell(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCell(final Context context, final AttributeSet attributeSet, final int i, final int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.cells.cell.SomaCell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCell.ColorUtils(context, attributeSet, i, i2);
            }
        });
        this.ColorUtilsCompanion = lazy;
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.cells.cell.SomaCell$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCell.ColorUtilsCompanion(context, attributeSet, i, i2);
            }
        });
        this.somaCellVO = new SomaCellVO(null, null, null, false, null, null, null, 127, null);
        this.somaCellSkeletonVO = new SomaCellSkeletonVO(null, 1, null);
        this.currentView = (SomaCellNormal) lazy.getValue();
        this.currentState = StateComponent.State.ColorUtilsCompanion;
    }

    public final void setSomaCellVO(SomaCellVO somaCellVO) {
        Intrinsics.checkNotNullParameter(somaCellVO, "");
        this.somaCellVO = somaCellVO;
        ((SomaCellNormal) this.ColorUtilsCompanion.getValue()).setSomaCellVO(somaCellVO);
    }

    public final void setSomaCellSkeletonVO(SomaCellSkeletonVO somaCellSkeletonVO) {
        Intrinsics.checkNotNullParameter(somaCellSkeletonVO, "");
        this.somaCellSkeletonVO = somaCellSkeletonVO;
        ((SomaCellSkeleton) this.FlutterError.getValue()).setSomaCellSkeletonVO(somaCellSkeletonVO);
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        IsEnabledMessageCompanion();
    }

    public final void IsEnabledMessageCompanion() {
        SomaCellNormal somaCellNormal;
        removeAllViews();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            somaCellNormal = (SomaCellNormal) this.ColorUtilsCompanion.getValue();
        } else if (i != 2) {
            somaCellNormal = (SomaCellSkeleton) this.FlutterError.getValue();
        } else {
            somaCellNormal = (SomaCellSkeleton) this.FlutterError.getValue();
        }
        setCurrentView(somaCellNormal);
        addView(getCurrentView());
    }

    public static /* synthetic */ SomaCellNormal ColorUtils(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaCellNormal(context, attributeSet, i, i2);
    }

    public static /* synthetic */ SomaCellSkeleton ColorUtilsCompanion(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaCellSkeleton(context, attributeSet, i, i2);
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final SomaCellVO getSomaCellVO() {
        return this.somaCellVO;
    }

    public final SomaCellSkeletonVO getSomaCellSkeletonVO() {
        return this.somaCellSkeletonVO;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCell(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCell(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
