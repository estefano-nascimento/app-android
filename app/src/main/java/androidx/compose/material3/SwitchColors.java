package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0017J\"\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0017J\"\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u001f\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0014\u0010\u001e\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0014\u0010\u0016\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010!\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010#\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010$\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010%\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u0010 R\u0014\u0010\"\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010&\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010(\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010*\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b)\u0010 R\u0014\u0010)\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b+\u0010 R\u0014\u0010+\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b*\u0010 R\u0014\u0010'\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b(\u0010 R\u0014\u0010-\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b,\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/SwitchColors;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "p10", "p11", "p12", "p13", "p14", "p15", "<init>", "(JJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "IsEnabledMessage", "(ZZ)J", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtilsCompanion", "FlutterError", "ColorUtils", "J", "IsEnabledMessageCompanion", "Messages_gKt", "WakelockPlusApiCompanion", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "CoroutineDebuggingKt", "ICustomTabsCallback"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SwitchColors {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final long ICustomTabsCallback;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long FlutterError;
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final long WakelockPlusApi;
    private final long ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final long Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final long ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final long ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final long WakelockPlusApiCodec;

    private SwitchColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.FlutterError = j;
        this.IsEnabledMessage = j2;
        this.ColorUtilsCompanion = j3;
        this.ColorUtils = j4;
        this.WakelockPlusApiCompanioncodec2 = j5;
        this.ICustomTabsCallback = j6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j7;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j8;
        this.ToggleMessage = j9;
        this.ToggleMessageCompanion = j10;
        this.IsEnabledMessageCompanion = j11;
        this.WakelockPlusApiCompanion = j12;
        this.WakelockPlusApiCodec = j13;
        this.ArtificialStackFrames = j14;
        this.Messages_gKt = j15;
        this.WakelockPlusApi = j16;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !(p0 instanceof SwitchColors)) {
            return false;
        }
        SwitchColors switchColors = (SwitchColors) p0;
        return Color.ColorUtils(this.FlutterError, switchColors.FlutterError) && Color.ColorUtils(this.IsEnabledMessage, switchColors.IsEnabledMessage) && Color.ColorUtils(this.ColorUtilsCompanion, switchColors.ColorUtilsCompanion) && Color.ColorUtils(this.ColorUtils, switchColors.ColorUtils) && Color.ColorUtils(this.WakelockPlusApiCompanioncodec2, switchColors.WakelockPlusApiCompanioncodec2) && Color.ColorUtils(this.ICustomTabsCallback, switchColors.ICustomTabsCallback) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, switchColors.WakelockPlusApiCompanionExternalSyntheticLambda1) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, switchColors.WakelockPlusApiCompanionExternalSyntheticLambda0) && Color.ColorUtils(this.ToggleMessage, switchColors.ToggleMessage) && Color.ColorUtils(this.ToggleMessageCompanion, switchColors.ToggleMessageCompanion) && Color.ColorUtils(this.IsEnabledMessageCompanion, switchColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.WakelockPlusApiCompanion, switchColors.WakelockPlusApiCompanion) && Color.ColorUtils(this.WakelockPlusApiCodec, switchColors.WakelockPlusApiCodec) && Color.ColorUtils(this.ArtificialStackFrames, switchColors.ArtificialStackFrames) && Color.ColorUtils(this.Messages_gKt, switchColors.Messages_gKt) && Color.ColorUtils(this.WakelockPlusApi, switchColors.WakelockPlusApi);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanioncodec2);
        int iWakelockPlusApiCompanionExternalSyntheticLambda06 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallback);
        int iWakelockPlusApiCompanionExternalSyntheticLambda07 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int iWakelockPlusApiCompanionExternalSyntheticLambda08 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        int iWakelockPlusApiCompanionExternalSyntheticLambda09 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda010 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda011 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda012 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda013 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCodec);
        int iWakelockPlusApiCompanionExternalSyntheticLambda014 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ArtificialStackFrames);
        return (((((((((((((((((((((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda05) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda06) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda07) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda08) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda09) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda010) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda011) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda012) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda013) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda014) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.Messages_gKt)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
    }

    public final long ColorUtils(boolean p0, boolean p1) {
        return p0 ? p1 ? this.IsEnabledMessage : this.ICustomTabsCallback : p1 ? this.ToggleMessageCompanion : this.ArtificialStackFrames;
    }

    public final long FlutterError(boolean p0, boolean p1) {
        return p0 ? p1 ? this.FlutterError : this.WakelockPlusApiCompanioncodec2 : p1 ? this.ToggleMessage : this.WakelockPlusApiCodec;
    }

    public final long ColorUtilsCompanion(boolean p0, boolean p1) {
        return p0 ? p1 ? this.ColorUtils : this.WakelockPlusApiCompanionExternalSyntheticLambda0 : p1 ? this.WakelockPlusApiCompanion : this.WakelockPlusApi;
    }

    public final long IsEnabledMessage(boolean p0, boolean p1) {
        return p0 ? p1 ? this.ColorUtilsCompanion : this.WakelockPlusApiCompanionExternalSyntheticLambda1 : p1 ? this.IsEnabledMessageCompanion : this.Messages_gKt;
    }

    public /* synthetic */ SwitchColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16);
    }
}
