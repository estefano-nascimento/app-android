package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010%R\u0014\u0010 \u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&R\u0014\u0010)\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010!"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldCoreModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text2/input/internal/TextFieldCoreModifierNode;", "", "p0", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "p1", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p2", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "p3", "Landroidx/compose/ui/graphics/Brush;", "p4", "p5", "Landroidx/compose/foundation/ScrollState;", "p6", "Landroidx/compose/foundation/gestures/Orientation;", "p7", "<init>", "(ZLandroidx/compose/foundation/text2/input/internal/TextLayoutState;Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/graphics/Brush;ZLandroidx/compose/foundation/ScrollState;Landroidx/compose/foundation/gestures/Orientation;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Brush;", "ColorUtils", "IsEnabledMessageCompanion", "Z", "IsEnabledMessage", "Landroidx/compose/foundation/gestures/Orientation;", "FlutterError", "Landroidx/compose/foundation/ScrollState;", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "WakelockPlusApi", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "ToggleMessageCompanion", "ToggleMessage", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "WakelockPlusApiCompanion", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TextFieldCoreModifier extends ModifierNodeElement<TextFieldCoreModifierNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ScrollState ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Brush ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextFieldSelectionState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Orientation FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final TextLayoutState WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final TransformedTextFieldState ToggleMessageCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        TextFieldCoreModifierNode textFieldCoreModifierNode = (TextFieldCoreModifierNode) node;
        boolean z = this.IsEnabledMessage;
        TextLayoutState textLayoutState = this.WakelockPlusApiCompanion;
        TransformedTextFieldState transformedTextFieldState = this.ToggleMessageCompanion;
        TextFieldSelectionState textFieldSelectionState = this.IsEnabledMessageCompanion;
        Brush brush = this.ColorUtils;
        boolean z2 = this.Messages_gKt;
        ScrollState scrollState = this.ColorUtilsCompanion;
        Orientation orientation = this.FlutterError;
        boolean zToggleMessageCompanion = textFieldCoreModifierNode.ToggleMessageCompanion();
        boolean z3 = textFieldCoreModifierNode.IsEnabledMessageCompanion;
        TransformedTextFieldState transformedTextFieldState2 = textFieldCoreModifierNode.WakelockPlusApiCompanioncodec2;
        TextLayoutState textLayoutState2 = textFieldCoreModifierNode.WakelockPlusApiCodec;
        TextFieldSelectionState textFieldSelectionState2 = textFieldCoreModifierNode.WakelockPlusApiCompanionExternalSyntheticLambda1;
        ScrollState scrollState2 = textFieldCoreModifierNode.WakelockPlusApiCompanion;
        textFieldCoreModifierNode.IsEnabledMessageCompanion = z;
        textFieldCoreModifierNode.WakelockPlusApiCodec = textLayoutState;
        textFieldCoreModifierNode.WakelockPlusApiCompanioncodec2 = transformedTextFieldState;
        textFieldCoreModifierNode.WakelockPlusApiCompanionExternalSyntheticLambda1 = textFieldSelectionState;
        textFieldCoreModifierNode.FlutterError = brush;
        textFieldCoreModifierNode.ArtificialStackFrames = z2;
        textFieldCoreModifierNode.WakelockPlusApiCompanion = scrollState;
        textFieldCoreModifierNode.ColorUtils = orientation;
        textFieldCoreModifierNode.Messages_gKt.IsEnabledMessage(transformedTextFieldState, textFieldSelectionState, textLayoutState, z);
        if (!textFieldCoreModifierNode.ToggleMessageCompanion()) {
            Job job = textFieldCoreModifierNode.IsEnabledMessage;
            if (job != null) {
                job.cancel((CancellationException) null);
            }
            textFieldCoreModifierNode.IsEnabledMessage = null;
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(textFieldCoreModifierNode.CoroutineDebuggingKt(), null, null, new TextFieldCoreModifierNode$updateNode$1(textFieldCoreModifierNode, null), 3, null);
        } else if (!z3 || !Intrinsics.areEqual(transformedTextFieldState2, transformedTextFieldState) || !zToggleMessageCompanion) {
            textFieldCoreModifierNode.IsEnabledMessage = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(textFieldCoreModifierNode.CoroutineDebuggingKt(), null, null, new TextFieldCoreModifierNode$updateNode$2(transformedTextFieldState, textFieldCoreModifierNode, null), 3, null);
        }
        if (Intrinsics.areEqual(transformedTextFieldState2, transformedTextFieldState) && Intrinsics.areEqual(textLayoutState2, textLayoutState) && Intrinsics.areEqual(textFieldSelectionState2, textFieldSelectionState) && Intrinsics.areEqual(scrollState2, scrollState)) {
            return;
        }
        LayoutModifierNodeKt.IsEnabledMessage(textFieldCoreModifierNode);
    }

    public TextFieldCoreModifier(boolean z, TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, Brush brush, boolean z2, ScrollState scrollState, Orientation orientation) {
        this.IsEnabledMessage = z;
        this.WakelockPlusApiCompanion = textLayoutState;
        this.ToggleMessageCompanion = transformedTextFieldState;
        this.IsEnabledMessageCompanion = textFieldSelectionState;
        this.ColorUtils = brush;
        this.Messages_gKt = z2;
        this.ColorUtilsCompanion = scrollState;
        this.FlutterError = orientation;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new TextFieldCoreModifierNode(this.IsEnabledMessage, this.WakelockPlusApiCompanion, this.ToggleMessageCompanion, this.IsEnabledMessageCompanion, this.ColorUtils, this.Messages_gKt, this.ColorUtilsCompanion, this.FlutterError);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextFieldCoreModifier(IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", ToggleMessageCompanion=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", Messages_gKt=");
        sb.append(this.Messages_gKt);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((((UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage) * 31) + this.WakelockPlusApiCompanion.hashCode()) * 31) + this.ToggleMessageCompanion.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtils.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.Messages_gKt)) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.FlutterError.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextFieldCoreModifier)) {
            return false;
        }
        TextFieldCoreModifier textFieldCoreModifier = (TextFieldCoreModifier) p0;
        return this.IsEnabledMessage == textFieldCoreModifier.IsEnabledMessage && Intrinsics.areEqual(this.WakelockPlusApiCompanion, textFieldCoreModifier.WakelockPlusApiCompanion) && Intrinsics.areEqual(this.ToggleMessageCompanion, textFieldCoreModifier.ToggleMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, textFieldCoreModifier.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, textFieldCoreModifier.ColorUtils) && this.Messages_gKt == textFieldCoreModifier.Messages_gKt && Intrinsics.areEqual(this.ColorUtilsCompanion, textFieldCoreModifier.ColorUtilsCompanion) && this.FlutterError == textFieldCoreModifier.FlutterError;
    }
}
