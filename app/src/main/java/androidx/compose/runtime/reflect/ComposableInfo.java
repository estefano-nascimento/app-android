package androidx.compose.runtime.reflect;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\r"}, d2 = {"Landroidx/compose/runtime/reflect/ComposableInfo;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "I", "IsEnabledMessageCompanion", "IsEnabledMessage", "Z", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ComposableInfo {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    public final String toString() {
        StringBuilder sb = new StringBuilder("ComposableInfo(IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage) * 31) + this.ColorUtilsCompanion) * 31) + this.IsEnabledMessageCompanion) * 31) + this.ColorUtils;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ComposableInfo)) {
            return false;
        }
        ComposableInfo composableInfo = (ComposableInfo) p0;
        return this.IsEnabledMessage == composableInfo.IsEnabledMessage && this.ColorUtilsCompanion == composableInfo.ColorUtilsCompanion && this.IsEnabledMessageCompanion == composableInfo.IsEnabledMessageCompanion && this.ColorUtils == composableInfo.ColorUtils;
    }
}
