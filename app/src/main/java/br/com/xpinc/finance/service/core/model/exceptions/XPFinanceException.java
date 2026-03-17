package br.com.xpinc.finance.service.core.model.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/exceptions/XPFinanceException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "response", "", "message", "errorMessage", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "Ljava/lang/String;", "getMessage", "getErrorMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XPFinanceException extends Exception {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String errorMessage;
    private final String message;
    private final Object response;

    public XPFinanceException(Object obj, String str, String str2) {
        Intrinsics.checkNotNullParameter(obj, "");
        this.response = obj;
        this.message = str;
        this.errorMessage = str2;
    }

    @Override // java.lang.Throwable
    public String toString() {
        int i = 2 % 2;
        String message = getMessage();
        Object obj = this.response;
        StringBuilder sb = new StringBuilder("HTTP ");
        sb.append(message);
        sb.append(" ");
        sb.append(obj);
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.message;
            int i4 = 50 / 0;
        } else {
            str = this.message;
        }
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getErrorMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.errorMessage;
        int i4 = i2 + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
