package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b \u0018\u00002\u00020\u0001Be\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019Bo\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ\u001a\u0010\u001d\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010$\u001a\u00020\u00168\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b'\u0010-R\u001a\u0010)\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010.\u001a\u0004\b$\u0010/R\u001a\u0010'\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u00100\u001a\u0004\b+\u00101R\u001a\u00104\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b&\u0010 R\u001d\u00102\u001a\u00020\u000e8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b4\u0010 R&\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b4\u00106\u001a\u0004\b7\u00108R\u001a\u00109\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b5\u0010;R\u001a\u00105\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010<\u001a\u0004\b2\u0010=R\u001a\u0010A\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b9\u0010@\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/TextLayoutInput;", "", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "p2", "", "p3", "", "p4", "Landroidx/compose/ui/text/style/TextOverflow;", "p5", "Landroidx/compose/ui/unit/Density;", "p6", "Landroidx/compose/ui/unit/LayoutDirection;", "p7", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p8", "Landroidx/compose/ui/unit/Constraints;", "p9", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "p10", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;JB)V", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "IsEnabledMessageCompanion", "ColorUtils", "J", "IsEnabledMessage", "()J", "ColorUtilsCompanion", "Landroidx/compose/ui/unit/Density;", "()Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Landroidx/compose/ui/unit/LayoutDirection;", "()Landroidx/compose/ui/unit/LayoutDirection;", "Messages_gKt", "I", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Ljava/util/List;", "WakelockPlusApi", "()Ljava/util/List;", "ToggleMessage", "Z", "()Z", "Landroidx/compose/ui/text/TextStyle;", "()Landroidx/compose/ui/text/TextStyle;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/text/AnnotatedString;", "()Landroidx/compose/ui/text/AnnotatedString;", "WakelockPlusApiCodec"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextLayoutInput {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long FlutterError;
    private final Density ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Font.ResourceLoader IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LayoutDirection ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FontFamily.Resolver IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanion;
    private final boolean ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final TextStyle ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final List<AnnotatedString.Range<Placeholder>> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final AnnotatedString WakelockPlusApiCodec;

    private TextLayoutInput(AnnotatedString annotatedString, TextStyle textStyle, List<AnnotatedString.Range<Placeholder>> list, int i, boolean z, int i2, Density density, LayoutDirection layoutDirection, FontFamily.Resolver resolver, long j, byte b) {
        this.WakelockPlusApiCodec = annotatedString;
        this.ToggleMessageCompanion = textStyle;
        this.WakelockPlusApi = list;
        this.WakelockPlusApiCompanion = i;
        this.ToggleMessage = z;
        this.Messages_gKt = i2;
        this.ColorUtilsCompanion = density;
        this.ColorUtils = layoutDirection;
        this.IsEnabledMessage = resolver;
        this.FlutterError = j;
        this.IsEnabledMessageCompanion = null;
    }

    private TextLayoutInput(AnnotatedString annotatedString, TextStyle textStyle, List<AnnotatedString.Range<Placeholder>> list, int i, boolean z, int i2, Density density, LayoutDirection layoutDirection, FontFamily.Resolver resolver, long j) {
        this(annotatedString, textStyle, list, i, z, i2, density, layoutDirection, resolver, j, (byte) 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextLayoutInput)) {
            return false;
        }
        TextLayoutInput textLayoutInput = (TextLayoutInput) p0;
        return Intrinsics.areEqual(this.WakelockPlusApiCodec, textLayoutInput.WakelockPlusApiCodec) && Intrinsics.areEqual(this.ToggleMessageCompanion, textLayoutInput.ToggleMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApi, textLayoutInput.WakelockPlusApi) && this.WakelockPlusApiCompanion == textLayoutInput.WakelockPlusApiCompanion && this.ToggleMessage == textLayoutInput.ToggleMessage && TextOverflow.IsEnabledMessageCompanion(this.Messages_gKt, textLayoutInput.Messages_gKt) && Intrinsics.areEqual(this.ColorUtilsCompanion, textLayoutInput.ColorUtilsCompanion) && this.ColorUtils == textLayoutInput.ColorUtils && Intrinsics.areEqual(this.IsEnabledMessage, textLayoutInput.IsEnabledMessage) && Constraints.IsEnabledMessage(this.FlutterError, textLayoutInput.FlutterError);
    }

    public final int hashCode() {
        int iHashCode = this.WakelockPlusApiCodec.hashCode();
        int iHashCode2 = this.ToggleMessageCompanion.hashCode();
        int iHashCode3 = this.WakelockPlusApi.hashCode();
        int i = this.WakelockPlusApiCompanion;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.ToggleMessage);
        int iIsEnabledMessage = TextOverflow.IsEnabledMessage(this.Messages_gKt);
        int iHashCode4 = this.ColorUtilsCompanion.hashCode();
        int iHashCode5 = this.ColorUtils.hashCode();
        return (((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i) * 31) + iM) * 31) + iIsEnabledMessage) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + this.IsEnabledMessage.hashCode()) * 31) + Constraints.WakelockPlusApiCodec(this.FlutterError);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.WakelockPlusApiCodec);
        sb.append(", style=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", placeholders=");
        sb.append(this.WakelockPlusApi);
        sb.append(", maxLines=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", softWrap=");
        sb.append(this.ToggleMessage);
        sb.append(", overflow=");
        sb.append((Object) TextOverflow.IsEnabledMessageCompanion(this.Messages_gKt));
        sb.append(", density=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", layoutDirection=");
        sb.append(this.ColorUtils);
        sb.append(", fontFamilyResolver=");
        sb.append(this.IsEnabledMessage);
        sb.append(", constraints=");
        sb.append((Object) Constraints.ArtificialStackFrames(this.FlutterError));
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final AnnotatedString getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final TextStyle getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final boolean getToggleMessage() {
        return this.ToggleMessage;
    }

    public final List<AnnotatedString.Range<Placeholder>> WakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final int getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final LayoutDirection getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final FontFamily.Resolver getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Density getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getFlutterError() {
        return this.FlutterError;
    }

    public /* synthetic */ TextLayoutInput(AnnotatedString annotatedString, TextStyle textStyle, List list, int i, boolean z, int i2, Density density, LayoutDirection layoutDirection, FontFamily.Resolver resolver, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, textStyle, list, i, z, i2, density, layoutDirection, resolver, j);
    }
}
