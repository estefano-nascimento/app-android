package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\t\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0003\u0010\b\u0088\u0001\n\u0092\u0001\u00020\u0005"}, d2 = {"Landroidx/compose/ui/text/font/DeviceFontFamilyName;", "", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)I", "", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "FlutterError", "name"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class DeviceFontFamilyName {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    public final boolean equals(Object obj) {
        return (obj instanceof DeviceFontFamilyName) && Intrinsics.areEqual(this.FlutterError, ((DeviceFontFamilyName) obj).FlutterError);
    }

    public final int hashCode() {
        return this.FlutterError.hashCode();
    }

    public final String toString() {
        String str = this.FlutterError;
        StringBuilder sb = new StringBuilder("DeviceFontFamilyName(name=");
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }

    public static String IsEnabledMessage(String str) {
        StringBuilder sb = new StringBuilder("DeviceFontFamilyName(FlutterError=");
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }

    public static int IsEnabledMessageCompanion(String str) {
        return str.hashCode();
    }

    public static final boolean ColorUtils(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }
}
