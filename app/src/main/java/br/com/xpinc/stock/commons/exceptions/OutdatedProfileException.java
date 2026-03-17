package br.com.xpinc.stock.commons.exceptions;

import br.com.xpinc.stock.commons.data.model.ErrorResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/commons/exceptions/OutdatedProfileException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;Ljava/lang/Throwable;)V", "FlutterError", "Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OutdatedProfileException extends Exception {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ErrorResponse IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OutdatedProfileException(ErrorResponse errorResponse, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 73;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 11;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 / 5;
            } else {
                int i7 = 2 % 2;
            }
            errorResponse = null;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessageCompanion + 37;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            th = null;
        }
        this(errorResponse, th);
    }

    private OutdatedProfileException(ErrorResponse errorResponse, Throwable th) {
        super(th);
        this.IsEnabledMessage = errorResponse;
    }

    public OutdatedProfileException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
