package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.foundation.text.modifiers.InlineDensity;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001a\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001dJ*\u0010\u0016\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u001fJ^\u0010!\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0014\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000fø\u0001\u0000¢\u0006\u0004\b!\u0010\"R\u0016\u0010\u0016\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u001a\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010$R(\u0010)\u001a\u0004\u0018\u00010&2\b\u0010\u0003\u001a\u0004\u0018\u00010&8\u0001@AX\u0080\u000e¢\u0006\f\n\u0004\b\u001a\u0010'\"\u0004\b!\u0010(R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010!\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0019\u00101\u001a\u00020.8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b+\u00102R\u0018\u0010,\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u00104R\u0016\u0010%\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b5\u0010$R\u0016\u0010/\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010$R\u0019\u00107\u001a\u00020\b8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b6\u0010$R\u0018\u00109\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u00108R$\u00105\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010;\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b1\u0010=R\u0016\u0010@\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010?\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p2", "Landroidx/compose/ui/text/style/TextOverflow;", "p3", "", "p4", "", "p5", "p6", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "p7", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILjava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/LayoutDirection;", "IsEnabledMessageCompanion", "(ILandroidx/compose/ui/unit/LayoutDirection;)I", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/text/MultiParagraph;", "ColorUtilsCompanion", "(JLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/MultiParagraph;", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "(Landroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "Landroidx/compose/ui/text/TextLayoutResult;", "(Landroidx/compose/ui/unit/LayoutDirection;JLandroidx/compose/ui/text/MultiParagraph;)Landroidx/compose/ui/text/TextLayoutResult;", "", "ColorUtils", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILjava/util/List;)V", "ToggleMessageCompanion", "I", "WakelockPlusApiCompanion", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/unit/Density;)V", "FlutterError", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "IsEnabledMessage", "ToggleMessage", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/foundation/text/modifiers/InlineDensity;", "Messages_gKt", "J", "WakelockPlusApi", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Ljava/util/List;", "ArtificialStackFrames", "Z", "Landroidx/compose/ui/text/TextStyle;", "_BOUNDARY", "Landroidx/compose/ui/text/AnnotatedString;", "CoroutineDebuggingKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MultiParagraphLayoutCache {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Density FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    FontFamily.Resolver IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    TextLayoutResult ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    MinLinesConstrainer ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private long WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private LayoutDirection ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    TextStyle ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private MultiParagraphIntrinsics WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private List<AnnotatedString.Range<Placeholder>> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private AnnotatedString CoroutineDebuggingKt;

    private MultiParagraphLayoutCache(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, List<AnnotatedString.Range<Placeholder>> list) {
        this.CoroutineDebuggingKt = annotatedString;
        this.ArtificialStackFrames = textStyle;
        this.IsEnabledMessage = resolver;
        this.WakelockPlusApiCodec = i;
        this.WakelockPlusApiCompanioncodec2 = z;
        this.WakelockPlusApiCompanion = i2;
        this.Messages_gKt = i3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = list;
        InlineDensity.Companion companion = InlineDensity.INSTANCE;
        this.WakelockPlusApi = InlineDensity.Companion.ColorUtilsCompanion();
        this.ColorUtilsCompanion = -1;
        this.IsEnabledMessageCompanion = -1;
    }

    public final void ColorUtils(Density density) {
        long jColorUtilsCompanion;
        Density density2 = this.FlutterError;
        if (density != null) {
            jColorUtilsCompanion = InlineDensity.IsEnabledMessage(density);
        } else {
            InlineDensity.Companion companion = InlineDensity.INSTANCE;
            jColorUtilsCompanion = InlineDensity.Companion.ColorUtilsCompanion();
        }
        if (density2 == null) {
            this.FlutterError = density;
            this.WakelockPlusApi = jColorUtilsCompanion;
        } else if (density == null || !InlineDensity.ColorUtilsCompanion(this.WakelockPlusApi, jColorUtilsCompanion)) {
            this.FlutterError = density;
            this.WakelockPlusApi = jColorUtilsCompanion;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            this.ToggleMessageCompanion = null;
        }
    }

    final TextLayoutResult IsEnabledMessageCompanion(LayoutDirection p0, long p1, MultiParagraph p2) {
        float fMin = Math.min(p2.getIsEnabledMessage().IsEnabledMessageCompanion(), p2.getWakelockPlusApiCompanion());
        AnnotatedString annotatedString = this.CoroutineDebuggingKt;
        TextStyle textStyle = this.ArtificialStackFrames;
        List<AnnotatedString.Range<Placeholder>> listEmptyList = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        int i = this.WakelockPlusApiCompanion;
        boolean z = this.WakelockPlusApiCompanioncodec2;
        int i2 = this.WakelockPlusApiCodec;
        Density density = this.FlutterError;
        Intrinsics.checkNotNull(density);
        return new TextLayoutResult(new TextLayoutInput(annotatedString, textStyle, listEmptyList, i, z, i2, density, p0, this.IsEnabledMessage, p1, (DefaultConstructorMarker) null), p2, ConstraintsKt.FlutterError(p1, IntSizeKt.FlutterError(TextDelegateKt.ColorUtilsCompanion(fMin), TextDelegateKt.ColorUtilsCompanion(p2.getColorUtils()))), null);
    }

    public final int IsEnabledMessageCompanion(int p0, LayoutDirection p1) {
        int i = this.ColorUtilsCompanion;
        int i2 = this.IsEnabledMessageCompanion;
        if (p0 == i && i != -1) {
            return i2;
        }
        int iColorUtilsCompanion = TextDelegateKt.ColorUtilsCompanion(ColorUtilsCompanion(ConstraintsKt.IsEnabledMessage(0, p0, 0, Integer.MAX_VALUE), p1).getColorUtils());
        this.ColorUtilsCompanion = p0;
        this.IsEnabledMessageCompanion = iColorUtilsCompanion;
        return iColorUtilsCompanion;
    }

    final MultiParagraphIntrinsics ColorUtilsCompanion(LayoutDirection p0) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (multiParagraphIntrinsics == null || p0 != this.ColorUtils || multiParagraphIntrinsics.ColorUtils()) {
            this.ColorUtils = p0;
            AnnotatedString annotatedString = this.CoroutineDebuggingKt;
            TextStyle textStyleColorUtils = TextStyleKt.ColorUtils(this.ArtificialStackFrames, p0);
            Density density = this.FlutterError;
            Intrinsics.checkNotNull(density);
            FontFamily.Resolver resolver = this.IsEnabledMessage;
            List<AnnotatedString.Range<Placeholder>> listEmptyList = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            multiParagraphIntrinsics = new MultiParagraphIntrinsics(annotatedString, textStyleColorUtils, listEmptyList, density, resolver);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = multiParagraphIntrinsics;
        return multiParagraphIntrinsics;
    }

    final MultiParagraph ColorUtilsCompanion(long p0, LayoutDirection p1) {
        MultiParagraphIntrinsics multiParagraphIntrinsicsColorUtilsCompanion = ColorUtilsCompanion(p1);
        long jColorUtils = LayoutUtilsKt.ColorUtils(p0, this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCodec, multiParagraphIntrinsicsColorUtilsCompanion.IsEnabledMessageCompanion());
        int iIsEnabledMessage = LayoutUtilsKt.IsEnabledMessage(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanion);
        int i = this.WakelockPlusApiCodec;
        TextOverflow.Companion companion = TextOverflow.INSTANCE;
        return new MultiParagraph(multiParagraphIntrinsicsColorUtilsCompanion, jColorUtils, iIsEnabledMessage, TextOverflow.IsEnabledMessageCompanion(i, TextOverflow.Companion.ColorUtils()), null);
    }

    public final void ColorUtils(AnnotatedString p0, TextStyle p1, FontFamily.Resolver p2, int p3, boolean p4, int p5, int p6, List<AnnotatedString.Range<Placeholder>> p7) {
        this.CoroutineDebuggingKt = p0;
        this.ArtificialStackFrames = p1;
        this.IsEnabledMessage = p2;
        this.WakelockPlusApiCodec = p3;
        this.WakelockPlusApiCompanioncodec2 = p4;
        this.WakelockPlusApiCompanion = p5;
        this.Messages_gKt = p6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p7;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.ToggleMessageCompanion = null;
    }

    public /* synthetic */ MultiParagraphLayoutCache(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, textStyle, resolver, i, z, i2, i3, list);
    }
}
