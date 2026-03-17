package br.com.xpinc.stock.commons.exceptions;

import br.com.xpinc.stock.commons.data.model.ErrorResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/commons/exceptions/BadRequestException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;Ljava/lang/Throwable;)V", "ColorUtils", "Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BadRequestException extends Exception {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ErrorResponse IsEnabledMessageCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BadRequestException(ErrorResponse errorResponse, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 37;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            errorResponse = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 125;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = 2 % 2;
            th = null;
        }
        this(errorResponse, th);
    }

    private BadRequestException(ErrorResponse errorResponse, Throwable th) {
        super(th);
        this.IsEnabledMessageCompanion = errorResponse;
    }

    public BadRequestException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
