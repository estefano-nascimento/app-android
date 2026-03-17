package br.com.xpinc.mobile.soma.cells;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import br.com.xpinc.mobile.soma.cells.model.StepActionVO;
import br.com.xpinc.mobile.soma.cells.model.StepVO;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(level = DeprecationLevel.WARNING, message = "Use the new soma component SomaStepper", replaceWith = @ReplaceWith(expression = "<SomaStepper />", imports = {"implementation(br.com.xpinc.soma:components:stepper:{SOMA_VERSION})", "import com.xpinc.soma.stepper.somastepper.SomaStepper"}))
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR2\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00128\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R:\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/SomaXpTrackingView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "ColorUtilsCompanion", "()V", "ColorUtils", "I", "FlutterError", "IsEnabledMessage", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "onStepClickListener", "Lkotlin/jvm/functions/Function1;", "getOnStepClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnStepClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "Lbr/com/xpinc/mobile/soma/cells/model/StepVO;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpTrackingView extends LinearLayoutCompat implements StateComponent {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;
    private StateComponent.State currentState;
    private View currentView;
    private List<StepVO> items;
    private Function1<? super StepActionVO, Unit> onStepClickListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpTrackingView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i6 = IsEnabledMessage + 73;
            int i7 = i6 % 128;
            IsEnabledMessageCompanion = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 69;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaXpTrackingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        int i2 = R.layout.ArtificialStackFrames;
        this.ColorUtilsCompanion = i2;
        this.IsEnabledMessage = R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0;
        View viewInflate = LayoutInflater.from(context).inflate(i2, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        this.currentView = viewInflate;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        removeAllViews();
        setCurrentView(android.view.LayoutInflater.from(getContext()).inflate(r4.ColorUtilsCompanion, r4));
        setItems(r4.items);
        r1 = br.com.xpinc.mobile.soma.cells.SomaXpTrackingView.IsEnabledMessageCompanion + 119;
        br.com.xpinc.mobile.soma.cells.SomaXpTrackingView.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        removeAllViews();
        setCurrentView(android.view.LayoutInflater.from(getContext()).inflate(r4.IsEnabledMessage, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0077, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r1 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if (r1 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r1 == 2) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cells.SomaXpTrackingView.IsEnabledMessageCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpTrackingView.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 != 0) goto L1e
            com.xpinc.soma.view.StateComponent$State r1 = r4.getCurrentState()
            int[] r3 = br.com.xpinc.mobile.soma.cells.SomaXpTrackingView.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L60
            goto L2c
        L1e:
            com.xpinc.soma.view.StateComponent$State r1 = r4.getCurrentState()
            int[] r3 = br.com.xpinc.mobile.soma.cells.SomaXpTrackingView.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L60
        L2c:
            if (r1 == r0) goto L3a
            java.lang.Class r0 = r4.getClass()
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            r0.getSimpleName()
            return
        L3a:
            r4.removeAllViews()
            android.content.Context r1 = r4.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            int r2 = r4.ColorUtilsCompanion
            r3 = r4
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            android.view.View r1 = r1.inflate(r2, r3)
            r4.setCurrentView(r1)
            java.util.List<br.com.xpinc.mobile.soma.cells.model.StepVO> r1 = r4.items
            r4.setItems(r1)
            int r1 = br.com.xpinc.mobile.soma.cells.SomaXpTrackingView.IsEnabledMessageCompanion
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpTrackingView.IsEnabledMessage = r2
            int r1 = r1 % r0
            return
        L60:
            r4.removeAllViews()
            android.content.Context r0 = r4.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = r4.IsEnabledMessage
            r2 = r4
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            android.view.View r0 = r0.inflate(r1, r2)
            r4.setCurrentView(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.SomaXpTrackingView.ColorUtilsCompanion():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setItems(java.util.List<br.com.xpinc.mobile.soma.cells.model.StepVO> r18) {
        /*
            Method dump skipped, instruction units count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.SomaXpTrackingView.setItems(java.util.List):void");
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, StepVO stepVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(stepVO, "");
            function1.invoke(stepVO.getAction());
            int i3 = 73 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(stepVO, "");
            function1.invoke(stepVO.getAction());
        }
        int i4 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setOnStepClickListener(Function1<? super StepActionVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.onStepClickListener = function1;
        int i5 = i2 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final Function1<StepActionVO, Unit> getOnStepClickListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.onStepClickListener;
        int i5 = i3 + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return function1;
        }
        throw null;
    }

    public final List<StepVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<StepVO> list = this.items;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View view = this.currentView;
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StateComponent.State state = this.currentState;
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return state;
    }

    private static /* synthetic */ void ColorUtilsCompanion(Function1 function1, StepVO stepVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(function1, stepVO);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 19 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpTrackingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
                int i = IsEnabledMessage + 75;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = FlutterError + 5;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpTrackingView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, StepVO stepVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, stepVO, view);
        if (i3 == 0) {
            throw null;
        }
    }
}
