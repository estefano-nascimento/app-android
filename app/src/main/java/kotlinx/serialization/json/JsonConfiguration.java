package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0081\u0001\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R\u0014\u0010\u001f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001d\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0014\u0010!\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0015R\u0014\u0010#\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0015"}, d2 = {"Lkotlinx/serialization/json/JsonConfiguration;", "", "", "p0", "p1", "p2", "p3", "p4", "p5", "", "p6", "p7", "p8", "p9", "p10", "p11", "<init>", "(ZZZZZZLjava/lang/String;ZZLjava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", "Messages_gKt", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonConfiguration {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    public final boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final boolean FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final String ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public final boolean ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public final boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public final String ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public final boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    public JsonConfiguration(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, boolean z7, boolean z8, String str2, boolean z9, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessage = z;
        this.WakelockPlusApiCompanion = z2;
        this.Messages_gKt = z3;
        this.ColorUtilsCompanion = z4;
        this.WakelockPlusApi = z5;
        this.ToggleMessage = z6;
        this.ToggleMessageCompanion = str;
        this.FlutterError = z7;
        this.WakelockPlusApiCompanioncodec2 = z8;
        this.ColorUtils = str2;
        this.IsEnabledMessageCompanion = z9;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z10;
    }

    public /* synthetic */ JsonConfiguration(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, boolean z7, boolean z8, String str2, boolean z9, boolean z10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? true : z6, (i & 64) != 0 ? "    " : str, (i & 128) != 0 ? false : z7, (i & 256) != 0 ? false : z8, (i & 512) != 0 ? "type" : str2, (i & 1024) == 0 ? z9 : false, (i & 2048) == 0 ? z10 : true);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonConfiguration(encodeDefaults=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ignoreUnknownKeys=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", isLenient=");
        sb.append(this.Messages_gKt);
        sb.append(", allowStructuredMapKeys=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", prettyPrint=");
        sb.append(this.WakelockPlusApi);
        sb.append(", explicitNulls=");
        sb.append(this.ToggleMessage);
        sb.append(", prettyPrintIndent='");
        sb.append(this.ToggleMessageCompanion);
        sb.append("', coerceInputValues=");
        sb.append(this.FlutterError);
        sb.append(", useArrayPolymorphism=");
        sb.append(this.WakelockPlusApiCompanioncodec2);
        sb.append(", classDiscriminator='");
        sb.append(this.ColorUtils);
        sb.append("', allowSpecialFloatingPointValues=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public JsonConfiguration() {
        this(false, false, false, false, false, false, null, false, false, null, false, false, 4095, null);
    }
}
