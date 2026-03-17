package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.foundation.text.modifiers.MinLinesConstrainer;
import androidx.compose.foundation.text.modifiers.TextStringSimpleNode;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Paragraph;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001GBS\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u0018\u001a\u00020\u001b*\u00020\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ\u0013\u0010\u0018\u001a\u00020\u001b*\u00020\u001dH\u0016¢\u0006\u0004\b\u0018\u0010\u001eJ#\u0010!\u001a\u00020\u000f*\u00020\u001f2\u0006\u0010\u0006\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b!\u0010\"J#\u0010#\u001a\u00020\u000f*\u00020\u001f2\u0006\u0010\u0006\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010\"J&\u0010(\u001a\u00020'*\u00020$2\u0006\u0010\u0006\u001a\u00020%2\u0006\u0010\b\u001a\u00020&H\u0016ø\u0001\u0000¢\u0006\u0004\b(\u0010)J#\u0010\u0018\u001a\u00020\u000f*\u00020\u001f2\u0006\u0010\u0006\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\"J#\u0010*\u001a\u00020\u000f*\u00020\u001f2\u0006\u0010\u0006\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b*\u0010\"R\u0018\u0010*\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u0010!\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u000f\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010(\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00101R\u0014\u0010#\u001a\u00020\u00178CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u00102R\u0016\u0010\u0018\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u00103R\u0016\u00104\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u00103R\u0019\u0010+\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b#\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u00105R*\u0010;\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020908\u0012\u0004\u0012\u00020\r\u0018\u0001078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u0010:R\u0016\u0010<\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b6\u0010>R\u0016\u0010A\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b;\u0010@R/\u0010F\u001a\u0004\u0018\u00010B2\b\u0010\u0006\u001a\u0004\u0018\u00010B8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010C\u001a\u0004\b+\u0010D\"\u0004\b(\u0010E\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p2", "Landroidx/compose/ui/text/style/TextOverflow;", "p3", "", "p4", "", "p5", "p6", "Landroidx/compose/ui/graphics/ColorProducer;", "p7", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;)Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "FlutterError", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "ColorUtils", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "ColorUtilsCompanion", "ToggleMessageCompanion", "Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "", "Landroidx/compose/ui/layout/AlignmentLine;", "WakelockPlusApiCodec", "Ljava/util/Map;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "()Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "I", "WakelockPlusApi", "Landroidx/compose/ui/graphics/ColorProducer;", "Messages_gKt", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApiCompanion", "ToggleMessage", "Z", "Landroidx/compose/ui/text/TextStyle;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Ljava/lang/String;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode$TextSubstitutionValue;", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode$TextSubstitutionValue;", "(Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode$TextSubstitutionValue;)V", "ArtificialStackFrames", "TextSubstitutionValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextStringSimpleNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    FontFamily.Resolver IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    ColorProducer Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    TextStyle WakelockPlusApiCompanionExternalSyntheticLambda0;
    boolean ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private ParagraphLayoutCache ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    Function1<? super List<TextLayoutResult>, Boolean> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private Map<AlignmentLine, Integer> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    String WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final MutableState ArtificialStackFrames;

    private TextStringSimpleNode(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, ColorProducer colorProducer) {
        this.WakelockPlusApiCompanioncodec2 = str;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = textStyle;
        this.IsEnabledMessage = resolver;
        this.ToggleMessageCompanion = i;
        this.ToggleMessage = z;
        this.IsEnabledMessageCompanion = i2;
        this.WakelockPlusApi = i3;
        this.Messages_gKt = colorProducer;
        this.ArtificialStackFrames = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ParagraphLayoutCache ColorUtils() {
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new ParagraphLayoutCache(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.IsEnabledMessage, this.ToggleMessageCompanion, this.ToggleMessage, this.IsEnabledMessageCompanion, this.WakelockPlusApi, null);
        }
        ParagraphLayoutCache paragraphLayoutCache = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(paragraphLayoutCache);
        return paragraphLayoutCache;
    }

    private final ParagraphLayoutCache IsEnabledMessageCompanion(Density p0) {
        ParagraphLayoutCache paragraphLayoutCache;
        TextSubstitutionValue textSubstitutionValueToggleMessageCompanion = ToggleMessageCompanion();
        if (textSubstitutionValueToggleMessageCompanion != null && textSubstitutionValueToggleMessageCompanion.IsEnabledMessage && (paragraphLayoutCache = textSubstitutionValueToggleMessageCompanion.IsEnabledMessageCompanion) != null) {
            paragraphLayoutCache.ColorUtils(p0);
            return paragraphLayoutCache;
        }
        ParagraphLayoutCache paragraphLayoutCacheColorUtils = ColorUtils();
        paragraphLayoutCacheColorUtils.ColorUtils(p0);
        return paragraphLayoutCacheColorUtils;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00058\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0015\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode$TextSubstitutionValue;", "", "", "p0", "p1", "", "p2", "Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "p3", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "IsEnabledMessage", "ColorUtils", "Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class TextSubstitutionValue {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        ParagraphLayoutCache IsEnabledMessageCompanion;
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        boolean IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        String ColorUtils;

        private TextSubstitutionValue(String str, String str2, boolean z, ParagraphLayoutCache paragraphLayoutCache) {
            this.ColorUtilsCompanion = str;
            this.ColorUtils = str2;
            this.IsEnabledMessage = z;
            this.IsEnabledMessageCompanion = paragraphLayoutCache;
        }

        public /* synthetic */ TextSubstitutionValue(String str, String str2, boolean z, ParagraphLayoutCache paragraphLayoutCache, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : paragraphLayoutCache);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TextSubstitutionValue(ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int iHashCode2 = this.ColorUtils.hashCode();
            int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
            ParagraphLayoutCache paragraphLayoutCache = this.IsEnabledMessageCompanion;
            return (((((iHashCode * 31) + iHashCode2) * 31) + iM) * 31) + (paragraphLayoutCache == null ? 0 : paragraphLayoutCache.hashCode());
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) p0;
            return Intrinsics.areEqual(this.ColorUtilsCompanion, textSubstitutionValue.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, textSubstitutionValue.ColorUtils) && this.IsEnabledMessage == textSubstitutionValue.IsEnabledMessage && Intrinsics.areEqual(this.IsEnabledMessageCompanion, textSubstitutionValue.IsEnabledMessageCompanion);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final TextSubstitutionValue ToggleMessageCompanion() {
        return (TextSubstitutionValue) this.ArtificialStackFrames.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Function1<? super List<TextLayoutResult>, Boolean> function1 = this.WakelockPlusApiCompanion;
        if (function1 == null) {
            function1 = new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$1
                /* JADX WARN: Removed duplicated region for block: B:8:0x0041  */
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Boolean invoke(java.util.List<androidx.compose.ui.text.TextLayoutResult> r37) {
                    /*
                        Method dump skipped, instruction units count: 223
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$1.invoke(java.util.List):java.lang.Boolean");
                }

                {
                    super(1);
                }
            };
            this.WakelockPlusApiCompanion = function1;
        }
        SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, new AnnotatedString(this.WakelockPlusApiCompanioncodec2, null, null, 6, null));
        TextSubstitutionValue textSubstitutionValueToggleMessageCompanion = ToggleMessageCompanion();
        if (textSubstitutionValueToggleMessageCompanion != null) {
            SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, textSubstitutionValueToggleMessageCompanion.IsEnabledMessage);
            SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, new AnnotatedString(textSubstitutionValueToggleMessageCompanion.ColorUtils, null, null, 6, null));
        }
        SemanticsPropertiesKt.WakelockPlusApiCompanion(semanticsPropertyReceiver, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(AnnotatedString annotatedString) {
                TextStringSimpleNode.ColorUtilsCompanion(this.ColorUtilsCompanion, annotatedString.getColorUtils());
                return Boolean.TRUE;
            }

            {
                super(1);
            }
        });
        SemanticsPropertiesKt.ToggleMessageCompanion(semanticsPropertyReceiver, new Function1<Boolean, Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$3
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(Boolean bool) {
                return FlutterError(bool.booleanValue());
            }

            public final Boolean FlutterError(boolean z) {
                if (this.ColorUtilsCompanion.ToggleMessageCompanion() != null) {
                    TextStringSimpleNode.TextSubstitutionValue textSubstitutionValueToggleMessageCompanion2 = this.ColorUtilsCompanion.ToggleMessageCompanion();
                    if (textSubstitutionValueToggleMessageCompanion2 != null) {
                        textSubstitutionValueToggleMessageCompanion2.IsEnabledMessage = z;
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
        SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                this.ColorUtilsCompanion.IsEnabledMessage((TextStringSimpleNode.TextSubstitutionValue) null);
                SemanticsModifierNodeKt.FlutterError(this.ColorUtilsCompanion);
                LayoutModifierNodeKt.IsEnabledMessage(this.ColorUtilsCompanion);
                DrawModifierNodeKt.ColorUtilsCompanion(this.ColorUtilsCompanion);
                return Boolean.TRUE;
            }

            {
                super(0);
            }
        });
        SemanticsPropertiesKt.IsEnabledMessage(semanticsPropertyReceiver, function1);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        ParagraphIntrinsics paragraphIntrinsics;
        ParagraphLayoutCache paragraphLayoutCacheIsEnabledMessageCompanion = IsEnabledMessageCompanion(measureScope);
        LayoutDirection layoutDirectionIsEnabledMessageCompanion = measureScope.getColorUtilsCompanion();
        boolean z = true;
        if (paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0 > 1) {
            MinLinesConstrainer.Companion companion = MinLinesConstrainer.INSTANCE;
            MinLinesConstrainer minLinesConstrainer = paragraphLayoutCacheIsEnabledMessageCompanion.ToggleMessageCompanion;
            TextStyle textStyle = paragraphLayoutCacheIsEnabledMessageCompanion._CREATION;
            Density density = paragraphLayoutCacheIsEnabledMessageCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(density);
            MinLinesConstrainer minLinesConstrainerIsEnabledMessageCompanion = MinLinesConstrainer.Companion.IsEnabledMessageCompanion(minLinesConstrainer, layoutDirectionIsEnabledMessageCompanion, textStyle, density, paragraphLayoutCacheIsEnabledMessageCompanion.IsEnabledMessage);
            paragraphLayoutCacheIsEnabledMessageCompanion.ToggleMessageCompanion = minLinesConstrainerIsEnabledMessageCompanion;
            j = minLinesConstrainerIsEnabledMessageCompanion.ColorUtilsCompanion(j, paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        Paragraph paragraph = paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCodec;
        boolean z2 = false;
        if (paragraph != null && (paragraphIntrinsics = paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2) != null && !paragraphIntrinsics.ColorUtils() && layoutDirectionIsEnabledMessageCompanion == paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCompanion && (Constraints.IsEnabledMessage(j, paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1) || (Constraints.WakelockPlusApiCompanion(j) == Constraints.WakelockPlusApiCompanion(paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1) && Constraints.Messages_gKt(j) >= paragraph.FlutterError() && !paragraph.IsEnabledMessageCompanion()))) {
            if (!Constraints.IsEnabledMessage(j, paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
                Paragraph paragraph2 = paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCodec;
                Intrinsics.checkNotNull(paragraph2);
                paragraphLayoutCacheIsEnabledMessageCompanion.Messages_gKt = ConstraintsKt.FlutterError(j, IntSizeKt.FlutterError(TextDelegateKt.ColorUtilsCompanion(Math.min(paragraph2.ToggleMessageCompanion(), paragraph2.WakelockPlusApiCompanion())), TextDelegateKt.ColorUtilsCompanion(paragraph2.FlutterError())));
                int i = paragraphLayoutCacheIsEnabledMessageCompanion.ArtificialStackFrames;
                TextOverflow.Companion companion2 = TextOverflow.INSTANCE;
                if (TextOverflow.IsEnabledMessageCompanion(i, TextOverflow.Companion.IsEnabledMessage()) || (IntSize.ColorUtilsCompanion(r5) >= paragraph2.WakelockPlusApiCompanion() && IntSize.IsEnabledMessageCompanion(r5) >= paragraph2.FlutterError())) {
                    z = false;
                }
                paragraphLayoutCacheIsEnabledMessageCompanion.FlutterError = z;
                paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
            }
            z = false;
        } else {
            Paragraph paragraphIsEnabledMessage = paragraphLayoutCacheIsEnabledMessageCompanion.IsEnabledMessage(j, layoutDirectionIsEnabledMessageCompanion);
            paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
            paragraphLayoutCacheIsEnabledMessageCompanion.Messages_gKt = ConstraintsKt.FlutterError(j, IntSizeKt.FlutterError(TextDelegateKt.ColorUtilsCompanion(paragraphIsEnabledMessage.WakelockPlusApiCompanion()), TextDelegateKt.ColorUtilsCompanion(paragraphIsEnabledMessage.FlutterError())));
            int i2 = paragraphLayoutCacheIsEnabledMessageCompanion.ArtificialStackFrames;
            TextOverflow.Companion companion3 = TextOverflow.INSTANCE;
            if (!TextOverflow.IsEnabledMessageCompanion(i2, TextOverflow.Companion.IsEnabledMessage()) && (IntSize.ColorUtilsCompanion(r11) < paragraphIsEnabledMessage.WakelockPlusApiCompanion() || IntSize.IsEnabledMessageCompanion(r11) < paragraphIsEnabledMessage.FlutterError())) {
                z2 = true;
            }
            paragraphLayoutCacheIsEnabledMessageCompanion.FlutterError = z2;
            paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCodec = paragraphIsEnabledMessage;
        }
        ParagraphIntrinsics paragraphIntrinsics2 = paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2;
        if (paragraphIntrinsics2 != null) {
            paragraphIntrinsics2.ColorUtils();
        }
        Unit unit = Unit.INSTANCE;
        Paragraph paragraph3 = paragraphLayoutCacheIsEnabledMessageCompanion.WakelockPlusApiCodec;
        Intrinsics.checkNotNull(paragraph3);
        long j2 = paragraphLayoutCacheIsEnabledMessageCompanion.Messages_gKt;
        if (z) {
            LayoutModifierNodeKt.FlutterError(this);
            LinkedHashMap linkedHashMap = this.FlutterError;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AlignmentLineKt.IsEnabledMessage(), Integer.valueOf(MathKt.roundToInt(paragraph3.IsEnabledMessage())));
            linkedHashMap.put(AlignmentLineKt.ColorUtilsCompanion(), Integer.valueOf(MathKt.roundToInt(paragraph3.ColorUtilsCompanion())));
            this.FlutterError = linkedHashMap;
        }
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(LayoutUtilsKt.IsEnabledMessageCompanion(Constraints.FlutterError, IntSize.ColorUtilsCompanion(j2), IntSize.IsEnabledMessageCompanion(j2)));
        int iColorUtilsCompanion = IntSize.ColorUtilsCompanion(j2);
        int iIsEnabledMessageCompanion = IntSize.IsEnabledMessageCompanion(j2);
        Map<AlignmentLine, Integer> map = this.FlutterError;
        Intrinsics.checkNotNull(map);
        return measureScope.IsEnabledMessage(iColorUtilsCompanion, iIsEnabledMessageCompanion, map, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtilsCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, 0, 0, 0.0f);
            }

            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return TextDelegateKt.ColorUtilsCompanion(IsEnabledMessageCompanion(intrinsicMeasureScope).FlutterError(intrinsicMeasureScope.getColorUtilsCompanion()).IsEnabledMessage());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return IsEnabledMessageCompanion(intrinsicMeasureScope).ColorUtils(i, intrinsicMeasureScope.getColorUtilsCompanion());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return TextDelegateKt.ColorUtilsCompanion(IsEnabledMessageCompanion(intrinsicMeasureScope).FlutterError(intrinsicMeasureScope.getColorUtilsCompanion()).IsEnabledMessageCompanion());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return IsEnabledMessageCompanion(intrinsicMeasureScope).ColorUtils(i, intrinsicMeasureScope.getColorUtilsCompanion());
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
        long jFlutterError;
        if (getToggleMessage()) {
            Paragraph paragraph = ColorUtils().WakelockPlusApiCodec;
            if (paragraph == null) {
                throw new IllegalArgumentException("no paragraph".toString());
            }
            Canvas canvasIsEnabledMessageCompanion = contentDrawScope.getFlutterError().IsEnabledMessageCompanion();
            boolean z = ColorUtils().FlutterError;
            if (z) {
                float fColorUtilsCompanion = IntSize.ColorUtilsCompanion(ColorUtils().Messages_gKt);
                float fIsEnabledMessageCompanion = IntSize.IsEnabledMessageCompanion(ColorUtils().Messages_gKt);
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                Rect rectColorUtilsCompanion = RectKt.ColorUtilsCompanion(Offset.Companion.IsEnabledMessageCompanion(), SizeKt.ColorUtils(fColorUtilsCompanion, fIsEnabledMessageCompanion));
                canvasIsEnabledMessageCompanion.IsEnabledMessage();
                Canvas.CC.IsEnabledMessageCompanion(canvasIsEnabledMessageCompanion, rectColorUtilsCompanion);
            }
            try {
                TextDecoration wakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.getWakelockPlusApiCompanionExternalSyntheticLambda1();
                if (wakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
                    TextDecoration.Companion companion2 = TextDecoration.INSTANCE;
                    wakelockPlusApiCompanionExternalSyntheticLambda1 = TextDecoration.Companion.ColorUtils();
                }
                TextDecoration textDecoration = wakelockPlusApiCompanionExternalSyntheticLambda1;
                Shadow wakelockPlusApiCompanioncodec2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.getWakelockPlusApiCompanioncodec2();
                if (wakelockPlusApiCompanioncodec2 == null) {
                    Shadow.Companion companion3 = Shadow.INSTANCE;
                    wakelockPlusApiCompanioncodec2 = Shadow.Companion.IsEnabledMessage();
                }
                Shadow shadow = wakelockPlusApiCompanioncodec2;
                Fill colorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.getColorUtilsCompanion();
                if (colorUtilsCompanion == null) {
                    colorUtilsCompanion = Fill.INSTANCE;
                }
                DrawStyle drawStyle = colorUtilsCompanion;
                Brush brushFlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.WakelockPlusApiCodec.FlutterError();
                if (brushFlutterError != null) {
                    Paragraph.CC.FlutterError(paragraph, canvasIsEnabledMessageCompanion, brushFlutterError, this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.WakelockPlusApiCodec.getColorUtilsCompanion(), shadow, textDecoration, drawStyle);
                } else {
                    ColorProducer colorProducer = this.Messages_gKt;
                    if (colorProducer != null) {
                        jFlutterError = colorProducer.IsEnabledMessageCompanion();
                    } else {
                        Color.Companion companion4 = Color.INSTANCE;
                        jFlutterError = Color.Companion.FlutterError();
                    }
                    Color.Companion companion5 = Color.INSTANCE;
                    if (jFlutterError == Color.Companion.FlutterError()) {
                        long isEnabledMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.WakelockPlusApiCodec.getIsEnabledMessageCompanion();
                        Color.Companion companion6 = Color.INSTANCE;
                        if (isEnabledMessageCompanion == Color.Companion.FlutterError()) {
                            Color.Companion companion7 = Color.INSTANCE;
                            jFlutterError = Color.Companion.IsEnabledMessageCompanion();
                        } else {
                            jFlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.WakelockPlusApiCodec.getIsEnabledMessageCompanion();
                        }
                    }
                    Paragraph.CC.IsEnabledMessage(paragraph, canvasIsEnabledMessageCompanion, jFlutterError, shadow, textDecoration, drawStyle);
                }
            } finally {
                if (z) {
                    canvasIsEnabledMessageCompanion.ColorUtilsCompanion();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void IsEnabledMessage(TextSubstitutionValue textSubstitutionValue) {
        this.ArtificialStackFrames.IsEnabledMessage(textSubstitutionValue);
    }

    public static final /* synthetic */ boolean ColorUtilsCompanion(TextStringSimpleNode textStringSimpleNode, String str) {
        Unit unit;
        TextSubstitutionValue textSubstitutionValueToggleMessageCompanion = textStringSimpleNode.ToggleMessageCompanion();
        if (textSubstitutionValueToggleMessageCompanion != null) {
            if (Intrinsics.areEqual(str, textSubstitutionValueToggleMessageCompanion.ColorUtils)) {
                return false;
            }
            textSubstitutionValueToggleMessageCompanion.ColorUtils = str;
            ParagraphLayoutCache paragraphLayoutCache = textSubstitutionValueToggleMessageCompanion.IsEnabledMessageCompanion;
            if (paragraphLayoutCache != null) {
                paragraphLayoutCache.ColorUtils(str, textStringSimpleNode.WakelockPlusApiCompanionExternalSyntheticLambda0, textStringSimpleNode.IsEnabledMessage, textStringSimpleNode.ToggleMessageCompanion, textStringSimpleNode.ToggleMessage, textStringSimpleNode.IsEnabledMessageCompanion, textStringSimpleNode.WakelockPlusApi);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            return unit != null;
        }
        TextSubstitutionValue textSubstitutionValue = new TextSubstitutionValue(textStringSimpleNode.WakelockPlusApiCompanioncodec2, str, false, null, 12, null);
        ParagraphLayoutCache paragraphLayoutCache2 = new ParagraphLayoutCache(str, textStringSimpleNode.WakelockPlusApiCompanionExternalSyntheticLambda0, textStringSimpleNode.IsEnabledMessage, textStringSimpleNode.ToggleMessageCompanion, textStringSimpleNode.ToggleMessage, textStringSimpleNode.IsEnabledMessageCompanion, textStringSimpleNode.WakelockPlusApi, null);
        paragraphLayoutCache2.ColorUtils(textStringSimpleNode.ColorUtils().IsEnabledMessageCompanion);
        textSubstitutionValue.IsEnabledMessageCompanion = paragraphLayoutCache2;
        textStringSimpleNode.IsEnabledMessage(textSubstitutionValue);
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

    public /* synthetic */ TextStringSimpleNode(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, ColorProducer colorProducer, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textStyle, resolver, i, z, i2, i3, colorProducer);
    }
}
