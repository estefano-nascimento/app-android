package br.com.xpinc.commons.shared.util.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/shared/util/exceptions/StockOrderCancelException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockOrderCancelException extends Exception {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockOrderCancelException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 89;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 33;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i8 = FlutterError + 95;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i9 = 2 % 2;
            th = null;
        }
        this(str, th);
    }

    private StockOrderCancelException(String str, Throwable th) {
        super(str, th);
    }

    public StockOrderCancelException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
