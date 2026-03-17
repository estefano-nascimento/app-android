package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0019J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u001aH\u0016¢\u0006\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR+\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001c\u0010 \"\u0004\b\u001c\u0010!R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\"8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0017\u0010\u0018\u001a\u00020\u00058\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0018\u0010$\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u0010*R/\u0010&\u001a\u0004\u0018\u00010+2\b\u0010\u0004\u001a\u0004\u0018\u00010+8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b,\u0010-\"\u0004\b\u0017\u0010.R\u0016\u0010,\u001a\u00020/8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u00100R\u0019\u0010)\u001a\u0002018\u0002@\u0002X\u0083\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00102\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b4\u00105\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/ripple/AndroidRippleIndicationInstance;", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "Landroidx/compose/runtime/RememberObserver;", "", "p0", "Landroidx/compose/ui/unit/Dp;", "p1", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "p2", "Landroidx/compose/material/ripple/RippleAlpha;", "p3", "Landroid/view/ViewGroup;", "p4", "<init>", "(ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroid/view/ViewGroup;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "Lkotlinx/coroutines/CoroutineScope;", "", "IsEnabledMessage", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;Lkotlinx/coroutines/CoroutineScope;)V", "FlutterError", "()V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "ColorUtils", "Z", "Landroidx/compose/runtime/State;", "Landroidx/compose/runtime/MutableState;", "()Z", "(Z)V", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "ToggleMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanion", "ToggleMessage", "Landroidx/compose/material/ripple/RippleContainer;", "WakelockPlusApi", "Landroidx/compose/material/ripple/RippleContainer;", "Landroidx/compose/material/ripple/RippleHostView;", "Messages_gKt", "()Landroidx/compose/material/ripple/RippleHostView;", "(Landroidx/compose/material/ripple/RippleHostView;)V", "", "I", "Landroidx/compose/ui/geometry/Size;", "WakelockPlusApiCompanioncodec2", "J", "ArtificialStackFrames", "Landroid/view/ViewGroup;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidRippleIndicationInstance extends RippleIndicationInstance implements RememberObserver {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final ViewGroup WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final State<Color> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableState ColorUtils;
    private int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableState WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private RippleContainer ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final State<RippleAlpha> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private long WakelockPlusApi;

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessage() {
    }

    private AndroidRippleIndicationInstance(boolean z, float f, State<Color> state, State<RippleAlpha> state2, ViewGroup viewGroup) {
        super(z, state2);
        this.IsEnabledMessage = z;
        this.IsEnabledMessageCompanion = f;
        this.FlutterError = state;
        this.ToggleMessage = state2;
        this.WakelockPlusApiCompanioncodec2 = viewGroup;
        this.WakelockPlusApiCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);
        Size.Companion companion = Size.INSTANCE;
        this.WakelockPlusApi = Size.Companion.IsEnabledMessageCompanion();
        this.Messages_gKt = -1;
        this.ColorUtilsCompanion = new Function0<Unit>() { // from class: androidx.compose.material.ripple.AndroidRippleIndicationInstance$onInvalidateRipple$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                this.ColorUtilsCompanion.ColorUtils(!r0.ColorUtils());
            }

            {
                super(0);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final RippleHostView Messages_gKt() {
        return (RippleHostView) this.WakelockPlusApiCompanion.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ColorUtils() {
        return ((Boolean) this.ColorUtils.getIsEnabledMessage()).booleanValue();
    }

    @Override // androidx.compose.foundation.IndicationInstance
    public final void IsEnabledMessage(ContentDrawScope contentDrawScope) {
        int iColorUtils;
        this.WakelockPlusApi = contentDrawScope.ToggleMessageCompanion();
        if (Float.isNaN(this.IsEnabledMessageCompanion)) {
            iColorUtils = MathKt.roundToInt(RippleAnimationKt.IsEnabledMessage(contentDrawScope, this.IsEnabledMessage, contentDrawScope.ToggleMessageCompanion()));
        } else {
            iColorUtils = contentDrawScope.ColorUtils(this.IsEnabledMessageCompanion);
        }
        this.Messages_gKt = iColorUtils;
        long j = this.FlutterError.getIsEnabledMessage().Messages_gKt;
        float isEnabledMessage = this.ToggleMessage.getIsEnabledMessage().getIsEnabledMessage();
        contentDrawScope.FlutterError();
        ContentDrawScope contentDrawScope2 = contentDrawScope;
        ColorUtilsCompanion(contentDrawScope2, this.IsEnabledMessageCompanion, j);
        Canvas canvasIsEnabledMessageCompanion = contentDrawScope2.getFlutterError().IsEnabledMessageCompanion();
        ColorUtils();
        RippleHostView rippleHostViewMessages_gKt = Messages_gKt();
        if (rippleHostViewMessages_gKt != null) {
            rippleHostViewMessages_gKt.ColorUtilsCompanion(contentDrawScope.ToggleMessageCompanion(), this.Messages_gKt, j, isEnabledMessage);
            rippleHostViewMessages_gKt.draw(AndroidCanvas_androidKt.ColorUtilsCompanion(canvasIsEnabledMessageCompanion));
        }
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public final void IsEnabledMessage(PressInteraction.Press p0, CoroutineScope p1) {
        RippleContainer rippleContainer = this.ToggleMessageCompanion;
        if (rippleContainer != null) {
            Intrinsics.checkNotNull(rippleContainer);
        } else {
            int childCount = this.WakelockPlusApiCompanioncodec2.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = this.WakelockPlusApiCompanioncodec2.getChildAt(i);
                if (childAt instanceof RippleContainer) {
                    this.ToggleMessageCompanion = (RippleContainer) childAt;
                    break;
                }
                i++;
            }
            if (this.ToggleMessageCompanion == null) {
                RippleContainer rippleContainer2 = new RippleContainer(this.WakelockPlusApiCompanioncodec2.getContext());
                this.WakelockPlusApiCompanioncodec2.addView(rippleContainer2);
                this.ToggleMessageCompanion = rippleContainer2;
            }
            rippleContainer = this.ToggleMessageCompanion;
            Intrinsics.checkNotNull(rippleContainer);
        }
        RippleHostView rippleHostView = rippleContainer.FlutterError.ColorUtils.get(this);
        if (rippleHostView == null) {
            rippleHostView = (RippleHostView) CollectionsKt.removeFirstOrNull(rippleContainer.IsEnabledMessage);
            if (rippleHostView == null) {
                if (rippleContainer.ColorUtilsCompanion > CollectionsKt.getLastIndex(rippleContainer.ColorUtils)) {
                    rippleHostView = new RippleHostView(rippleContainer.getContext());
                    rippleContainer.addView(rippleHostView);
                    rippleContainer.ColorUtils.add(rippleHostView);
                } else {
                    rippleHostView = rippleContainer.ColorUtils.get(rippleContainer.ColorUtilsCompanion);
                    AndroidRippleIndicationInstance androidRippleIndicationInstance = rippleContainer.FlutterError.ColorUtilsCompanion.get(rippleHostView);
                    if (androidRippleIndicationInstance != null) {
                        androidRippleIndicationInstance.ColorUtilsCompanion(null);
                        rippleContainer.FlutterError.IsEnabledMessageCompanion(androidRippleIndicationInstance);
                        rippleHostView.FlutterError();
                    }
                }
                int i2 = rippleContainer.ColorUtilsCompanion;
                if (i2 < rippleContainer.IsEnabledMessageCompanion - 1) {
                    rippleContainer.ColorUtilsCompanion = i2 + 1;
                } else {
                    rippleContainer.ColorUtilsCompanion = 0;
                }
            }
            RippleHostMap rippleHostMap = rippleContainer.FlutterError;
            rippleHostMap.ColorUtils.put(this, rippleHostView);
            rippleHostMap.ColorUtilsCompanion.put(rippleHostView, this);
        }
        boolean z = this.IsEnabledMessage;
        long j = this.WakelockPlusApi;
        int i3 = this.Messages_gKt;
        long j2 = this.FlutterError.getIsEnabledMessage().Messages_gKt;
        float isEnabledMessage = this.ToggleMessage.getIsEnabledMessage().getIsEnabledMessage();
        Function0<Unit> function0 = this.ColorUtilsCompanion;
        if (rippleHostView.FlutterError == null || !Intrinsics.areEqual(Boolean.valueOf(z), rippleHostView.ColorUtilsCompanion)) {
            UnprojectedRipple unprojectedRipple = new UnprojectedRipple(z);
            rippleHostView.setBackground(unprojectedRipple);
            rippleHostView.FlutterError = unprojectedRipple;
            rippleHostView.ColorUtilsCompanion = Boolean.valueOf(z);
        }
        UnprojectedRipple unprojectedRipple2 = rippleHostView.FlutterError;
        Intrinsics.checkNotNull(unprojectedRipple2);
        rippleHostView.IsEnabledMessage = function0;
        rippleHostView.ColorUtilsCompanion(j, i3, j2, isEnabledMessage);
        if (z) {
            unprojectedRipple2.setHotspot(Offset.ToggleMessage(p0.getColorUtilsCompanion()), Offset.Messages_gKt(p0.getColorUtilsCompanion()));
        } else {
            unprojectedRipple2.setHotspot(unprojectedRipple2.getBounds().centerX(), unprojectedRipple2.getBounds().centerY());
        }
        rippleHostView.IsEnabledMessageCompanion(true);
        ColorUtilsCompanion(rippleHostView);
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public final void IsEnabledMessage(PressInteraction.Press p0) {
        RippleHostView rippleHostViewMessages_gKt = Messages_gKt();
        if (rippleHostViewMessages_gKt != null) {
            rippleHostViewMessages_gKt.IsEnabledMessageCompanion(false);
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessageCompanion() {
        FlutterError();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void ColorUtilsCompanion() {
        FlutterError();
    }

    final void ColorUtilsCompanion(RippleHostView rippleHostView) {
        this.WakelockPlusApiCompanion.IsEnabledMessage(rippleHostView);
    }

    public final void ColorUtils(boolean z) {
        this.ColorUtils.IsEnabledMessage(Boolean.valueOf(z));
    }

    private final void FlutterError() {
        RippleContainer rippleContainer = this.ToggleMessageCompanion;
        if (rippleContainer != null) {
            ColorUtilsCompanion(null);
            RippleHostView rippleHostView = rippleContainer.FlutterError.ColorUtils.get(this);
            if (rippleHostView != null) {
                rippleHostView.FlutterError();
                rippleContainer.FlutterError.IsEnabledMessageCompanion(this);
                rippleContainer.IsEnabledMessage.add(rippleHostView);
            }
        }
    }

    public /* synthetic */ AndroidRippleIndicationInstance(boolean z, float f, State state, State state2, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, f, state, state2, viewGroup);
    }
}
