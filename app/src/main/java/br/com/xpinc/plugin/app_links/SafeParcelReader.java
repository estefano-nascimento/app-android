package br.com.xpinc.plugin.app_links;

import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/plugin/app_links/SafeParcelReader;", "", "<init>", "()V", "Landroid/os/Parcel;", "p0", "", "p1", "FlutterError", "(Landroid/os/Parcel;I)I", "", "ColorUtils", "(Landroid/os/Parcel;I)Ljava/lang/String;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SafeParcelReader {
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    public static final SafeParcelReader INSTANCE = new SafeParcelReader();
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    private SafeParcelReader() {
    }

    public static String ColorUtils(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            FlutterError(p0, p1);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int iFlutterError = FlutterError(p0, p1);
        if (iFlutterError == 0) {
            return null;
        }
        int iDataPosition = p0.dataPosition();
        String string = p0.readString();
        p0.setDataPosition(iDataPosition + iFlutterError);
        int i3 = FlutterError + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    private static int FlutterError(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if ((p1 & (-65536)) != -65536) {
            int i5 = i3 + 87;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return (p1 >> 16) & 65535;
        }
        int i7 = p0.readInt();
        int i8 = IsEnabledMessageCompanion + 111;
        FlutterError = i8 % 128;
        if (i8 % 2 != 0) {
            return i7;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 107;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
