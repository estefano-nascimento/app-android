package br.com.xpinc.plugin.device_network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/plugin/device_network/DeviceConnections;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "ColorUtilsCompanion", "()Ljava/lang/String;", "Landroid/net/ConnectivityManager;", "IsEnabledMessageCompanion", "Landroid/net/ConnectivityManager;", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceConnections {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ConnectivityManager FlutterError;

    public DeviceConnections(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "");
        this.FlutterError = (ConnectivityManager) systemService;
    }

    public final String ColorUtilsCompanion() {
        String strName;
        int i = 2 % 2;
        try {
            NetworkInfo activeNetworkInfo = this.FlutterError.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return ConnectionTypesEnum.FlutterError.name();
            }
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                strName = ConnectionTypesEnum.ColorUtilsCompanion.name();
            } else if (type == 1) {
                strName = ConnectionTypesEnum.ToggleMessageCompanion.name();
            } else if (type != 7) {
                int i2 = ColorUtils + 25;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                strName = type != 9 ? type != 17 ? ConnectionTypesEnum.IsEnabledMessage.name() : ConnectionTypesEnum.WakelockPlusApiCompanion.name() : ConnectionTypesEnum.ColorUtils.name();
            } else {
                strName = ConnectionTypesEnum.IsEnabledMessageCompanion.name();
                int i4 = ColorUtils + 53;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            int i6 = ColorUtils + 109;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 34 / 0;
            }
            return strName;
        } catch (Exception unused) {
            return ConnectionErrorEnum.IsEnabledMessage.name();
        }
    }
}
