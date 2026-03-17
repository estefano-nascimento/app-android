package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00108\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001e\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0013\u0010!\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\u0006\n\u0004\b!\u0010\"R\u0011\u0010\u001c\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u0013\u0010&\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u0006\n\u0004\b$\u0010%R\u0011\u0010$\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b'\u0010\u001dR\u0011\u0010)\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b&\u0010("}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/ScrollableNode;", "Landroidx/compose/foundation/gestures/ScrollableState;", "p0", "Landroidx/compose/foundation/gestures/Orientation;", "p1", "Landroidx/compose/foundation/OverscrollEffect;", "p2", "", "p3", "p4", "Landroidx/compose/foundation/gestures/FlingBehavior;", "p5", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p6", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "p7", "<init>", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/OverscrollEffect;ZZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "FlutterError", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "IsEnabledMessageCompanion", "Z", "ColorUtilsCompanion", "ColorUtils", "Landroidx/compose/foundation/gestures/FlingBehavior;", "IsEnabledMessage", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Landroidx/compose/foundation/gestures/Orientation;", "ToggleMessage", "Landroidx/compose/foundation/OverscrollEffect;", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/gestures/ScrollableState;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollableElement extends ModifierNodeElement<ScrollableNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FlingBehavior IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Orientation IsEnabledMessageCompanion;
    private final BringIntoViewSpec FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableInteractionSource ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final OverscrollEffect ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ScrollableState Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final boolean ToggleMessage;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        ScrollableNode scrollableNode = (ScrollableNode) node;
        ScrollableState scrollableState = this.Messages_gKt;
        Orientation orientation = this.IsEnabledMessageCompanion;
        OverscrollEffect overscrollEffect = this.ToggleMessageCompanion;
        boolean z = this.ColorUtilsCompanion;
        boolean z2 = this.ToggleMessage;
        FlingBehavior flingBehavior = this.IsEnabledMessage;
        MutableInteractionSource mutableInteractionSource = this.ColorUtils;
        BringIntoViewSpec bringIntoViewSpec = this.FlutterError;
        if (scrollableNode.ColorUtilsCompanion != z) {
            scrollableNode.ToggleMessageCompanion.IsEnabledMessage = z;
            scrollableNode.WakelockPlusApiCompanioncodec2.FlutterError = z;
        }
        DefaultFlingBehavior defaultFlingBehavior = flingBehavior == null ? scrollableNode.ColorUtils : flingBehavior;
        ScrollingLogic scrollingLogic = scrollableNode.ArtificialStackFrames;
        NestedScrollDispatcher nestedScrollDispatcher = scrollableNode.Messages_gKt;
        scrollingLogic.WakelockPlusApi = scrollableState;
        scrollingLogic.IsEnabledMessageCompanion = orientation;
        scrollingLogic.ColorUtilsCompanion = overscrollEffect;
        scrollingLogic.ToggleMessageCompanion = z2;
        scrollingLogic.IsEnabledMessage = defaultFlingBehavior;
        scrollingLogic.ColorUtils = nestedScrollDispatcher;
        ScrollableGesturesNode scrollableGesturesNode = scrollableNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
        scrollableGesturesNode.ColorUtilsCompanion.ColorUtilsCompanion(scrollableGesturesNode.FlutterError, ScrollableKt.ColorUtils, orientation, z, mutableInteractionSource, scrollableGesturesNode.Messages_gKt, ScrollableKt.ColorUtilsCompanion, scrollableGesturesNode.WakelockPlusApi, false);
        ContentInViewNode contentInViewNode = scrollableNode.IsEnabledMessageCompanion;
        contentInViewNode.ColorUtils = orientation;
        contentInViewNode.IsEnabledMessageCompanion = scrollableState;
        contentInViewNode.FlutterError = z2;
        contentInViewNode.IsEnabledMessage = bringIntoViewSpec;
        scrollableNode.WakelockPlusApiCompanionExternalSyntheticLambda1 = scrollableState;
        scrollableNode.ToggleMessage = orientation;
        scrollableNode.WakelockPlusApiCompanion = overscrollEffect;
        scrollableNode.ColorUtilsCompanion = z;
        scrollableNode.WakelockPlusApi = z2;
        scrollableNode.IsEnabledMessage = flingBehavior;
        scrollableNode.FlutterError = mutableInteractionSource;
    }

    public ScrollableElement(ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2, FlingBehavior flingBehavior, MutableInteractionSource mutableInteractionSource, BringIntoViewSpec bringIntoViewSpec) {
        this.Messages_gKt = scrollableState;
        this.IsEnabledMessageCompanion = orientation;
        this.ToggleMessageCompanion = overscrollEffect;
        this.ColorUtilsCompanion = z;
        this.ToggleMessage = z2;
        this.IsEnabledMessage = flingBehavior;
        this.ColorUtils = mutableInteractionSource;
        this.FlutterError = bringIntoViewSpec;
    }

    public final int hashCode() {
        int iHashCode = this.Messages_gKt.hashCode();
        int iHashCode2 = this.IsEnabledMessageCompanion.hashCode();
        OverscrollEffect overscrollEffect = this.ToggleMessageCompanion;
        int iHashCode3 = overscrollEffect != null ? overscrollEffect.hashCode() : 0;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.ToggleMessage);
        FlingBehavior flingBehavior = this.IsEnabledMessage;
        int iHashCode4 = flingBehavior != null ? flingBehavior.hashCode() : 0;
        MutableInteractionSource mutableInteractionSource = this.ColorUtils;
        return (((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iM) * 31) + iM2) * 31) + iHashCode4) * 31) + (mutableInteractionSource != null ? mutableInteractionSource.hashCode() : 0)) * 31) + this.FlutterError.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) p0;
        return Intrinsics.areEqual(this.Messages_gKt, scrollableElement.Messages_gKt) && this.IsEnabledMessageCompanion == scrollableElement.IsEnabledMessageCompanion && Intrinsics.areEqual(this.ToggleMessageCompanion, scrollableElement.ToggleMessageCompanion) && this.ColorUtilsCompanion == scrollableElement.ColorUtilsCompanion && this.ToggleMessage == scrollableElement.ToggleMessage && Intrinsics.areEqual(this.IsEnabledMessage, scrollableElement.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, scrollableElement.ColorUtils) && Intrinsics.areEqual(this.FlutterError, scrollableElement.FlutterError);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new ScrollableNode(this.Messages_gKt, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.ToggleMessage, this.IsEnabledMessage, this.ColorUtils, this.FlutterError);
    }
}
