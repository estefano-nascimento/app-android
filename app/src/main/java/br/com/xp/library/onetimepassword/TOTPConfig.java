package br.com.xp.library.onetimepassword;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\r\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xp/library/onetimepassword/TOTPConfig;", "", "", "p0", "", "p1", "", "p2", "<init>", "(IJLjava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "()Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessageCompanion", "()I", "ColorUtilsCompanion", "J", "()J", "IsEnabledMessage"}, k = 1, mv = {2, 2, 0})
public final class TOTPConfig {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    public TOTPConfig(int i, long j, String str) {
        this.ColorUtils = i;
        this.IsEnabledMessage = j;
        this.FlutterError = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TOTPConfig(int i, long j, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i3 % 128;
            i = i3 % 2 == 0 ? 48 : 8;
            int i4 = 2 % 2;
        }
        if ((i2 & 2) != 0) {
            int i5 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            j = 30;
        }
        if ((i2 & 4) != 0) {
            int i7 = 2 % 2;
            str = "HmacSHA1";
        }
        this(i, j, str);
    }

    public final long ColorUtilsCompanion() {
        long j;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            j = this.IsEnabledMessage;
            int i4 = 64 / 0;
        } else {
            j = this.IsEnabledMessage;
        }
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.ColorUtils;
        int i6 = i2 + 83;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 33 / 0;
        }
        return i5;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public TOTPConfig() {
        this(0, 0L, null, 7, null);
    }
}
