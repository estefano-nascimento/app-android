package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0014\u0012\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010 H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'R\u0016\u0010*\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010(\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010+\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010.R*\u0010/\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\"\u00102\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0017\u00103\u001a\u00020\r8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b2\u0010.R\"\u00104\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00101\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00106\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00108R\u0014\u00109\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringNode;", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p2", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "", "p3", "Landroidx/compose/ui/text/style/TextOverflow;", "p4", "", "p5", "", "p6", "p7", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "p8", "Landroidx/compose/ui/geometry/Rect;", "p9", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "p10", "Landroidx/compose/ui/graphics/ColorProducer;", "p11", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/ColorProducer;", "IsEnabledMessageCompanion", "FlutterError", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "ColorUtils", "I", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApiCompanion", "ToggleMessage", "Messages_gKt", "ToggleMessageCompanion", "Ljava/util/List;", "WakelockPlusApi", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "Z", "WakelockPlusApiCodec", "Landroidx/compose/ui/text/TextStyle;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/text/AnnotatedString;", "ArtificialStackFrames"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SelectableTextAnnotatedStringElement extends ModifierNodeElement<SelectableTextAnnotatedStringNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ColorProducer IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FontFamily.Resolver ColorUtils;
    private final Function1<List<Rect>, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int Messages_gKt;
    private final List<AnnotatedString.Range<Placeholder>> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SelectionController WakelockPlusApiCompanion;
    private final TextStyle WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Function1<TextLayoutResult, Unit> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final AnnotatedString ArtificialStackFrames;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        boolean z;
        SelectableTextAnnotatedStringNode selectableTextAnnotatedStringNode = (SelectableTextAnnotatedStringNode) node;
        AnnotatedString annotatedString = this.ArtificialStackFrames;
        TextStyle textStyle = this.WakelockPlusApiCodec;
        List<AnnotatedString.Range<Placeholder>> list = this.ToggleMessageCompanion;
        int i = this.FlutterError;
        int i2 = this.ColorUtilsCompanion;
        boolean z2 = this.WakelockPlusApi;
        FontFamily.Resolver resolver = this.ColorUtils;
        int i3 = this.Messages_gKt;
        Function1<TextLayoutResult, Unit> function1 = this.ToggleMessage;
        Function1<List<Rect>, Unit> function12 = this.IsEnabledMessage;
        SelectionController selectionController = this.WakelockPlusApiCompanion;
        ColorProducer colorProducer = this.IsEnabledMessageCompanion;
        TextAnnotatedStringNode textAnnotatedStringNode = selectableTextAnnotatedStringNode.ColorUtilsCompanion;
        boolean zFlutterError = textAnnotatedStringNode.FlutterError(colorProducer, textStyle);
        TextAnnotatedStringNode textAnnotatedStringNode2 = selectableTextAnnotatedStringNode.ColorUtilsCompanion;
        if (Intrinsics.areEqual(textAnnotatedStringNode2.ICustomTabsCallback, annotatedString)) {
            z = false;
        } else {
            textAnnotatedStringNode2.ICustomTabsCallback = annotatedString;
            textAnnotatedStringNode2.IsEnabledMessage((TextAnnotatedStringNode.TextSubstitutionValue) null);
            z = true;
        }
        textAnnotatedStringNode.ColorUtilsCompanion(zFlutterError, z, selectableTextAnnotatedStringNode.ColorUtilsCompanion.ColorUtilsCompanion(textStyle, list, i, i2, z2, resolver, i3), selectableTextAnnotatedStringNode.ColorUtilsCompanion.IsEnabledMessageCompanion(function1, function12, selectionController));
        selectableTextAnnotatedStringNode.ColorUtils = selectionController;
        LayoutModifierNodeKt.IsEnabledMessage(selectableTextAnnotatedStringNode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SelectableTextAnnotatedStringElement(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1<? super TextLayoutResult, Unit> function1, int i, boolean z, int i2, int i3, List<AnnotatedString.Range<Placeholder>> list, Function1<? super List<Rect>, Unit> function12, SelectionController selectionController, ColorProducer colorProducer) {
        this.ArtificialStackFrames = annotatedString;
        this.WakelockPlusApiCodec = textStyle;
        this.ColorUtils = resolver;
        this.ToggleMessage = function1;
        this.Messages_gKt = i;
        this.WakelockPlusApi = z;
        this.ColorUtilsCompanion = i2;
        this.FlutterError = i3;
        this.ToggleMessageCompanion = list;
        this.IsEnabledMessage = function12;
        this.WakelockPlusApiCompanion = selectionController;
        this.IsEnabledMessageCompanion = colorProducer;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, selectableTextAnnotatedStringElement.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ArtificialStackFrames, selectableTextAnnotatedStringElement.ArtificialStackFrames) && Intrinsics.areEqual(this.WakelockPlusApiCodec, selectableTextAnnotatedStringElement.WakelockPlusApiCodec) && Intrinsics.areEqual(this.ToggleMessageCompanion, selectableTextAnnotatedStringElement.ToggleMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, selectableTextAnnotatedStringElement.ColorUtils) && Intrinsics.areEqual(this.ToggleMessage, selectableTextAnnotatedStringElement.ToggleMessage) && TextOverflow.IsEnabledMessageCompanion(this.Messages_gKt, selectableTextAnnotatedStringElement.Messages_gKt) && this.WakelockPlusApi == selectableTextAnnotatedStringElement.WakelockPlusApi && this.ColorUtilsCompanion == selectableTextAnnotatedStringElement.ColorUtilsCompanion && this.FlutterError == selectableTextAnnotatedStringElement.FlutterError && Intrinsics.areEqual(this.IsEnabledMessage, selectableTextAnnotatedStringElement.IsEnabledMessage) && Intrinsics.areEqual(this.WakelockPlusApiCompanion, selectableTextAnnotatedStringElement.WakelockPlusApiCompanion);
    }

    public final int hashCode() {
        int iHashCode = this.ArtificialStackFrames.hashCode();
        int iHashCode2 = this.WakelockPlusApiCodec.hashCode();
        int iHashCode3 = this.ColorUtils.hashCode();
        Function1<TextLayoutResult, Unit> function1 = this.ToggleMessage;
        int iHashCode4 = function1 != null ? function1.hashCode() : 0;
        int iIsEnabledMessage = TextOverflow.IsEnabledMessage(this.Messages_gKt);
        int iM = UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApi);
        int i = this.ColorUtilsCompanion;
        int i2 = this.FlutterError;
        List<AnnotatedString.Range<Placeholder>> list = this.ToggleMessageCompanion;
        int iHashCode5 = list != null ? list.hashCode() : 0;
        Function1<List<Rect>, Unit> function12 = this.IsEnabledMessage;
        int iHashCode6 = function12 != null ? function12.hashCode() : 0;
        SelectionController selectionController = this.WakelockPlusApiCompanion;
        int iHashCode7 = selectionController != null ? selectionController.hashCode() : 0;
        ColorProducer colorProducer = this.IsEnabledMessageCompanion;
        return (((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iIsEnabledMessage) * 31) + iM) * 31) + i) * 31) + i2) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + (colorProducer != null ? colorProducer.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new SelectableTextAnnotatedStringNode(this.ArtificialStackFrames, this.WakelockPlusApiCodec, this.ColorUtils, this.ToggleMessage, this.Messages_gKt, this.WakelockPlusApi, this.ColorUtilsCompanion, this.FlutterError, this.ToggleMessageCompanion, this.IsEnabledMessage, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectableTextAnnotatedStringElement(ArtificialStackFrames=");
        sb.append((Object) this.ArtificialStackFrames);
        sb.append(", WakelockPlusApiCodec=");
        sb.append(this.WakelockPlusApiCodec);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", ToggleMessage=");
        sb.append(this.ToggleMessage);
        sb.append(", Messages_gKt=");
        sb.append((Object) TextOverflow.IsEnabledMessageCompanion(this.Messages_gKt));
        sb.append(", WakelockPlusApi=");
        sb.append(this.WakelockPlusApi);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ToggleMessageCompanion=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ SelectableTextAnnotatedStringElement(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function12, SelectionController selectionController, ColorProducer colorProducer, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, textStyle, resolver, function1, i, z, i2, i3, list, function12, selectionController, colorProducer);
    }
}
