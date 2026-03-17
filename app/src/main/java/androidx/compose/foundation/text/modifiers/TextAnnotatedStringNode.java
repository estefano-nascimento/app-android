package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001YB¯\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J-\u0010\"\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'JK\u0010(\u001a\u00020\u00112\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+JV\u0010\"\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\n\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\"\u0010,J\u0013\u0010(\u001a\u00020\r*\u00020-H\u0016¢\u0006\u0004\b(\u0010.J\u0013\u0010(\u001a\u00020\r*\u00020/H\u0016¢\u0006\u0004\b(\u00100J#\u0010*\u001a\u00020\u0013*\u0002012\u0006\u0010\u0006\u001a\u0002022\u0006\u0010\b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b*\u00103J#\u0010&\u001a\u00020\u0013*\u0002012\u0006\u0010\u0006\u001a\u0002022\u0006\u0010\b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u00103J&\u00108\u001a\u000207*\u0002042\u0006\u0010\u0006\u001a\u0002052\u0006\u0010\b\u001a\u000206H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00109J#\u0010(\u001a\u00020\u0013*\u0002012\u0006\u0010\u0006\u001a\u0002022\u0006\u0010\b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u00103J#\u0010\"\u001a\u00020\u0013*\u0002012\u0006\u0010\u0006\u001a\u0002022\u0006\u0010\b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\"\u00103R\u0018\u0010\"\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010:R$\u0010*\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u0013\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010=R\u0016\u0010&\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010>R\u0014\u0010(\u001a\u00020%8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0016\u00108\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010AR\u0016\u0010B\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010AR,\u0010E\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bC\u0010DR$\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0019\u0010?\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\bE\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bB\u0010GR$\u0010J\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bK\u0010LR*\u0010N\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0M\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010DR\u0016\u0010H\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bJ\u0010OR\u0016\u0010P\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010RR/\u0010U\u001a\u0004\u0018\u00010T2\b\u0010\u0006\u001a\u0004\u0018\u00010T8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bE\u0010W\"\u0004\b8\u0010X\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p2", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "", "p3", "Landroidx/compose/ui/text/style/TextOverflow;", "p4", "", "p5", "", "p6", "p7", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "p8", "Landroidx/compose/ui/geometry/Rect;", "p9", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "p10", "Landroidx/compose/ui/graphics/ColorProducer;", "p11", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "ColorUtilsCompanion", "(ZZZZ)V", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "ColorUtils", "(Landroidx/compose/ui/unit/Density;)Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;)Z", "FlutterError", "(Landroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/ui/text/TextStyle;)Z", "(Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IIZLandroidx/compose/ui/text/font/FontFamily$Resolver;I)Z", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "", "Landroidx/compose/ui/layout/AlignmentLine;", "Ljava/util/Map;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "WakelockPlusApiCompanion", "()Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "I", "Messages_gKt", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApi", "ToggleMessage", "Landroidx/compose/ui/graphics/ColorProducer;", "ArtificialStackFrames", "Ljava/util/List;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "", "WakelockPlusApiCodec", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/text/TextStyle;", "Landroidx/compose/ui/text/AnnotatedString;", "ICustomTabsCallback", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "CoroutineDebuggingKt", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "(Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;)V", "TextSubstitutionValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextAnnotatedStringNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private List<AnnotatedString.Range<Placeholder>> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    AnnotatedString ICustomTabsCallback;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Map<AlignmentLine, Integer> FlutterError;
    private final MutableState CoroutineDebuggingKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FontFamily.Resolver ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private MultiParagraphLayoutCache ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private ColorProducer ToggleMessageCompanion;
    private Function1<? super TextLayoutResult, Unit> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Function1<? super List<Rect>, Unit> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;
    private Function1<? super List<TextLayoutResult>, Boolean> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private boolean ArtificialStackFrames;
    private TextStyle WakelockPlusApiCompanionExternalSyntheticLambda1;
    private SelectionController WakelockPlusApiCompanioncodec2;

    private TextAnnotatedStringNode(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1<? super TextLayoutResult, Unit> function1, int i, boolean z, int i2, int i3, List<AnnotatedString.Range<Placeholder>> list, Function1<? super List<Rect>, Unit> function12, SelectionController selectionController, ColorProducer colorProducer) {
        this.ICustomTabsCallback = annotatedString;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = textStyle;
        this.ColorUtils = resolver;
        this.ToggleMessage = function1;
        this.WakelockPlusApiCompanion = i;
        this.ArtificialStackFrames = z;
        this.IsEnabledMessage = i2;
        this.Messages_gKt = i3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = list;
        this.WakelockPlusApi = function12;
        this.WakelockPlusApiCompanioncodec2 = selectionController;
        this.ToggleMessageCompanion = colorProducer;
        this.CoroutineDebuggingKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MultiParagraphLayoutCache WakelockPlusApiCompanion() {
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new MultiParagraphLayoutCache(this.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ColorUtils, this.WakelockPlusApiCompanion, this.ArtificialStackFrames, this.IsEnabledMessage, this.Messages_gKt, this.WakelockPlusApiCompanionExternalSyntheticLambda0, null);
        }
        MultiParagraphLayoutCache multiParagraphLayoutCache = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(multiParagraphLayoutCache);
        return multiParagraphLayoutCache;
    }

    private final MultiParagraphLayoutCache ColorUtils(Density p0) {
        MultiParagraphLayoutCache multiParagraphLayoutCache;
        TextSubstitutionValue textSubstitutionValueWakelockPlusApi = WakelockPlusApi();
        if (textSubstitutionValueWakelockPlusApi != null && textSubstitutionValueWakelockPlusApi.ColorUtils && (multiParagraphLayoutCache = textSubstitutionValueWakelockPlusApi.IsEnabledMessage) != null) {
            multiParagraphLayoutCache.ColorUtils(p0);
            return multiParagraphLayoutCache;
        }
        MultiParagraphLayoutCache multiParagraphLayoutCacheWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        multiParagraphLayoutCacheWakelockPlusApiCompanion.ColorUtils(p0);
        return multiParagraphLayoutCacheWakelockPlusApiCompanion;
    }

    public final boolean FlutterError(ColorProducer p0, TextStyle p1) {
        boolean zAreEqual = Intrinsics.areEqual(p0, this.ToggleMessageCompanion);
        this.ToggleMessageCompanion = p0;
        if (!zAreEqual) {
            return true;
        }
        TextStyle textStyle = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        return (p1 == textStyle || p1.ColorUtils.ColorUtils(textStyle.ColorUtils)) ? false : true;
    }

    public final boolean ColorUtilsCompanion(TextStyle p0, List<AnnotatedString.Range<Placeholder>> p1, int p2, int p3, boolean p4, FontFamily.Resolver p5, int p6) {
        boolean z = !this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(p0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p0;
        if (!Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda0, p1)) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p1;
            z = true;
        }
        if (this.Messages_gKt != p2) {
            this.Messages_gKt = p2;
            z = true;
        }
        if (this.IsEnabledMessage != p3) {
            this.IsEnabledMessage = p3;
            z = true;
        }
        if (this.ArtificialStackFrames != p4) {
            this.ArtificialStackFrames = p4;
            z = true;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, p5)) {
            this.ColorUtils = p5;
            z = true;
        }
        if (TextOverflow.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, p6)) {
            return z;
        }
        this.WakelockPlusApiCompanion = p6;
        return true;
    }

    public final boolean IsEnabledMessageCompanion(Function1<? super TextLayoutResult, Unit> p0, Function1<? super List<Rect>, Unit> p1, SelectionController p2) {
        boolean z;
        if (Intrinsics.areEqual(this.ToggleMessage, p0)) {
            z = false;
        } else {
            this.ToggleMessage = p0;
            z = true;
        }
        if (!Intrinsics.areEqual(this.WakelockPlusApi, p1)) {
            this.WakelockPlusApi = p1;
            z = true;
        }
        if (Intrinsics.areEqual(this.WakelockPlusApiCompanioncodec2, p2)) {
            return z;
        }
        this.WakelockPlusApiCompanioncodec2 = p2;
        return true;
    }

    public final void ColorUtilsCompanion(boolean p0, boolean p1, boolean p2, boolean p3) {
        if (getToggleMessage()) {
            if (p1 || (p0 && this.WakelockPlusApiCodec != null)) {
                SemanticsModifierNodeKt.FlutterError(this);
            }
            if (p1 || p2 || p3) {
                WakelockPlusApiCompanion().ColorUtils(this.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ColorUtils, this.WakelockPlusApiCompanion, this.ArtificialStackFrames, this.IsEnabledMessage, this.Messages_gKt, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                LayoutModifierNodeKt.IsEnabledMessage(this);
                DrawModifierNodeKt.ColorUtilsCompanion(this);
            }
            if (p0) {
                DrawModifierNodeKt.ColorUtilsCompanion(this);
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00058\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "p1", "", "p2", "Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "p3", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/AnnotatedString;ZLandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Z", "ColorUtils", "Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "FlutterError", "Landroidx/compose/ui/text/AnnotatedString;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class TextSubstitutionValue {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        MultiParagraphLayoutCache IsEnabledMessage;
        private final AnnotatedString FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        boolean ColorUtils;
        AnnotatedString IsEnabledMessageCompanion;

        private TextSubstitutionValue(AnnotatedString annotatedString, AnnotatedString annotatedString2, boolean z, MultiParagraphLayoutCache multiParagraphLayoutCache) {
            this.FlutterError = annotatedString;
            this.IsEnabledMessageCompanion = annotatedString2;
            this.ColorUtils = z;
            this.IsEnabledMessage = multiParagraphLayoutCache;
        }

        public /* synthetic */ TextSubstitutionValue(AnnotatedString annotatedString, AnnotatedString annotatedString2, boolean z, MultiParagraphLayoutCache multiParagraphLayoutCache, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(annotatedString, annotatedString2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : multiParagraphLayoutCache);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TextSubstitutionValue(FlutterError=");
            sb.append((Object) this.FlutterError);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append((Object) this.IsEnabledMessageCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            int iHashCode = this.FlutterError.hashCode();
            int iHashCode2 = this.IsEnabledMessageCompanion.hashCode();
            int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
            MultiParagraphLayoutCache multiParagraphLayoutCache = this.IsEnabledMessage;
            return (((((iHashCode * 31) + iHashCode2) * 31) + iM) * 31) + (multiParagraphLayoutCache == null ? 0 : multiParagraphLayoutCache.hashCode());
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) p0;
            return Intrinsics.areEqual(this.FlutterError, textSubstitutionValue.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, textSubstitutionValue.IsEnabledMessageCompanion) && this.ColorUtils == textSubstitutionValue.ColorUtils && Intrinsics.areEqual(this.IsEnabledMessage, textSubstitutionValue.IsEnabledMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final TextSubstitutionValue WakelockPlusApi() {
        return (TextSubstitutionValue) this.CoroutineDebuggingKt.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Function1<? super List<TextLayoutResult>, Boolean> function1 = this.WakelockPlusApiCodec;
        if (function1 == null) {
            function1 = new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(List<TextLayoutResult> list) {
                    TextLayoutResult textLayoutResultColorUtils;
                    long jFlutterError;
                    TextLayoutResult textLayoutResult = this.ColorUtils.WakelockPlusApiCompanion().ToggleMessageCompanion;
                    if (textLayoutResult != null) {
                        AnnotatedString wakelockPlusApiCodec = textLayoutResult.getIsEnabledMessageCompanion().getWakelockPlusApiCodec();
                        TextStyle textStyle = this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        ColorProducer colorProducer = this.ColorUtils.ToggleMessageCompanion;
                        if (colorProducer != null) {
                            jFlutterError = colorProducer.IsEnabledMessageCompanion();
                        } else {
                            Color.Companion companion = Color.INSTANCE;
                            jFlutterError = Color.Companion.FlutterError();
                        }
                        textLayoutResultColorUtils = TextLayoutResult.ColorUtils(textLayoutResult, new TextLayoutInput(wakelockPlusApiCodec, TextStyle.IsEnabledMessageCompanion(textStyle, jFlutterError, 0L, null, null, null, 0L, 0L, null, 0, 0, 0L, 0, 0, 16777214), textLayoutResult.getIsEnabledMessageCompanion().WakelockPlusApi(), textLayoutResult.getIsEnabledMessageCompanion().getWakelockPlusApiCompanion(), textLayoutResult.getIsEnabledMessageCompanion().getToggleMessage(), textLayoutResult.getIsEnabledMessageCompanion().getMessages_gKt(), textLayoutResult.getIsEnabledMessageCompanion().getColorUtilsCompanion(), textLayoutResult.getIsEnabledMessageCompanion().getColorUtils(), textLayoutResult.getIsEnabledMessageCompanion().getIsEnabledMessage(), textLayoutResult.getIsEnabledMessageCompanion().getFlutterError(), (DefaultConstructorMarker) null));
                        list.add(textLayoutResultColorUtils);
                    } else {
                        textLayoutResultColorUtils = null;
                    }
                    return Boolean.valueOf(textLayoutResultColorUtils != null);
                }

                {
                    super(1);
                }
            };
            this.WakelockPlusApiCodec = function1;
        }
        SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, this.ICustomTabsCallback);
        TextSubstitutionValue textSubstitutionValueWakelockPlusApi = WakelockPlusApi();
        if (textSubstitutionValueWakelockPlusApi != null) {
            SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, textSubstitutionValueWakelockPlusApi.IsEnabledMessageCompanion);
            SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, textSubstitutionValueWakelockPlusApi.ColorUtils);
        }
        SemanticsPropertiesKt.WakelockPlusApiCompanion(semanticsPropertyReceiver, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(AnnotatedString annotatedString) {
                TextAnnotatedStringNode.ColorUtils(this.ColorUtils, annotatedString);
                return Boolean.TRUE;
            }

            {
                super(1);
            }
        });
        SemanticsPropertiesKt.ToggleMessageCompanion(semanticsPropertyReceiver, new Function1<Boolean, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$3
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(Boolean bool) {
                return IsEnabledMessage(bool.booleanValue());
            }

            public final Boolean IsEnabledMessage(boolean z) {
                if (this.ColorUtilsCompanion.WakelockPlusApi() != null) {
                    TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValueWakelockPlusApi2 = this.ColorUtilsCompanion.WakelockPlusApi();
                    if (textSubstitutionValueWakelockPlusApi2 != null) {
                        textSubstitutionValueWakelockPlusApi2.ColorUtils = z;
                    }
                    SemanticsModifierNodeKt.FlutterError(this.ColorUtilsCompanion);
                    LayoutModifierNodeKt.IsEnabledMessage(this.ColorUtilsCompanion);
                    DrawModifierNodeKt.ColorUtilsCompanion(this.ColorUtilsCompanion);
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }

            {
                super(1);
            }
        });
        SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                this.ColorUtils.IsEnabledMessage((TextAnnotatedStringNode.TextSubstitutionValue) null);
                SemanticsModifierNodeKt.FlutterError(this.ColorUtils);
                LayoutModifierNodeKt.IsEnabledMessage(this.ColorUtils);
                DrawModifierNodeKt.ColorUtilsCompanion(this.ColorUtils);
                return Boolean.TRUE;
            }

            {
                super(0);
            }
        });
        SemanticsPropertiesKt.IsEnabledMessage(semanticsPropertyReceiver, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0158  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.layout.MeasureResult IsEnabledMessage(androidx.compose.ui.layout.MeasureScope r9, androidx.compose.ui.layout.Measurable r10, long r11) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.IsEnabledMessage(androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, long):androidx.compose.ui.layout.MeasureResult");
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return TextDelegateKt.ColorUtilsCompanion(ColorUtils(intrinsicMeasureScope).ColorUtilsCompanion(intrinsicMeasureScope.getColorUtilsCompanion()).IsEnabledMessage());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return ColorUtils(intrinsicMeasureScope).IsEnabledMessageCompanion(i, intrinsicMeasureScope.getColorUtilsCompanion());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return TextDelegateKt.ColorUtilsCompanion(ColorUtils(intrinsicMeasureScope).ColorUtilsCompanion(intrinsicMeasureScope.getColorUtilsCompanion()).IsEnabledMessageCompanion());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return ColorUtils(intrinsicMeasureScope).IsEnabledMessageCompanion(i, intrinsicMeasureScope.getColorUtilsCompanion());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ee  */
    @Override // androidx.compose.ui.node.DrawModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(androidx.compose.ui.graphics.drawscope.ContentDrawScope r17) {
        /*
            Method dump skipped, instruction units count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.IsEnabledMessageCompanion(androidx.compose.ui.graphics.drawscope.ContentDrawScope):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void IsEnabledMessage(TextSubstitutionValue textSubstitutionValue) {
        this.CoroutineDebuggingKt.IsEnabledMessage(textSubstitutionValue);
    }

    public static final /* synthetic */ boolean ColorUtils(TextAnnotatedStringNode textAnnotatedStringNode, AnnotatedString annotatedString) {
        Unit unit;
        TextSubstitutionValue textSubstitutionValueWakelockPlusApi = textAnnotatedStringNode.WakelockPlusApi();
        if (textSubstitutionValueWakelockPlusApi != null) {
            if (Intrinsics.areEqual(annotatedString, textSubstitutionValueWakelockPlusApi.IsEnabledMessageCompanion)) {
                return false;
            }
            textSubstitutionValueWakelockPlusApi.IsEnabledMessageCompanion = annotatedString;
            MultiParagraphLayoutCache multiParagraphLayoutCache = textSubstitutionValueWakelockPlusApi.IsEnabledMessage;
            if (multiParagraphLayoutCache != null) {
                multiParagraphLayoutCache.ColorUtils(annotatedString, textAnnotatedStringNode.WakelockPlusApiCompanionExternalSyntheticLambda1, textAnnotatedStringNode.ColorUtils, textAnnotatedStringNode.WakelockPlusApiCompanion, textAnnotatedStringNode.ArtificialStackFrames, textAnnotatedStringNode.IsEnabledMessage, textAnnotatedStringNode.Messages_gKt, textAnnotatedStringNode.WakelockPlusApiCompanionExternalSyntheticLambda0);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            return unit != null;
        }
        TextSubstitutionValue textSubstitutionValue = new TextSubstitutionValue(textAnnotatedStringNode.ICustomTabsCallback, annotatedString, false, null, 12, null);
        MultiParagraphLayoutCache multiParagraphLayoutCache2 = new MultiParagraphLayoutCache(annotatedString, textAnnotatedStringNode.WakelockPlusApiCompanionExternalSyntheticLambda1, textAnnotatedStringNode.ColorUtils, textAnnotatedStringNode.WakelockPlusApiCompanion, textAnnotatedStringNode.ArtificialStackFrames, textAnnotatedStringNode.IsEnabledMessage, textAnnotatedStringNode.Messages_gKt, textAnnotatedStringNode.WakelockPlusApiCompanionExternalSyntheticLambda0, null);
        multiParagraphLayoutCache2.ColorUtils(textAnnotatedStringNode.WakelockPlusApiCompanion().FlutterError);
        textSubstitutionValue.IsEnabledMessage = multiParagraphLayoutCache2;
        textAnnotatedStringNode.IsEnabledMessage(textSubstitutionValue);
        return true;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final /* synthetic */ void ColorUtilsCompanion() {
        DrawModifierNode.CC.IsEnabledMessageCompanion();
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

    public /* synthetic */ TextAnnotatedStringNode(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function12, SelectionController selectionController, ColorProducer colorProducer, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, textStyle, resolver, function1, i, z, i2, i3, list, function12, selectionController, colorProducer);
    }
}
