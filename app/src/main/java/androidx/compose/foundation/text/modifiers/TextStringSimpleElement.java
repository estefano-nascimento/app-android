package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.modifiers.TextStringSimpleNode;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BS\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0019\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0017\u0010 \u001a\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010!\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010&\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode;", "", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p2", "Landroidx/compose/ui/text/style/TextOverflow;", "p3", "", "p4", "", "p5", "p6", "Landroidx/compose/ui/graphics/ColorProducer;", "p7", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "IsEnabledMessage", "Landroidx/compose/ui/graphics/ColorProducer;", "ColorUtils", "ColorUtilsCompanion", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "I", "IsEnabledMessageCompanion", "FlutterError", "ToggleMessageCompanion", "Z", "WakelockPlusApiCompanion", "Messages_gKt", "Landroidx/compose/ui/text/TextStyle;", "Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextStringSimpleElement extends ModifierNodeElement<TextStringSimpleNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;
    private final FontFamily.Resolver ColorUtilsCompanion;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ColorProducer ColorUtils;
    private final int IsEnabledMessageCompanion;
    private final TextStyle Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String ToggleMessageCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        TextStyle textStyle;
        TextStringSimpleNode textStringSimpleNode = (TextStringSimpleNode) node;
        ColorProducer colorProducer = this.ColorUtils;
        TextStyle textStyle2 = this.Messages_gKt;
        boolean zAreEqual = Intrinsics.areEqual(colorProducer, textStringSimpleNode.Messages_gKt);
        textStringSimpleNode.Messages_gKt = colorProducer;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = (zAreEqual ^ true) || !(textStyle2 == (textStyle = textStringSimpleNode.WakelockPlusApiCompanionExternalSyntheticLambda0) || textStyle2.ColorUtils.ColorUtils(textStyle.ColorUtils));
        String str = this.ToggleMessageCompanion;
        if (!Intrinsics.areEqual(textStringSimpleNode.WakelockPlusApiCompanioncodec2, str)) {
            textStringSimpleNode.WakelockPlusApiCompanioncodec2 = str;
            textStringSimpleNode.IsEnabledMessage((TextStringSimpleNode.TextSubstitutionValue) null);
            z2 = true;
        }
        TextStyle textStyle3 = this.Messages_gKt;
        int i = this.IsEnabledMessageCompanion;
        int i2 = this.IsEnabledMessage;
        boolean z4 = this.WakelockPlusApiCompanion;
        FontFamily.Resolver resolver = this.ColorUtilsCompanion;
        int i3 = this.FlutterError;
        boolean z5 = !textStringSimpleNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(textStyle3);
        textStringSimpleNode.WakelockPlusApiCompanionExternalSyntheticLambda0 = textStyle3;
        if (textStringSimpleNode.WakelockPlusApi != i) {
            textStringSimpleNode.WakelockPlusApi = i;
            z5 = true;
        }
        if (textStringSimpleNode.IsEnabledMessageCompanion != i2) {
            textStringSimpleNode.IsEnabledMessageCompanion = i2;
            z5 = true;
        }
        if (textStringSimpleNode.ToggleMessage != z4) {
            textStringSimpleNode.ToggleMessage = z4;
            z5 = true;
        }
        if (!Intrinsics.areEqual(textStringSimpleNode.IsEnabledMessage, resolver)) {
            textStringSimpleNode.IsEnabledMessage = resolver;
            z5 = true;
        }
        if (TextOverflow.IsEnabledMessageCompanion(textStringSimpleNode.ToggleMessageCompanion, i3)) {
            z = z5;
        } else {
            textStringSimpleNode.ToggleMessageCompanion = i3;
        }
        if (textStringSimpleNode.getToggleMessage()) {
            if (z2 || (z3 && textStringSimpleNode.WakelockPlusApiCompanion != null)) {
                SemanticsModifierNodeKt.FlutterError(textStringSimpleNode);
            }
            if (z2 || z) {
                textStringSimpleNode.ColorUtils().ColorUtils(textStringSimpleNode.WakelockPlusApiCompanioncodec2, textStringSimpleNode.WakelockPlusApiCompanionExternalSyntheticLambda0, textStringSimpleNode.IsEnabledMessage, textStringSimpleNode.ToggleMessageCompanion, textStringSimpleNode.ToggleMessage, textStringSimpleNode.IsEnabledMessageCompanion, textStringSimpleNode.WakelockPlusApi);
                LayoutModifierNodeKt.IsEnabledMessage(textStringSimpleNode);
                DrawModifierNodeKt.ColorUtilsCompanion(textStringSimpleNode);
            }
            if (z3) {
                DrawModifierNodeKt.ColorUtilsCompanion(textStringSimpleNode);
            }
        }
    }

    private TextStringSimpleElement(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, ColorProducer colorProducer) {
        this.ToggleMessageCompanion = str;
        this.Messages_gKt = textStyle;
        this.ColorUtilsCompanion = resolver;
        this.FlutterError = i;
        this.WakelockPlusApiCompanion = z;
        this.IsEnabledMessage = i2;
        this.IsEnabledMessageCompanion = i3;
        this.ColorUtils = colorProducer;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) p0;
        return Intrinsics.areEqual(this.ColorUtils, textStringSimpleElement.ColorUtils) && Intrinsics.areEqual(this.ToggleMessageCompanion, textStringSimpleElement.ToggleMessageCompanion) && Intrinsics.areEqual(this.Messages_gKt, textStringSimpleElement.Messages_gKt) && Intrinsics.areEqual(this.ColorUtilsCompanion, textStringSimpleElement.ColorUtilsCompanion) && TextOverflow.IsEnabledMessageCompanion(this.FlutterError, textStringSimpleElement.FlutterError) && this.WakelockPlusApiCompanion == textStringSimpleElement.WakelockPlusApiCompanion && this.IsEnabledMessage == textStringSimpleElement.IsEnabledMessage && this.IsEnabledMessageCompanion == textStringSimpleElement.IsEnabledMessageCompanion;
    }

    public final int hashCode() {
        int iHashCode = this.ToggleMessageCompanion.hashCode();
        int iHashCode2 = this.Messages_gKt.hashCode();
        int iHashCode3 = this.ColorUtilsCompanion.hashCode();
        int iIsEnabledMessage = TextOverflow.IsEnabledMessage(this.FlutterError);
        int iM = UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApiCompanion);
        int i = this.IsEnabledMessage;
        int i2 = this.IsEnabledMessageCompanion;
        ColorProducer colorProducer = this.ColorUtils;
        return (((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iIsEnabledMessage) * 31) + iM) * 31) + i) * 31) + i2) * 31) + (colorProducer != null ? colorProducer.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new TextStringSimpleNode(this.ToggleMessageCompanion, this.Messages_gKt, this.ColorUtilsCompanion, this.FlutterError, this.WakelockPlusApiCompanion, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtils, null);
    }

    public /* synthetic */ TextStringSimpleElement(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, ColorProducer colorProducer, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textStyle, resolver, i, z, i2, i3, colorProducer);
    }
}
