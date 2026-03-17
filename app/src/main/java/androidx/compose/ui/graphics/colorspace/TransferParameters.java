package androidx.compose.ui.graphics.colorspace;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u001b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u001a\u0010\u001e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "", "", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "<init>", "(DDDDDDD)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "D", "ColorUtilsCompanion", "()D", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage", "ToggleMessageCompanion", "ToggleMessage", "Messages_gKt", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TransferParameters {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final double IsEnabledMessageCompanion;
    private final double ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final double ColorUtils;
    private final double IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final double FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final double Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final double ToggleMessage;

    private TransferParameters(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.ToggleMessage = d;
        this.ColorUtils = d2;
        this.IsEnabledMessageCompanion = d3;
        this.IsEnabledMessage = d4;
        this.ColorUtilsCompanion = d5;
        this.FlutterError = d6;
        this.Messages_gKt = d7;
        if (Double.isNaN(d2) || Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d5 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d5 > 1.0d) {
            StringBuilder sb = new StringBuilder("Parameter d must be in the range [0..1], was ");
            sb.append(d5);
            throw new IllegalArgumentException(sb.toString());
        }
        if (d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d5 >= 1.0d && d4 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) && d4 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d4 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public /* synthetic */ TransferParameters(double d, double d2, double d3, double d4, double d5, double d6, double d7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, d4, d5, (i & 32) != 0 ? 0.0d : d6, (i & 64) != 0 ? 0.0d : d7);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransferParameters(gammColorUtils=");
        sb.append(this.ToggleMessage);
        sb.append(", a=");
        sb.append(this.ColorUtils);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", IsEnabledMessagFlutterError=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", e=");
        sb.append(this.FlutterError);
        sb.append(", Messages_gKt=");
        sb.append(this.Messages_gKt);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((UByte$$ExternalSyntheticBackport0.m(this.ToggleMessage) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.Messages_gKt);
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final double getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final double getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final double getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final double getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final double getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final double getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final double getColorUtils() {
        return this.ColorUtils;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TransferParameters)) {
            return false;
        }
        TransferParameters transferParameters = (TransferParameters) p0;
        return Double.compare(this.ToggleMessage, transferParameters.ToggleMessage) == 0 && Double.compare(this.ColorUtils, transferParameters.ColorUtils) == 0 && Double.compare(this.IsEnabledMessageCompanion, transferParameters.IsEnabledMessageCompanion) == 0 && Double.compare(this.IsEnabledMessage, transferParameters.IsEnabledMessage) == 0 && Double.compare(this.ColorUtilsCompanion, transferParameters.ColorUtilsCompanion) == 0 && Double.compare(this.FlutterError, transferParameters.FlutterError) == 0 && Double.compare(this.Messages_gKt, transferParameters.Messages_gKt) == 0;
    }
}
