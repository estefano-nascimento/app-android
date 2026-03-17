package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text2.input.internal.TextFieldLayoutStateCache;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012,\u0010\u0012\u001a(\u0012\u0004\u0012\u00020\f\u0012\u0011\u0012\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0002\b\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0002\b\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR:\u0010 \u001a(\u0012\u0004\u0012\u00020\f\u0012\u0011\u0012\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0002\b\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u001e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010$\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldTextLayoutModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text2/input/internal/TextFieldTextLayoutModifierNode;", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "p0", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p1", "Landroidx/compose/ui/text/TextStyle;", "p2", "", "p3", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", "", "Lkotlin/ExtensionFunctionType;", "p4", "<init>", "(Landroidx/compose/foundation/text2/input/internal/TextLayoutState;Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextStyle;ZLkotlin/jvm/functions/Function2;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lkotlin/jvm/functions/Function2;", "ColorUtils", "Z", "IsEnabledMessage", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/TextStyle;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TextFieldTextLayoutModifier extends ModifierNodeElement<TextFieldTextLayoutModifierNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextStyle IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function2<Density, Function0<TextLayoutResult>, Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TransformedTextFieldState FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TextLayoutState ColorUtilsCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        TextFieldTextLayoutModifierNode textFieldTextLayoutModifierNode = (TextFieldTextLayoutModifierNode) node;
        TextLayoutState textLayoutState = this.ColorUtilsCompanion;
        TransformedTextFieldState transformedTextFieldState = this.FlutterError;
        TextStyle textStyle = this.IsEnabledMessageCompanion;
        boolean z = this.IsEnabledMessage;
        Function2<Density, Function0<TextLayoutResult>, Unit> function2 = this.ColorUtils;
        textFieldTextLayoutModifierNode.ColorUtils = textLayoutState;
        textLayoutState.ColorUtilsCompanion = function2;
        textFieldTextLayoutModifierNode.IsEnabledMessageCompanion = z;
        textFieldTextLayoutModifierNode.ColorUtils.ColorUtils.ColorUtilsCompanion(new TextFieldLayoutStateCache.NonMeasureInputs(transformedTextFieldState, textStyle, z, !z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TextFieldTextLayoutModifier(TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextStyle textStyle, boolean z, Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function2) {
        this.ColorUtilsCompanion = textLayoutState;
        this.FlutterError = transformedTextFieldState;
        this.IsEnabledMessageCompanion = textStyle;
        this.IsEnabledMessage = z;
        this.ColorUtils = function2;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new TextFieldTextLayoutModifierNode(this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextFieldTextLayoutModifier(ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int iHashCode2 = this.FlutterError.hashCode();
        int iHashCode3 = this.IsEnabledMessageCompanion.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        Function2<Density, Function0<TextLayoutResult>, Unit> function2 = this.ColorUtils;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iM) * 31) + (function2 == null ? 0 : function2.hashCode());
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextFieldTextLayoutModifier)) {
            return false;
        }
        TextFieldTextLayoutModifier textFieldTextLayoutModifier = (TextFieldTextLayoutModifier) p0;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, textFieldTextLayoutModifier.ColorUtilsCompanion) && Intrinsics.areEqual(this.FlutterError, textFieldTextLayoutModifier.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, textFieldTextLayoutModifier.IsEnabledMessageCompanion) && this.IsEnabledMessage == textFieldTextLayoutModifier.IsEnabledMessage && Intrinsics.areEqual(this.ColorUtils, textFieldTextLayoutModifier.ColorUtils);
    }
}
