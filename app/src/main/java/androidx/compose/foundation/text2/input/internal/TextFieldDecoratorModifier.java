package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u001e\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0014\u0010(\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0014\u0010+\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010)\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010,R\u0014\u0010.\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010-"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifierNode;", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p0", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "p1", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "p2", "Landroidx/compose/foundation/text2/input/InputTransformation;", "p3", "", "p4", "p5", "Landroidx/compose/foundation/text/KeyboardOptions;", "p6", "Landroidx/compose/foundation/text/KeyboardActions;", "p7", "p8", "<init>", "(Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/TextLayoutState;Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text2/input/InputTransformation;ZZLandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "ColorUtilsCompanion", "Landroidx/compose/foundation/text2/input/InputTransformation;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/text/KeyboardActions;", "ColorUtils", "Landroidx/compose/foundation/text/KeyboardOptions;", "IsEnabledMessage", "ToggleMessage", "WakelockPlusApiCompanion", "WakelockPlusApi", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "ToggleMessageCompanion", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TextFieldDecoratorModifier extends ModifierNodeElement<TextFieldDecoratorModifierNode> {
    private final KeyboardOptions ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final InputTransformation IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final KeyboardActions FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final TextLayoutState Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final TextFieldSelectionState ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final TransformedTextFieldState WakelockPlusApi;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = (TextFieldDecoratorModifierNode) node;
        TransformedTextFieldState transformedTextFieldState = this.WakelockPlusApi;
        TextLayoutState textLayoutState = this.Messages_gKt;
        TextFieldSelectionState textFieldSelectionState = this.ToggleMessageCompanion;
        InputTransformation inputTransformation = this.IsEnabledMessageCompanion;
        boolean z = this.ColorUtilsCompanion;
        boolean z2 = this.IsEnabledMessage;
        KeyboardOptions keyboardOptions = this.ColorUtils;
        KeyboardActions keyboardActions = this.FlutterError;
        boolean z3 = this.WakelockPlusApiCompanion;
        boolean z4 = textFieldDecoratorModifierNode.FlutterError;
        boolean z5 = false;
        boolean z6 = z4 && !textFieldDecoratorModifierNode.WakelockPlusApiCompanioncodec2;
        if (z && !z2) {
            z5 = true;
        }
        TransformedTextFieldState transformedTextFieldState2 = textFieldDecoratorModifierNode.CoroutineDebuggingKt;
        KeyboardOptions keyboardOptions2 = textFieldDecoratorModifierNode.Messages_gKt;
        TextFieldSelectionState textFieldSelectionState2 = textFieldDecoratorModifierNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
        InputTransformation inputTransformation2 = textFieldDecoratorModifierNode.ColorUtilsCompanion;
        textFieldDecoratorModifierNode.CoroutineDebuggingKt = transformedTextFieldState;
        textFieldDecoratorModifierNode.ICustomTabsCallback = textLayoutState;
        textFieldDecoratorModifierNode.WakelockPlusApiCompanionExternalSyntheticLambda0 = textFieldSelectionState;
        textFieldDecoratorModifierNode.ColorUtilsCompanion = inputTransformation;
        textFieldDecoratorModifierNode.FlutterError = z;
        textFieldDecoratorModifierNode.WakelockPlusApiCompanioncodec2 = z2;
        textFieldDecoratorModifierNode.Messages_gKt = TextFieldDecoratorModifierKt.IsEnabledMessage(keyboardOptions, inputTransformation != null ? inputTransformation.getColorUtilsCompanion() : null);
        textFieldDecoratorModifierNode.WakelockPlusApiCompanion = keyboardActions;
        textFieldDecoratorModifierNode.WakelockPlusApiCodec = z3;
        if (z5 != z6 || !Intrinsics.areEqual(transformedTextFieldState, transformedTextFieldState2) || !Intrinsics.areEqual(keyboardOptions, keyboardOptions2) || !Intrinsics.areEqual(inputTransformation, inputTransformation2)) {
            if (z5 && textFieldDecoratorModifierNode.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                textFieldDecoratorModifierNode.IsEnabledMessageCompanion = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(textFieldDecoratorModifierNode.CoroutineDebuggingKt(), null, null, new TextFieldDecoratorModifierNode$startInputSession$1(textFieldDecoratorModifierNode, null), 3, null);
            } else if (!z5) {
                Job job = textFieldDecoratorModifierNode.IsEnabledMessageCompanion;
                if (job != null) {
                    job.cancel((CancellationException) null);
                }
                textFieldDecoratorModifierNode.IsEnabledMessageCompanion = null;
            }
        }
        if (z4 != z) {
            SemanticsModifierNodeKt.FlutterError(textFieldDecoratorModifierNode);
        }
        if (Intrinsics.areEqual(textFieldSelectionState, textFieldSelectionState2)) {
            return;
        }
        textFieldDecoratorModifierNode.WakelockPlusApi.FlutterError();
    }

    public TextFieldDecoratorModifier(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, TextFieldSelectionState textFieldSelectionState, InputTransformation inputTransformation, boolean z, boolean z2, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3) {
        this.WakelockPlusApi = transformedTextFieldState;
        this.Messages_gKt = textLayoutState;
        this.ToggleMessageCompanion = textFieldSelectionState;
        this.IsEnabledMessageCompanion = inputTransformation;
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessage = z2;
        this.ColorUtils = keyboardOptions;
        this.FlutterError = keyboardActions;
        this.WakelockPlusApiCompanion = z3;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new TextFieldDecoratorModifierNode(this.WakelockPlusApi, this.Messages_gKt, this.ToggleMessageCompanion, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils, this.FlutterError, this.WakelockPlusApiCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextFieldDecoratorModifier(WakelockPlusApi=");
        sb.append(this.WakelockPlusApi);
        sb.append(", Messages_gKt=");
        sb.append(this.Messages_gKt);
        sb.append(", ToggleMessageCompanion=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.WakelockPlusApi.hashCode();
        int iHashCode2 = this.Messages_gKt.hashCode();
        int iHashCode3 = this.ToggleMessageCompanion.hashCode();
        InputTransformation inputTransformation = this.IsEnabledMessageCompanion;
        return (((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (inputTransformation == null ? 0 : inputTransformation.hashCode())) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage)) * 31) + this.ColorUtils.hashCode()) * 31) + this.FlutterError.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApiCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextFieldDecoratorModifier)) {
            return false;
        }
        TextFieldDecoratorModifier textFieldDecoratorModifier = (TextFieldDecoratorModifier) p0;
        return Intrinsics.areEqual(this.WakelockPlusApi, textFieldDecoratorModifier.WakelockPlusApi) && Intrinsics.areEqual(this.Messages_gKt, textFieldDecoratorModifier.Messages_gKt) && Intrinsics.areEqual(this.ToggleMessageCompanion, textFieldDecoratorModifier.ToggleMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, textFieldDecoratorModifier.IsEnabledMessageCompanion) && this.ColorUtilsCompanion == textFieldDecoratorModifier.ColorUtilsCompanion && this.IsEnabledMessage == textFieldDecoratorModifier.IsEnabledMessage && Intrinsics.areEqual(this.ColorUtils, textFieldDecoratorModifier.ColorUtils) && Intrinsics.areEqual(this.FlutterError, textFieldDecoratorModifier.FlutterError) && this.WakelockPlusApiCompanion == textFieldDecoratorModifier.WakelockPlusApiCompanion;
    }
}
