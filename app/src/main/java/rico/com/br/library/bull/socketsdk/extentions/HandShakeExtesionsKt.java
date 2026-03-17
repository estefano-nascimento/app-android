package rico.com.br.library.bull.socketsdk.extentions;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import rico.com.br.library.model.HandShakeRequestOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u000f\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lrico/com/br/library/model/HandShakeRequestOuterClass$HandShakeRequest$Builder;", "", "FlutterError", "(Lrico/com/br/library/model/HandShakeRequestOuterClass$HandShakeRequest$Builder;)Ljava/lang/String;", "ColorUtilsCompanion", "()Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class HandShakeExtesionsKt {
    public static final String FlutterError(HandShakeRequestOuterClass.HandShakeRequest.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "");
        try {
            return ColorUtilsCompanion();
        } catch (SocketException unused) {
            return null;
        }
    }

    private static final String ColorUtilsCompanion() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(networkInterfaces, "");
            ArrayList<NetworkInterface> list = Collections.list(networkInterfaces);
            Intrinsics.checkNotNullExpressionValue(list, "");
            for (NetworkInterface networkInterface : list) {
                Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
                Intrinsics.checkNotNullExpressionValue(inetAddresses, "");
                ArrayList<InetAddress> list2 = Collections.list(inetAddresses);
                Intrinsics.checkNotNullExpressionValue(list2, "");
                for (InetAddress inetAddress : list2) {
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        Intrinsics.checkNotNull(networkInterface);
                        String name = networkInterface.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "");
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "");
                        String lowerCase = name.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                        String str = lowerCase;
                        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "wlan", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "rmnet", false, 2, (Object) null)) {
                            String hostAddress = ((Inet4Address) inetAddress).getHostAddress();
                            Intrinsics.checkNotNullExpressionValue(hostAddress, "");
                            linkedHashSet.add(hostAddress);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return linkedHashSet.isEmpty() ^ true ? CollectionsKt.joinToString$default(linkedHashSet, ", ", null, null, 0, null, null, 62, null) : "UNKNOWN";
    }
}
