package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\f\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\u000e"}, d2 = {"", "p0", "", "p1", "ColorUtils", "(Ljava/lang/String;Z)Z", "", "p2", "p3", "FlutterError", "(Ljava/lang/String;III)I", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;JJJ)J", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "kotlinx/coroutines/internal/SystemPropsKt")
public final /* synthetic */ class SystemPropsKt__SystemProps_commonKt {
    public static final boolean ColorUtils(String str, boolean z) {
        String strColorUtilsCompanion = SystemPropsKt.ColorUtilsCompanion(str);
        return strColorUtilsCompanion != null ? Boolean.parseBoolean(strColorUtilsCompanion) : z;
    }

    public static /* synthetic */ int FlutterError$default(String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return SystemPropsKt.FlutterError(str, i, i2, i3);
    }

    public static final int FlutterError(String str, int i, int i2, int i3) {
        return (int) SystemPropsKt.IsEnabledMessageCompanion(str, i, i2, i3);
    }

    public static /* synthetic */ long IsEnabledMessageCompanion$default(String str, long j, long j2, long j3, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = 1;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            j3 = Long.MAX_VALUE;
        }
        return SystemPropsKt.IsEnabledMessageCompanion(str, j, j4, j3);
    }

    public static final long IsEnabledMessageCompanion(String str, long j, long j2, long j3) {
        String strColorUtilsCompanion = SystemPropsKt.ColorUtilsCompanion(str);
        if (strColorUtilsCompanion == null) {
            return j;
        }
        Long longOrNull = StringsKt.toLongOrNull(strColorUtilsCompanion);
        if (longOrNull == null) {
            StringBuilder sb = new StringBuilder("System property '");
            sb.append(str);
            sb.append("' has unrecognized value '");
            sb.append(strColorUtilsCompanion);
            sb.append('\'');
            throw new IllegalStateException(sb.toString().toString());
        }
        long jLongValue = longOrNull.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        StringBuilder sb2 = new StringBuilder("System property '");
        sb2.append(str);
        sb2.append("' should be in range ");
        sb2.append(j2);
        sb2.append("..");
        sb2.append(j3);
        sb2.append(", but is '");
        sb2.append(jLongValue);
        sb2.append('\'');
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static final String IsEnabledMessageCompanion(String str, String str2) {
        String strColorUtilsCompanion = SystemPropsKt.ColorUtilsCompanion(str);
        return strColorUtilsCompanion != null ? strColorUtilsCompanion : str2;
    }
}
