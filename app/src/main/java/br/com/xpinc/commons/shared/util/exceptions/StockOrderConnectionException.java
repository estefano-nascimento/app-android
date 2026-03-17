package br.com.xpinc.commons.shared.util.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/shared/util/exceptions/StockOrderConnectionException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockOrderConnectionException extends Exception {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockOrderConnectionException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 57;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 23;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 3 % 2;
            } else {
                int i7 = 2 % 2;
            }
            th = null;
        }
        this(str, th);
    }

    private StockOrderConnectionException(String str, Throwable th) {
        super(str, th);
    }

    public StockOrderConnectionException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
