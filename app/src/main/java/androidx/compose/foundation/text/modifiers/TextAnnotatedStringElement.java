package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ColorProducer;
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
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0014\u0012\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010 H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010$R\u0016\u0010'\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010%\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010*R\u0014\u0010,\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R*\u0010+\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\"\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u0017\u00101\u001a\u00020\r8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b0\u0010*R\"\u00100\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010.\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00105R\u0014\u00108\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00106\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode;", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p2", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "", "p3", "Landroidx/compose/ui/text/style/TextOverflow;", "p4", "", "p5", "", "p6", "p7", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "p8", "Landroidx/compose/ui/geometry/Rect;", "p9", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "p10", "Landroidx/compose/ui/graphics/ColorProducer;", "p11", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/ColorProducer;", "FlutterError", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "I", "IsEnabledMessage", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "ToggleMessage", "WakelockPlusApiCompanion", "WakelockPlusApi", "Messages_gKt", "Ljava/util/List;", "ToggleMessageCompanion", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/text/TextStyle;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/text/AnnotatedString;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextAnnotatedStringElement extends ModifierNodeElement<TextAnnotatedStringNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<List<Rect>, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ColorProducer FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtils;
    private final FontFamily.Resolver IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<AnnotatedString.Range<Placeholder>> WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Function1<TextLayoutResult, Unit> WakelockPlusApiCompanion;
    private final SelectionController ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final boolean ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final TextStyle WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final AnnotatedString WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        boolean z;
        TextAnnotatedStringNode textAnnotatedStringNode = (TextAnnotatedStringNode) node;
        boolean zFlutterError = textAnnotatedStringNode.FlutterError(this.FlutterError, this.WakelockPlusApiCompanioncodec2);
        AnnotatedString annotatedString = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (Intrinsics.areEqual(textAnnotatedStringNode.ICustomTabsCallback, annotatedString)) {
            z = false;
        } else {
            textAnnotatedStringNode.ICustomTabsCallback = annotatedString;
            textAnnotatedStringNode.IsEnabledMessage((TextAnnotatedStringNode.TextSubstitutionValue) null);
            z = true;
        }
        textAnnotatedStringNode.ColorUtilsCompanion(zFlutterError, z, textAnnotatedStringNode.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApi, this.ColorUtils, this.ColorUtilsCompanion, this.ToggleMessage, this.IsEnabledMessageCompanion, this.Messages_gKt), textAnnotatedStringNode.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, this.IsEnabledMessage, this.ToggleMessageCompanion));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TextAnnotatedStringElement(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1<? super TextLayoutResult, Unit> function1, int i, boolean z, int i2, int i3, List<AnnotatedString.Range<Placeholder>> list, Function1<? super List<Rect>, Unit> function12, SelectionController selectionController, ColorProducer colorProducer) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = annotatedString;
        this.WakelockPlusApiCompanioncodec2 = textStyle;
        this.IsEnabledMessageCompanion = resolver;
        this.WakelockPlusApiCompanion = function1;
        this.Messages_gKt = i;
        this.ToggleMessage = z;
        this.ColorUtilsCompanion = i2;
        this.ColorUtils = i3;
        this.WakelockPlusApi = list;
        this.IsEnabledMessage = function12;
        this.ToggleMessageCompanion = selectionController;
        this.FlutterError = colorProducer;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) p0;
        return Intrinsics.areEqual(this.FlutterError, textAnnotatedStringElement.FlutterError) && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda0, textAnnotatedStringElement.WakelockPlusApiCompanionExternalSyntheticLambda0) && Intrinsics.areEqual(this.WakelockPlusApiCompanioncodec2, textAnnotatedStringElement.WakelockPlusApiCompanioncodec2) && Intrinsics.areEqual(this.WakelockPlusApi, textAnnotatedStringElement.WakelockPlusApi) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, textAnnotatedStringElement.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApiCompanion, textAnnotatedStringElement.WakelockPlusApiCompanion) && TextOverflow.IsEnabledMessageCompanion(this.Messages_gKt, textAnnotatedStringElement.Messages_gKt) && this.ToggleMessage == textAnnotatedStringElement.ToggleMessage && this.ColorUtilsCompanion == textAnnotatedStringElement.ColorUtilsCompanion && this.ColorUtils == textAnnotatedStringElement.ColorUtils && Intrinsics.areEqual(this.IsEnabledMessage, textAnnotatedStringElement.IsEnabledMessage) && Intrinsics.areEqual(this.ToggleMessageCompanion, textAnnotatedStringElement.ToggleMessageCompanion);
    }

    public final int hashCode() {
        int iHashCode = this.WakelockPlusApiCompanionExternalSyntheticLambda0.hashCode();
        int iHashCode2 = this.WakelockPlusApiCompanioncodec2.hashCode();
        int iHashCode3 = this.IsEnabledMessageCompanion.hashCode();
        Function1<TextLayoutResult, Unit> function1 = this.WakelockPlusApiCompanion;
        int iHashCode4 = function1 != null ? function1.hashCode() : 0;
        int iIsEnabledMessage = TextOverflow.IsEnabledMessage(this.Messages_gKt);
        int iM = UByte$$ExternalSyntheticBackport0.m(this.ToggleMessage);
        int i = this.ColorUtilsCompanion;
        int i2 = this.ColorUtils;
        List<AnnotatedString.Range<Placeholder>> list = this.WakelockPlusApi;
        int iHashCode5 = list != null ? list.hashCode() : 0;
        Function1<List<Rect>, Unit> function12 = this.IsEnabledMessage;
        int iHashCode6 = function12 != null ? function12.hashCode() : 0;
        SelectionController selectionController = this.ToggleMessageCompanion;
        int iHashCode7 = selectionController != null ? selectionController.hashCode() : 0;
        ColorProducer colorProducer = this.FlutterError;
        return (((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iIsEnabledMessage) * 31) + iM) * 31) + i) * 31) + i2) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + (colorProducer != null ? colorProducer.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new TextAnnotatedStringNode(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanioncodec2, this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanion, this.Messages_gKt, this.ToggleMessage, this.ColorUtilsCompanion, this.ColorUtils, this.WakelockPlusApi, this.IsEnabledMessage, this.ToggleMessageCompanion, this.FlutterError, null);
    }

    public /* synthetic */ TextAnnotatedStringElement(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function12, SelectionController selectionController, ColorProducer colorProducer, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, textStyle, resolver, function1, i, z, i2, i3, list, function12, selectionController, colorProducer);
    }
}
