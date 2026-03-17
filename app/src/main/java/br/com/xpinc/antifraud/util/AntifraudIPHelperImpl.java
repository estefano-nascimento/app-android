package br.com.xpinc.antifraud.util;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\f\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\f\u0010\u000eJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010"}, d2 = {"Lbr/com/xpinc/antifraud/util/AntifraudIPHelperImpl;", "Lbr/com/xpinc/antifraud/util/AntifraudIPHelper;", "<init>", "()V", "", "p0", "", "ColorUtilsCompanion", "(Z)Ljava/lang/String;", "Ljava/net/NetworkInterface;", "p1", "", "IsEnabledMessage", "(Ljava/net/NetworkInterface;Z)Ljava/util/List;", "(Ljava/util/List;)Ljava/lang/String;", "(Ljava/lang/String;Z)Ljava/lang/String;", "()Ljava/lang/String;", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudIPHelperImpl implements AntifraudIPHelper {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Override // br.com.xpinc.antifraud.util.AntifraudIPHelper
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return ColorUtilsCompanion(true);
    }

    @Override // br.com.xpinc.antifraud.util.AntifraudIPHelper
    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(false);
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return strColorUtilsCompanion;
    }

    private final String ColorUtilsCompanion(boolean p0) {
        String strIsEnabledMessage = "";
        int i = 2 % 2;
        try {
            ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
            Intrinsics.checkNotNullExpressionValue(list, "");
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int i2 = ColorUtils + 49;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                CollectionsKt.addAll(arrayList, IsEnabledMessage((NetworkInterface) it.next(), p0));
            }
            strIsEnabledMessage = IsEnabledMessage(arrayList);
            int i4 = ColorUtils + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Exception unused) {
        }
        return strIsEnabledMessage;
    }

    private static String ColorUtilsCompanion(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = p0;
        boolean z = StringsKt.indexOf$default((CharSequence) str, ':', 0, false, 6, (Object) null) < 0;
        if (p1 && z) {
            return p0;
        }
        if (p1 || z) {
            int i4 = FlutterError + 35;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return "";
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '%', 0, false, 6, (Object) null);
        String upperCase = p0.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "");
        if (iIndexOf$default >= 0) {
            int i6 = ColorUtils + 81;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            upperCase = null;
        }
        if (upperCase != null) {
            return upperCase;
        }
        int i8 = ColorUtils + 25;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        String strSubstring = p0.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        String upperCase2 = strSubstring.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "");
        return upperCase2;
    }

    private static List<String> IsEnabledMessage(NetworkInterface p0, boolean p1) {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList list = Collections.list(p0.getInetAddresses());
        Intrinsics.checkNotNullExpressionValue(list, "");
        ArrayList<InetAddress> arrayList = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        for (InetAddress inetAddress : arrayList) {
            if (inetAddress.isLoopbackAddress()) {
                strColorUtilsCompanion = "";
            } else {
                int i4 = ColorUtils + 99;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    String hostAddress = inetAddress.getHostAddress();
                    Intrinsics.checkNotNull(hostAddress);
                    ColorUtilsCompanion(hostAddress, p1);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                String hostAddress2 = inetAddress.getHostAddress();
                Intrinsics.checkNotNull(hostAddress2);
                strColorUtilsCompanion = ColorUtilsCompanion(hostAddress2, p1);
            }
            arrayList2.add(strColorUtilsCompanion);
        }
        return arrayList2;
    }

    private static String IsEnabledMessage(List<String> p0) {
        Object next;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Iterator<T> it = p0.iterator();
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            int i4 = ColorUtils + 75;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                next = it.next();
                if (StringsKt.isBlank((String) next)) {
                    break;
                }
            } else {
                next = it.next();
                if (!StringsKt.isBlank((String) next)) {
                    break;
                }
            }
        }
        String str = (String) next;
        if (str != null) {
            return str;
        }
        int i5 = FlutterError + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return "";
    }
}
