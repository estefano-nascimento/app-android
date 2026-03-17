package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000f"}, d2 = {"Landroidx/compose/material3/CalendarDate;", "", "", "p0", "p1", "p2", "", "p3", "<init>", "(IIIJ)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "I", "FlutterError", "IsEnabledMessageCompanion", "IsEnabledMessage", "J", "ColorUtilsCompanion", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class CalendarDate implements Comparable<CalendarDate> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    public CalendarDate(int i, int i2, int i3, long j) {
        this.FlutterError = i;
        this.IsEnabledMessage = i2;
        this.IsEnabledMessageCompanion = i3;
        this.ColorUtilsCompanion = j;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(CalendarDate calendarDate) {
        return Intrinsics.compare(this.ColorUtilsCompanion, calendarDate.ColorUtilsCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CalendarDate(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((this.FlutterError * 31) + this.IsEnabledMessage) * 31) + this.IsEnabledMessageCompanion) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final long getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof CalendarDate)) {
            return false;
        }
        CalendarDate calendarDate = (CalendarDate) p0;
        return this.FlutterError == calendarDate.FlutterError && this.IsEnabledMessage == calendarDate.IsEnabledMessage && this.IsEnabledMessageCompanion == calendarDate.IsEnabledMessageCompanion && this.ColorUtilsCompanion == calendarDate.ColorUtilsCompanion;
    }
}
