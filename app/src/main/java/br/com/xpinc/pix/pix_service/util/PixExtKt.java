package br.com.xpinc.pix.pix_service.util;

import br.com.xpinc.finance.service.core.request.RestfulError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "", "p0", "Lbr/com/xpinc/finance/service/core/request/RestfulError;", "IsEnabledMessage", "(ILjava/lang/String;)Lbr/com/xpinc/finance/service/core/request/RestfulError;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PixExtKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static final String IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("[^A-Za-z0-9]").replace(str, "");
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return strReplace;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final RestfulError IsEnabledMessage(int i, String str) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 41;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (i == 204) {
            return new RestfulError.Code204(str);
        }
        int i6 = i4 + 85;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        if (i == 406) {
            return new RestfulError.Code406(str);
        }
        if (i == 423) {
            return RestfulError.Code423.INSTANCE;
        }
        if (i == 500) {
            return new RestfulError.Code500(str);
        }
        if (i == 400) {
            RestfulError.Code400 code400 = new RestfulError.Code400(str);
            int i8 = FlutterError + 3;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return code400;
        }
        if (i == 401) {
            return RestfulError.Code401.INSTANCE;
        }
        if (i == 403) {
            return new RestfulError.Code403(str);
        }
        if (i == 404) {
            return new RestfulError.Code404(str);
        }
        return new RestfulError.Unknown(str);
    }
}
