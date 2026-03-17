package br.com.xpinc.finance.service.core.model.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/exceptions/MappingException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "", "p1", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MappingException extends Exception {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MappingException(Object obj, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 11;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 117;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = "Error in toXPFinanceBody method when mapping to XPPaymentBody";
        }
        this(obj, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MappingException(Object obj, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(str, "");
    }
}
