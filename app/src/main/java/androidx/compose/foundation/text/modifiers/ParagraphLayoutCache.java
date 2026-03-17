package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.foundation.text.modifiers.InlineDensity;
import androidx.compose.ui.text.Paragraph;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.ParagraphKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics_androidKt;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001cJH\u0010\u0012\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u001dR\u0016\u0010\u0012\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR(\u0010%\u001a\u0004\u0018\u00010\"2\b\u0010\u0003\u001a\u0004\u0018\u00010\"8\u0001@AX\u0080\u000e¢\u0006\f\n\u0004\b\u0012\u0010#\"\u0004\b\u0012\u0010$R\u0016\u0010\u0019\u001a\u00020\n8\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010(R\u0019\u0010-\u001a\u00020*8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b+\u0010,R\u0019\u0010/\u001a\u00020.8\u0001@\u0000X\u0081\fø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u0010,R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u00101R\u0016\u00103\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001fR\u0016\u00104\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001fR\u0019\u00105\u001a\u00020\b8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b/\u0010\u001fR\u0018\u00107\u001a\u0004\u0018\u00010\u00158\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b3\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0019\u0010:\u001a\u00020\u00148\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u0010,R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b:\u0010&R\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u0010<R\u0016\u0010>\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u0010=\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "", "", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p2", "Landroidx/compose/ui/text/style/TextOverflow;", "p3", "", "p4", "", "p5", "p6", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtils", "(ILandroidx/compose/ui/unit/LayoutDirection;)I", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/text/Paragraph;", "IsEnabledMessage", "(JLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/Paragraph;", "", "FlutterError", "()V", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "(Landroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/ParagraphIntrinsics;", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZII)V", "ICustomTabsCallback", "I", "_CREATION", "ColorUtilsCompanion", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/unit/Density;)V", "IsEnabledMessageCompanion", "Z", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Landroidx/compose/ui/unit/LayoutDirection;", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/text/modifiers/InlineDensity;", "ICustomTabsCallbackDefault", "J", "ToggleMessage", "Landroidx/compose/ui/unit/IntSize;", "Messages_gKt", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "Landroidx/compose/ui/text/Paragraph;", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "CoroutineDebuggingKt", "Landroidx/compose/ui/text/TextStyle;", "Ljava/lang/String;", "_BOUNDARY"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ParagraphLayoutCache {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    long WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Density IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    FontFamily.Resolver IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    LayoutDirection WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private long ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    long Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    int ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    Paragraph WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    TextStyle _CREATION;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    MinLinesConstrainer ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    String _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    boolean CoroutineDebuggingKt;
    ParagraphIntrinsics WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    private ParagraphLayoutCache(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3) {
        this._BOUNDARY = str;
        this._CREATION = textStyle;
        this.IsEnabledMessage = resolver;
        this.ArtificialStackFrames = i;
        this.CoroutineDebuggingKt = z;
        this.WakelockPlusApi = i2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        InlineDensity.Companion companion = InlineDensity.INSTANCE;
        this.ToggleMessage = InlineDensity.Companion.ColorUtilsCompanion();
        this.Messages_gKt = IntSizeKt.FlutterError(0, 0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Constraints.FlutterError.IsEnabledMessageCompanion(0, 0);
        this.ColorUtilsCompanion = -1;
        this.ColorUtils = -1;
    }

    public final void ColorUtils(Density density) {
        long jColorUtilsCompanion;
        Density density2 = this.IsEnabledMessageCompanion;
        if (density != null) {
            jColorUtilsCompanion = InlineDensity.IsEnabledMessage(density);
        } else {
            InlineDensity.Companion companion = InlineDensity.INSTANCE;
            jColorUtilsCompanion = InlineDensity.Companion.ColorUtilsCompanion();
        }
        if (density2 == null) {
            this.IsEnabledMessageCompanion = density;
            this.ToggleMessage = jColorUtilsCompanion;
        } else if (density == null || !InlineDensity.ColorUtilsCompanion(this.ToggleMessage, jColorUtilsCompanion)) {
            this.IsEnabledMessageCompanion = density;
            this.ToggleMessage = jColorUtilsCompanion;
            FlutterError();
        }
    }

    public final int ColorUtils(int p0, LayoutDirection p1) {
        int i = this.ColorUtilsCompanion;
        int i2 = this.ColorUtils;
        if (p0 == i && i != -1) {
            return i2;
        }
        int iColorUtilsCompanion = TextDelegateKt.ColorUtilsCompanion(IsEnabledMessage(ConstraintsKt.IsEnabledMessage(0, p0, 0, Integer.MAX_VALUE), p1).FlutterError());
        this.ColorUtilsCompanion = p0;
        this.ColorUtils = iColorUtilsCompanion;
        return iColorUtilsCompanion;
    }

    public final void ColorUtils(String p0, TextStyle p1, FontFamily.Resolver p2, int p3, boolean p4, int p5, int p6) {
        this._BOUNDARY = p0;
        this._CREATION = p1;
        this.IsEnabledMessage = p2;
        this.ArtificialStackFrames = p3;
        this.CoroutineDebuggingKt = p4;
        this.WakelockPlusApi = p5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p6;
        FlutterError();
    }

    final ParagraphIntrinsics FlutterError(LayoutDirection p0) {
        ParagraphIntrinsics paragraphIntrinsicsColorUtilsCompanion = this.WakelockPlusApiCompanioncodec2;
        if (paragraphIntrinsicsColorUtilsCompanion == null || p0 != this.WakelockPlusApiCompanion || paragraphIntrinsicsColorUtilsCompanion.ColorUtils()) {
            this.WakelockPlusApiCompanion = p0;
            String str = this._BOUNDARY;
            TextStyle textStyleColorUtils = TextStyleKt.ColorUtils(this._CREATION, p0);
            Density density = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(density);
            paragraphIntrinsicsColorUtilsCompanion = AndroidParagraphIntrinsics_androidKt.ColorUtilsCompanion(str, textStyleColorUtils, CollectionsKt.emptyList(), CollectionsKt.emptyList(), density, this.IsEnabledMessage);
        }
        this.WakelockPlusApiCompanioncodec2 = paragraphIntrinsicsColorUtilsCompanion;
        return paragraphIntrinsicsColorUtilsCompanion;
    }

    final Paragraph IsEnabledMessage(long p0, LayoutDirection p1) {
        ParagraphIntrinsics paragraphIntrinsicsFlutterError = FlutterError(p1);
        long jColorUtils = LayoutUtilsKt.ColorUtils(p0, this.CoroutineDebuggingKt, this.ArtificialStackFrames, paragraphIntrinsicsFlutterError.IsEnabledMessageCompanion());
        int iIsEnabledMessage = LayoutUtilsKt.IsEnabledMessage(this.CoroutineDebuggingKt, this.ArtificialStackFrames, this.WakelockPlusApi);
        int i = this.ArtificialStackFrames;
        TextOverflow.Companion companion = TextOverflow.INSTANCE;
        return ParagraphKt.ColorUtilsCompanion(paragraphIntrinsicsFlutterError, jColorUtils, iIsEnabledMessage, TextOverflow.IsEnabledMessageCompanion(i, TextOverflow.Companion.ColorUtils()));
    }

    private final void FlutterError() {
        this.WakelockPlusApiCodec = null;
        this.WakelockPlusApiCompanioncodec2 = null;
        this.WakelockPlusApiCompanion = null;
        this.ColorUtilsCompanion = -1;
        this.ColorUtils = -1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Constraints.FlutterError.IsEnabledMessageCompanion(0, 0);
        this.Messages_gKt = IntSizeKt.FlutterError(0, 0);
        this.FlutterError = false;
    }

    public /* synthetic */ ParagraphLayoutCache(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textStyle, resolver, i, z, i2, i3);
    }
}
