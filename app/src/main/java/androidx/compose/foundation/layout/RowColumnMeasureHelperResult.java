package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0015\u0010\u000f"}, d2 = {"Landroidx/compose/foundation/layout/RowColumnMeasureHelperResult;", "", "", "p0", "p1", "p2", "p3", "p4", "", "p5", "<init>", "(IIIII[I)V", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "()I", "FlutterError", "ColorUtils", "ColorUtilsCompanion", "[I", "()[I", "WakelockPlusApiCompanion", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RowColumnMeasureHelperResult {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int WakelockPlusApi;

    public RowColumnMeasureHelperResult(int i, int i2, int i3, int i4, int i5, int[] iArr) {
        this.FlutterError = i;
        this.ColorUtils = i2;
        this.WakelockPlusApi = i3;
        this.IsEnabledMessage = i4;
        this.IsEnabledMessageCompanion = i5;
        this.ColorUtilsCompanion = iArr;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final int getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int[] getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
