package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\b\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/DoWithdrawalResponse;", "", "", "amount", "date", "", "status", "", "isBalanceBelowOneHundred", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "Ljava/lang/String;", "getAmount", "()Ljava/lang/String;", "getDate", "I", "getStatus", "()I", "Z", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class DoWithdrawalResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String amount;
    private final String date;
    private final boolean isBalanceBelowOneHundred;
    private final int status;

    public DoWithdrawalResponse(String str, String str2, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.amount = str;
        this.date = str2;
        this.status = i;
        this.isBalanceBelowOneHundred = z;
    }

    public final boolean isBalanceBelowOneHundred() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isBalanceBelowOneHundred;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.status;
        int i6 = i3 + 121;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.date;
        int i4 = i2 + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amount;
        }
        throw null;
    }
}
