package androidx.compose.foundation;

import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.relocation.BringIntoViewRequesterNode;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.PinnableContainer;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u000b*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\f\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u0014\u0010\u0018\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0014\u0010\u0012\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%"}, d2 = {"Landroidx/compose/foundation/FocusableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p0", "<init>", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "Landroidx/compose/ui/focus/FocusState;", "", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusState;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "ColorUtilsCompanion", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "FlutterError", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "Landroidx/compose/foundation/relocation/BringIntoViewRequesterNode;", "ColorUtils", "Landroidx/compose/foundation/relocation/BringIntoViewRequesterNode;", "Landroidx/compose/ui/focus/FocusState;", "Landroidx/compose/foundation/FocusableInteractionNode;", "Landroidx/compose/foundation/FocusableInteractionNode;", "Landroidx/compose/foundation/FocusablePinnableContainerNode;", "Landroidx/compose/foundation/FocusablePinnableContainerNode;", "Landroidx/compose/foundation/FocusableSemanticsNode;", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/FocusableSemanticsNode;", "Messages_gKt", "Landroidx/compose/foundation/FocusedBoundsNode;", "ToggleMessage", "Landroidx/compose/foundation/FocusedBoundsNode;", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FocusableNode extends DelegatingNode implements FocusEventModifierNode, LayoutAwareModifierNode, SemanticsModifierNode, GlobalPositionAwareModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BringIntoViewRequesterNode IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final FocusableInteractionNode ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final BringIntoViewRequester ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FocusState FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final FocusableSemanticsNode Messages_gKt = (FocusableSemanticsNode) ColorUtils(new FocusableSemanticsNode());
    private final FocusablePinnableContainerNode IsEnabledMessageCompanion = (FocusablePinnableContainerNode) ColorUtils(new FocusablePinnableContainerNode());

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final FocusedBoundsNode ToggleMessageCompanion = (FocusedBoundsNode) ColorUtils(new FocusedBoundsNode());

    public FocusableNode(MutableInteractionSource mutableInteractionSource) {
        this.ColorUtils = (FocusableInteractionNode) ColorUtils(new FocusableInteractionNode(mutableInteractionSource));
        BringIntoViewRequester bringIntoViewRequesterColorUtils = BringIntoViewRequesterKt.ColorUtils();
        this.ColorUtilsCompanion = bringIntoViewRequesterColorUtils;
        this.IsEnabledMessage = (BringIntoViewRequesterNode) ColorUtils(new BringIntoViewRequesterNode(bringIntoViewRequesterColorUtils));
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void ColorUtilsCompanion(LayoutCoordinates p0) {
        this.IsEnabledMessage.ColorUtilsCompanion(p0);
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void IsEnabledMessage(FocusState p0) {
        if (Intrinsics.areEqual(this.FlutterError, p0)) {
            return;
        }
        boolean zIsEnabledMessage = p0.IsEnabledMessage();
        if (zIsEnabledMessage) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, null, new FocusableNode$onFocusEvent$1(this, null), 3, null);
        }
        if (getToggleMessage()) {
            SemanticsModifierNodeKt.FlutterError(this);
        }
        FocusableInteractionNode focusableInteractionNode = this.ColorUtils;
        MutableInteractionSource mutableInteractionSource = focusableInteractionNode.ColorUtilsCompanion;
        if (mutableInteractionSource != null) {
            if (zIsEnabledMessage) {
                FocusInteraction.Focus focus = focusableInteractionNode.FlutterError;
                if (focus != null) {
                    focusableInteractionNode.ColorUtilsCompanion(mutableInteractionSource, new FocusInteraction.Unfocus(focus));
                    focusableInteractionNode.FlutterError = null;
                }
                FocusInteraction.Focus focus2 = new FocusInteraction.Focus();
                focusableInteractionNode.ColorUtilsCompanion(mutableInteractionSource, focus2);
                focusableInteractionNode.FlutterError = focus2;
            } else {
                FocusInteraction.Focus focus3 = focusableInteractionNode.FlutterError;
                if (focus3 != null) {
                    focusableInteractionNode.ColorUtilsCompanion(mutableInteractionSource, new FocusInteraction.Unfocus(focus3));
                    focusableInteractionNode.FlutterError = null;
                }
            }
        }
        FocusedBoundsNode focusedBoundsNode = this.ToggleMessageCompanion;
        if (zIsEnabledMessage != focusedBoundsNode.FlutterError) {
            if (zIsEnabledMessage) {
                focusedBoundsNode.IsEnabledMessageCompanion();
            } else {
                Function1 function1 = focusedBoundsNode.getToggleMessage() ? (Function1) focusedBoundsNode.ColorUtilsCompanion(FocusedBoundsKt.ColorUtils()) : null;
                if (function1 != null) {
                    function1.invoke(null);
                }
            }
            focusedBoundsNode.FlutterError = zIsEnabledMessage;
        }
        FocusablePinnableContainerNode focusablePinnableContainerNode = this.IsEnabledMessageCompanion;
        if (zIsEnabledMessage) {
            PinnableContainer pinnableContainerColorUtils = focusablePinnableContainerNode.ColorUtils();
            focusablePinnableContainerNode.IsEnabledMessage = pinnableContainerColorUtils != null ? pinnableContainerColorUtils.WakelockPlusApiCompanion() : null;
        } else {
            PinnableContainer.PinnedHandle pinnedHandle = focusablePinnableContainerNode.IsEnabledMessage;
            if (pinnedHandle != null) {
                pinnedHandle.WakelockPlusApi();
            }
            focusablePinnableContainerNode.IsEnabledMessage = null;
        }
        focusablePinnableContainerNode.ColorUtils = zIsEnabledMessage;
        this.Messages_gKt.FlutterError = zIsEnabledMessage;
        this.FlutterError = p0;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        this.Messages_gKt.IsEnabledMessageCompanion(semanticsPropertyReceiver);
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void IsEnabledMessage(LayoutCoordinates p0) {
        this.ToggleMessageCompanion.IsEnabledMessage(p0);
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final /* synthetic */ void ColorUtilsCompanion(long j) {
        LayoutAwareModifierNode.CC.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final /* synthetic */ boolean getFlutterError() {
        return SemanticsModifierNode.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: o_ */
    public final /* synthetic */ boolean getColorUtils() {
        return SemanticsModifierNode.CC.ColorUtilsCompanion();
    }
}
