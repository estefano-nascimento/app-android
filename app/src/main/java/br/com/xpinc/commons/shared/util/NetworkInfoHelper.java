package br.com.xpinc.commons.shared.util;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/commons/shared/util/NetworkInfoHelper;", "Lbr/com/xpinc/commons/shared/util/NetInfo;", "<init>", "()V", "", "IsEnabledMessage", "()Ljava/lang/String;", "", "p0", "(Z)Ljava/lang/String;", "FlutterError", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkInfoHelper implements NetInfo {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    @Inject
    public NetworkInfoHelper() {
    }

    @Override // br.com.xpinc.commons.shared.util.NetInfo
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(true);
        String strIsEnabledMessage2 = IsEnabledMessage(false);
        StringBuilder sb = new StringBuilder();
        sb.append(strIsEnabledMessage);
        sb.append(" | ");
        sb.append(strIsEnabledMessage2);
        String string = sb.toString();
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 47 / 0;
        }
        return string;
    }

    private static String IsEnabledMessage(boolean p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        try {
            ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
            Intrinsics.checkNotNullExpressionValue(list, "");
            Iterator it = list.iterator();
            String strFlutterError = "";
            while (!(!it.hasNext())) {
                ArrayList<InetAddress> list2 = Collections.list(((NetworkInterface) it.next()).getInetAddresses());
                Intrinsics.checkNotNullExpressionValue(list2, "");
                for (InetAddress inetAddress : list2) {
                    if (!inetAddress.isLoopbackAddress()) {
                        int i4 = ColorUtils + 81;
                        ColorUtilsCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        String hostAddress = inetAddress.getHostAddress();
                        boolean z = inetAddress instanceof Inet4Address;
                        if (p0 && !(!z)) {
                            strFlutterError = hostAddress;
                        } else if (!p0 && !z) {
                            Intrinsics.checkNotNull(hostAddress);
                            strFlutterError = FlutterError(hostAddress);
                        }
                    }
                }
            }
            return strFlutterError;
        } catch (Exception unused) {
            if (p0) {
                str = "IPV4";
            } else {
                int i6 = ColorUtils + 123;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                str = "IPV6";
            }
            return "error ao obter ".concat(str);
        }
    }

    private static String FlutterError(String p0) {
        int i = 2 % 2;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) p0, '%', 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            String strSubstring = p0.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "");
            String upperCase = strSubstring.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            return upperCase;
        }
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "");
        String upperCase2 = p0.toUpperCase(locale2);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "");
        int i4 = ColorUtils + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return upperCase2;
    }
}
