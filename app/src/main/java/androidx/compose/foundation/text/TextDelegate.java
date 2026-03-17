package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 92\u00020\u0001:\u00019Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00182\b\u0010\u0007\u001a\u0004\u0018\u00010\u0019ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001d\u001a\u00020\r8\u0007¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010%\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b\u001f\u0010$R\u0018\u0010!\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b!\u0010&R\u001a\u0010\u001f\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b%\u0010(R\u001a\u0010\u001a\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b\u001d\u0010(R\u001d\u0010*\u001a\u00020\u000b8\u0007X\u0087\u0004ø\u0001\u0001¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b\u001a\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010+8\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u001a\u0010,R&\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u0010-\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b*\u00102R\u001a\u00103\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b)\u00105R\u001a\u00106\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b3\u00108\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/TextDelegate;", "", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "", "p2", "p3", "", "p4", "Landroidx/compose/ui/text/style/TextOverflow;", "p5", "Landroidx/compose/ui/unit/Density;", "p6", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p7", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "p8", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;IIZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/text/TextLayoutResult;", "FlutterError", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/TextLayoutResult;)Landroidx/compose/ui/text/TextLayoutResult;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "ColorUtils", "Landroidx/compose/ui/unit/Density;", "IsEnabledMessage", "()Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "ColorUtilsCompanion", "Landroidx/compose/ui/unit/LayoutDirection;", "I", "()I", "ToggleMessage", "WakelockPlusApiCompanion", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "Messages_gKt", "Ljava/util/List;", "ToggleMessageCompanion", "()Ljava/util/List;", "Z", "()Z", "WakelockPlusApi", "Landroidx/compose/ui/text/TextStyle;", "()Landroidx/compose/ui/text/TextStyle;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/text/AnnotatedString;", "()Landroidx/compose/ui/text/AnnotatedString;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextDelegate {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Density IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public MultiParagraphIntrinsics ToggleMessage;
    public LayoutDirection IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FontFamily.Resolver ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<AnnotatedString.Range<Placeholder>> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final boolean Messages_gKt;
    private final TextStyle WakelockPlusApi;
    private final int WakelockPlusApiCompanion;
    private final AnnotatedString WakelockPlusApiCompanionExternalSyntheticLambda1;

    private TextDelegate(AnnotatedString annotatedString, TextStyle textStyle, int i, int i2, boolean z, int i3, Density density, FontFamily.Resolver resolver, List<AnnotatedString.Range<Placeholder>> list) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = annotatedString;
        this.WakelockPlusApi = textStyle;
        this.ColorUtils = i;
        this.FlutterError = i2;
        this.Messages_gKt = z;
        this.WakelockPlusApiCompanion = i3;
        this.IsEnabledMessageCompanion = density;
        this.ColorUtilsCompanion = resolver;
        this.ToggleMessageCompanion = list;
        if (i <= 0) {
            throw new IllegalArgumentException("no maxLines".toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("no minLines".toString());
        }
        if (i2 > i) {
            throw new IllegalArgumentException("minLines greater than maxLines".toString());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextDelegate(AnnotatedString annotatedString, TextStyle textStyle, int i, int i2, boolean z, int i3, Density density, FontFamily.Resolver resolver, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        int iColorUtilsCompanion;
        int i5 = (i4 & 4) != 0 ? Integer.MAX_VALUE : i;
        int i6 = (i4 & 8) != 0 ? 1 : i2;
        boolean z2 = (i4 & 16) != 0 ? true : z;
        if ((i4 & 32) != 0) {
            TextOverflow.Companion companion = TextOverflow.INSTANCE;
            iColorUtilsCompanion = TextOverflow.Companion.ColorUtilsCompanion();
        } else {
            iColorUtilsCompanion = i3;
        }
        this(annotatedString, textStyle, i5, i6, z2, iColorUtilsCompanion, density, resolver, (i4 & 256) != 0 ? CollectionsKt.emptyList() : list, null);
    }

    public final void IsEnabledMessageCompanion(LayoutDirection p0) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.ToggleMessage;
        if (multiParagraphIntrinsics == null || p0 != this.IsEnabledMessage || multiParagraphIntrinsics.ColorUtils()) {
            this.IsEnabledMessage = p0;
            multiParagraphIntrinsics = new MultiParagraphIntrinsics(this.WakelockPlusApiCompanionExternalSyntheticLambda1, TextStyleKt.ColorUtils(this.WakelockPlusApi, p0), this.ToggleMessageCompanion, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        }
        this.ToggleMessage = multiParagraphIntrinsics;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.text.TextLayoutResult FlutterError(long r25, androidx.compose.ui.unit.LayoutDirection r27, androidx.compose.ui.text.TextLayoutResult r28) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextDelegate.FlutterError(long, androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.text.TextLayoutResult):androidx.compose.ui.text.TextLayoutResult");
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final AnnotatedString getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final TextStyle getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final boolean getMessages_gKt() {
        return this.Messages_gKt;
    }

    public final List<AnnotatedString.Range<Placeholder>> ToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final FontFamily.Resolver getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final Density getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public /* synthetic */ TextDelegate(AnnotatedString annotatedString, TextStyle textStyle, int i, int i2, boolean z, int i3, Density density, FontFamily.Resolver resolver, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, textStyle, i, i2, z, i3, density, resolver, list);
    }
}
