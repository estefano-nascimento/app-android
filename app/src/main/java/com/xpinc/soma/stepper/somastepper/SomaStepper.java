package com.xpinc.soma.stepper.somastepper;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.stepper.R;
import com.xpinc.soma.stepper.models.SomaStepVO;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0015\u0010\u0011\u001a\u00020\u000f8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0015\u0010\u0014\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R6\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u001e8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010&\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020%8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+"}, d2 = {"Lcom/xpinc/soma/stepper/somastepper/SomaStepper;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "Lcom/xpinc/soma/stepper/somastepper/SomaStepperNormal;", "Lkotlin/Lazy;", "IsEnabledMessage", "Lcom/xpinc/soma/stepper/somastepper/SomaStepperSkeleton;", "ColorUtilsCompanion", "FlutterError", "", "Lcom/xpinc/soma/stepper/models/SomaStepVO;", "value", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaStepper extends LinearLayoutCompat implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;
    private StateComponent.State currentState;
    private View currentView;
    private List<SomaStepVO> items;

    public /* synthetic */ SomaStepper(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.Messages_gKt : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaStepper(final Context context, final AttributeSet attributeSet, final int i, final int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.stepper.somastepper.SomaStepper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaStepper.IsEnabledMessage(context, attributeSet, i, i2);
            }
        });
        this.IsEnabledMessage = lazy;
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.stepper.somastepper.SomaStepper$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaStepper.IsEnabledMessageCompanion(context, attributeSet, i, i2);
            }
        });
        this.items = CollectionsKt.emptyList();
        this.currentView = (SomaStepperNormal) lazy.getValue();
        this.currentState = StateComponent.State.ColorUtilsCompanion;
    }

    public final void setItems(List<SomaStepVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        SomaStepperMapper somaStepperMapper = SomaStepperMapper.INSTANCE;
        SomaStepperMapper somaStepperMapper2 = SomaStepperMapper.INSTANCE;
        this.items = SomaStepperMapper.ColorUtils(SomaStepperMapper.ColorUtilsCompanion(list));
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

    private void ColorUtils() {
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            removeAllViews();
            setCurrentView((SomaStepperSkeleton) this.FlutterError.getValue());
        } else if (i == 2) {
            removeAllViews();
            ((SomaStepperNormal) this.IsEnabledMessage.getValue()).setItems(this.items);
            setCurrentView((SomaStepperNormal) this.IsEnabledMessage.getValue());
        }
    }

    public static /* synthetic */ SomaStepperSkeleton IsEnabledMessageCompanion(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaStepperSkeleton(context, attributeSet, i, i2);
    }

    public static /* synthetic */ SomaStepperNormal IsEnabledMessage(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaStepperNormal(context, attributeSet, i, i2);
    }

    public final List<SomaStepVO> getItems() {
        return this.items;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStepper(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStepper(Context context, AttributeSet attributeSet) {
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
    public SomaStepper(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
