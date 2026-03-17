package br.com.xpinc.login.tokenlegacy.visualization.data.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "p0", "p1", "Ljava/util/Date;", "p2", "Lbr/com/xpinc/login/tokenlegacy/visualization/data/model/XpOtpRequest;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)Lbr/com/xpinc/login/tokenlegacy/visualization/data/model/XpOtpRequest;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XpOtpRequestKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static final XpOtpRequest FlutterError(String str, String str2, Date date) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        XpOtpRequest xpOtpRequest = new XpOtpRequest(str, str2, date);
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return xpOtpRequest;
    }
}
