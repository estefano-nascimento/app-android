package br.com.xpinc.finance.extensions;

import com.jakewharton.retrofit2.adapter.rxjava2.HttpException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)Z"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FinanceHttpExtKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final boolean IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        if ((!(th instanceof HttpException)) || ((HttpException) th).ColorUtils != 401) {
            return false;
        }
        int i4 = IsEnabledMessageCompanion;
        int i5 = i4 + 89;
        FlutterError = i5 % 128;
        boolean z = i5 % 2 == 0;
        int i6 = i4 + 113;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
