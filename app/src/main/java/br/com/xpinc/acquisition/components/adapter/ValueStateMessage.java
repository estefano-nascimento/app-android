package br.com.xpinc.acquisition.components.adapter;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/components/adapter/ValueStateMessage;", "", "", "p0", "", "p1", "<init>", "(ZLjava/lang/String;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Z", "ColorUtilsCompanion", "()Z", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ValueStateMessage {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    public ValueStateMessage(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = z;
        this.IsEnabledMessage = str;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.ColorUtils;
        String str = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("ValueStateMessage(ColorUtils=");
        sb.append(z);
        sb.append(", IsEnabledMessage=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (UByte$$ExternalSyntheticBackport0.m(this.ColorUtils) * 31) + this.IsEnabledMessage.hashCode();
        int i4 = FlutterError + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iM;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = FlutterError + 81;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof ValueStateMessage)) {
            int i4 = ColorUtilsCompanion + 71;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ValueStateMessage valueStateMessage = (ValueStateMessage) p0;
        if (this.ColorUtils != valueStateMessage.ColorUtils) {
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, valueStateMessage.IsEnabledMessage)) {
            return true;
        }
        int i6 = FlutterError + 45;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }
}
