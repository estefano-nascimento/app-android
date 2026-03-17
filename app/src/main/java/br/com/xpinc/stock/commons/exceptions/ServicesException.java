package br.com.xpinc.stock.commons.exceptions;

import br.com.xpinc.stock.commons.data.model.ErrorResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/commons/exceptions/ServicesException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;Ljava/lang/Throwable;)V", "ColorUtils", "Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServicesException extends Exception {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ErrorResponse IsEnabledMessageCompanion;

    private ServicesException(ErrorResponse errorResponse, Throwable th) {
        super(th);
        this.IsEnabledMessageCompanion = errorResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ServicesException(ErrorResponse errorResponse, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 97;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 125;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            errorResponse = null;
        }
        if ((i & 2) != 0) {
            int i7 = FlutterError + 31;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 8 / 0;
            }
            th = null;
        }
        this(errorResponse, th);
    }

    public final ErrorResponse IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ErrorResponse errorResponse = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        return errorResponse;
    }

    public ServicesException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
