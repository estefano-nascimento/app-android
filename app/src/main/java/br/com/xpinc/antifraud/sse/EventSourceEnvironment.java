package br.com.xpinc.antifraud.sse;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00138\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/antifraud/sse/EventSourceEnvironment;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "Lokhttp3/Interceptor;", "Lokhttp3/Interceptor;", "ColorUtils", "IsEnabledMessage", "", "ColorUtilsCompanion", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EventSourceEnvironment {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Interceptor IsEnabledMessage;
    private final List<Interceptor> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Interceptor ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    public final String toString() {
        int i = 2 % 2;
        String str = this.FlutterError;
        Interceptor interceptor = this.ColorUtils;
        Interceptor interceptor2 = this.IsEnabledMessage;
        List<Interceptor> list = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("EventSourceEnvironment(FlutterError=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(interceptor);
        sb.append(", IsEnabledMessage=");
        sb.append(interceptor2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 17;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.FlutterError.hashCode();
        return i3 == 0 ? (((((iHashCode % 36) * this.ColorUtils.hashCode()) / 119) >> this.IsEnabledMessage.hashCode()) / 122) / this.ColorUtilsCompanion.hashCode() : (((((iHashCode * 31) + this.ColorUtils.hashCode()) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        int i5 = i3 % 2;
        if (this == p0) {
            int i6 = i4 + 53;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(p0 instanceof EventSourceEnvironment)) {
            int i8 = i2 + 9;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        EventSourceEnvironment eventSourceEnvironment = (EventSourceEnvironment) p0;
        if (!Intrinsics.areEqual(this.FlutterError, eventSourceEnvironment.FlutterError)) {
            int i10 = IsEnabledMessage + 39;
            Messages_gKt = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, eventSourceEnvironment.ColorUtils)) {
            int i12 = Messages_gKt + 63;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, eventSourceEnvironment.IsEnabledMessage)) {
            return Intrinsics.areEqual(this.ColorUtilsCompanion, eventSourceEnvironment.ColorUtilsCompanion);
        }
        int i14 = IsEnabledMessage + 43;
        Messages_gKt = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }
}
