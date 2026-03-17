package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsNodeKt;
import com.dynatrace.android.compose.SemanticsManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001)B;\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0017JD\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0004ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u001e8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001fR\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u001a\u0010#\u001a\u00020!8\u0005X\u0085\u0004¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010'R\u001b\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010(\u0082\u0001\u0002*+\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/AbstractClickableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p0", "", "p1", "", "p2", "Landroidx/compose/ui/semantics/Role;", "p3", "Lkotlin/Function0;", "", "p4", "<init>", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;)V", "ColorUtils", "()V", "ToggleMessageCompanion", "ToggleMessage", "Landroidx/compose/ui/input/key/KeyEvent;", "IsEnabledMessageCompanion", "(Landroid/view/KeyEvent;)Z", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "Landroidx/compose/ui/unit/IntSize;", "IsEnabledMessage", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "FlutterError", "Landroidx/compose/foundation/AbstractClickablePointerInputNode;", "()Landroidx/compose/foundation/AbstractClickablePointerInputNode;", "Z", "Landroidx/compose/foundation/AbstractClickableNode$InteractionData;", "Landroidx/compose/foundation/AbstractClickableNode$InteractionData;", "ColorUtilsCompanion", "()Landroidx/compose/foundation/AbstractClickableNode$InteractionData;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "Landroidx/compose/ui/semantics/Role;", "InteractionData", "Landroidx/compose/foundation/ClickableNode;", "Landroidx/compose/foundation/CombinedClickableNodeImpl;"}, k = 1, mv = {1, 8, 0}, xi = 48)
abstract class AbstractClickableNode extends DelegatingNode implements PointerInputModifierNode, KeyInputModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final InteractionData ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private MutableInteractionSource ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function0<Unit> FlutterError;
    private Role ToggleMessage;

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean FlutterError(KeyEvent p0) {
        return false;
    }

    /* JADX INFO: renamed from: IsEnabledMessage */
    public abstract AbstractClickablePointerInputNode getFlutterError();

    private AbstractClickableNode(MutableInteractionSource mutableInteractionSource, boolean z, String str, Role role, Function0<Unit> function0) {
        this.ColorUtils = mutableInteractionSource;
        this.IsEnabledMessageCompanion = z;
        this.ToggleMessageCompanion = str;
        this.ToggleMessage = role;
        this.FlutterError = function0;
        this.ColorUtilsCompanion = new InteractionData();
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/AbstractClickableNode$InteractionData;", "", "<init>", "()V", "Landroidx/compose/ui/geometry/Offset;", "ColorUtils", "J", "", "Landroidx/compose/ui/input/key/Key;", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "ColorUtilsCompanion", "Ljava/util/Map;", "()Ljava/util/Map;", "FlutterError", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/interaction/PressInteraction$Press;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class InteractionData {
        long ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Map<Key, PressInteraction.Press> FlutterError = new LinkedHashMap();

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        PressInteraction.Press ColorUtilsCompanion;

        public InteractionData() {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            this.ColorUtils = Offset.Companion.IsEnabledMessageCompanion();
        }

        public final Map<Key, PressInteraction.Press> ColorUtilsCompanion() {
            return this.FlutterError;
        }
    }

    protected final void FlutterError(MutableInteractionSource p0, boolean p1, String p2, Role p3, Function0<Unit> p4) {
        if (!Intrinsics.areEqual(this.ColorUtils, p0)) {
            ColorUtils();
            this.ColorUtils = p0;
        }
        if (this.IsEnabledMessageCompanion != p1) {
            if (!p1) {
                ColorUtils();
            }
            this.IsEnabledMessageCompanion = p1;
        }
        this.ToggleMessageCompanion = p2;
        this.ToggleMessage = p3;
        this.FlutterError = p4;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void ToggleMessage() {
        ColorUtils();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void ToggleMessageCompanion() {
        getFlutterError().ToggleMessageCompanion();
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean IsEnabledMessageCompanion(KeyEvent p0) {
        if (this.IsEnabledMessageCompanion && Clickable_androidKt.IsEnabledMessageCompanion(p0)) {
            if (!this.ColorUtilsCompanion.ColorUtilsCompanion().containsKey(Key.IsEnabledMessageCompanion(KeyEvent_androidKt.ColorUtils(p0)))) {
                PressInteraction.Press press = new PressInteraction.Press(this.ColorUtilsCompanion.ColorUtils, null);
                this.ColorUtilsCompanion.ColorUtilsCompanion().put(Key.IsEnabledMessageCompanion(KeyEvent_androidKt.ColorUtils(p0)), press);
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, null, new AbstractClickableNode$onKeyEvent$1(this, press, null), 3, null);
                return true;
            }
            return false;
        }
        if (this.IsEnabledMessageCompanion && Clickable_androidKt.FlutterError(p0)) {
            PressInteraction.Press pressRemove = this.ColorUtilsCompanion.ColorUtilsCompanion().remove(Key.IsEnabledMessageCompanion(KeyEvent_androidKt.ColorUtils(p0)));
            if (pressRemove != null) {
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, null, new AbstractClickableNode$onKeyEvent$2$1(this, pressRemove, null), 3, null);
            }
            this.FlutterError.invoke();
            return true;
        }
        return false;
    }

    protected final void ColorUtils() {
        PressInteraction.Press press = this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (press != null) {
            this.ColorUtils.FlutterError(new PressInteraction.Cancel(press));
        }
        Iterator<T> it = this.ColorUtilsCompanion.ColorUtilsCompanion().values().iterator();
        while (it.hasNext()) {
            this.ColorUtils.FlutterError(new PressInteraction.Cancel((PressInteraction.Press) it.next()));
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion = null;
        this.ColorUtilsCompanion.ColorUtilsCompanion().clear();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void IsEnabledMessage(PointerEvent p0, PointerEventPass p1, long p2) {
        NodeCoordinator isEnabledMessage;
        SemanticsConfiguration semanticsConfigurationFlutterError;
        try {
            SemanticsManager.INSTANCE.setConfiguration(null);
            if (SemanticsManager.INSTANCE.isReleaseActionState(p0) && (isEnabledMessage = getWakelockPlusApiCompanion().getIsEnabledMessage()) != null) {
                if ((isEnabledMessage.getIEngagementSignalsCallback().getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(8)) != 0) {
                    SemanticsManager semanticsManager = SemanticsManager.INSTANCE;
                    SemanticsNode semanticsNodeColorUtils = SemanticsNodeKt.ColorUtils(isEnabledMessage.getIEngagementSignalsCallback(), true);
                    if (semanticsNodeColorUtils.Messages_gKt && semanticsNodeColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                        semanticsConfigurationFlutterError = semanticsNodeColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                        semanticsNodeColorUtils.FlutterError(semanticsConfigurationFlutterError);
                    } else {
                        semanticsConfigurationFlutterError = semanticsNodeColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    }
                    semanticsManager.setConfiguration(semanticsConfigurationFlutterError);
                }
            }
            getFlutterError().IsEnabledMessage(p0, p1, p2);
            if (SemanticsManager.INSTANCE.isFinalReleaseActionState(p0, p1)) {
                SemanticsManager.INSTANCE.setConfiguration(null);
            }
        } catch (Throwable th) {
            if (SemanticsManager.INSTANCE.isFinalReleaseActionState(p0, p1)) {
                SemanticsManager.INSTANCE.setConfiguration(null);
            }
            throw th;
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public /* synthetic */ boolean WakelockPlusApi() {
        return PointerInputModifierNode.CC.ColorUtils();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public /* synthetic */ void WakelockPlusApiCompanion() {
        PointerInputModifierNode.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public /* synthetic */ void Messages_gKt() {
        PointerInputModifierNode.CC.IsEnabledMessageCompanion(this);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public /* synthetic */ boolean k_() {
        return PointerInputModifierNode.CC.ColorUtilsCompanion();
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    protected final InteractionData getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ AbstractClickableNode(MutableInteractionSource mutableInteractionSource, boolean z, String str, Role role, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(mutableInteractionSource, z, str, role, function0);
    }
}
