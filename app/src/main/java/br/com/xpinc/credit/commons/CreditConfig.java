package br.com.xpinc.credit.commons;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/commons/CreditConfig;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreditConfig {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    public CreditConfig(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = str;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00078\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u0005\u0010\b\"\u0004\b\u0005\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/commons/CreditConfig$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/credit/commons/CreditConfig;", "ColorUtils", "()Lbr/com/xpinc/credit/commons/CreditConfig;", "", "Ljava/lang/String;", "(Ljava/lang/String;)V", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private String FlutterError = "";

        public final CreditConfig ColorUtils() {
            int i = 2 % 2;
            CreditConfig creditConfig = new CreditConfig(this.FlutterError);
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return creditConfig;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void ColorUtils(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
            int i4 = FlutterError + 69;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("CreditConfig(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int i3 = ColorUtils + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtils + 67;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(p0 instanceof CreditConfig)) {
            return false;
        }
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((CreditConfig) p0).ColorUtilsCompanion)) {
            return true;
        }
        int i3 = IsEnabledMessage;
        int i4 = i3 + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 75;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
