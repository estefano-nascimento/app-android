package br.com.xpinc.finance.service.core.model.exceptions;

import br.com.xpinc.finance.service.core.model.PaymentErrorType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B/\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/exceptions/ProcessErrorDetailsException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "message", "title", "Lbr/com/xpinc/finance/service/core/model/PaymentErrorType;", "codeType", "", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/service/core/model/PaymentErrorType;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/finance/service/core/model/PaymentErrorType;", "component4", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/service/core/model/PaymentErrorType;Ljava/lang/Integer;)Lbr/com/xpinc/finance/service/core/model/exceptions/ProcessErrorDetailsException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getMessage", "getTitle", "Lbr/com/xpinc/finance/service/core/model/PaymentErrorType;", "getCodeType", "Ljava/lang/Integer;", "getCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProcessErrorDetailsException extends Exception {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Integer code;
    private final PaymentErrorType codeType;
    private final String message;
    private final String title;

    public ProcessErrorDetailsException(String str, String str2, PaymentErrorType paymentErrorType, Integer num) {
        this.message = str;
        this.title = str2;
        this.codeType = paymentErrorType;
        this.code = num;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        String str = this.message;
        String str2 = this.title;
        PaymentErrorType paymentErrorType = this.codeType;
        Integer num = this.code;
        StringBuilder sb = new StringBuilder("ProcessErrorDetailsException(message=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", codeType=");
        sb.append(paymentErrorType);
        sb.append(", code=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int iHashCode3 = 0;
        int iHashCode4 = (i2 % 2 == 0 ? (str = this.message) != null : (str = this.message) != null) ? str.hashCode() : 0;
        String str2 = this.title;
        if (str2 == null) {
            int i3 = ColorUtils + 49;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        PaymentErrorType paymentErrorType = this.codeType;
        if (paymentErrorType == null) {
            int i5 = ColorUtils + 35;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = paymentErrorType.hashCode();
        }
        Integer num = this.code;
        if (num != null) {
            int i7 = ColorUtils + 43;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                num.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode3 = num.hashCode();
        }
        return (((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final PaymentErrorType getCodeType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        PaymentErrorType paymentErrorType = this.codeType;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return paymentErrorType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Integer num = this.code;
        int i4 = i2 + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessErrorDetailsException)) {
            int i5 = i3 + 55;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        ProcessErrorDetailsException processErrorDetailsException = (ProcessErrorDetailsException) other;
        if (!Intrinsics.areEqual(this.message, processErrorDetailsException.message)) {
            int i7 = ColorUtils + 81;
            IsEnabledMessage = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.title, processErrorDetailsException.title)) {
            int i8 = IsEnabledMessage + 79;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.codeType != processErrorDetailsException.codeType) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.code, processErrorDetailsException.code))) {
            return true;
        }
        int i10 = ColorUtils + 57;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final ProcessErrorDetailsException copy(String message, String title, PaymentErrorType codeType, Integer code) {
        int i = 2 % 2;
        ProcessErrorDetailsException processErrorDetailsException = new ProcessErrorDetailsException(message, title, codeType, code);
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return processErrorDetailsException;
        }
        throw null;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.code;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PaymentErrorType component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        PaymentErrorType paymentErrorType = this.codeType;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return paymentErrorType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 64 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ProcessErrorDetailsException copy$default(ProcessErrorDetailsException processErrorDetailsException, String str, String str2, PaymentErrorType paymentErrorType, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 29;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = processErrorDetailsException.message;
            if (i7 == 0) {
                int i8 = 48 / 0;
            }
        }
        if ((i & 2) != 0) {
            int i9 = IsEnabledMessage + 97;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                str2 = processErrorDetailsException.title;
                int i10 = 26 / 0;
            } else {
                str2 = processErrorDetailsException.title;
            }
        }
        if ((i & 4) != 0) {
            paymentErrorType = processErrorDetailsException.codeType;
        }
        if ((i & 8) != 0) {
            int i11 = IsEnabledMessage + 101;
            ColorUtils = i11 % 128;
            if (i11 % 2 != 0) {
                Integer num2 = processErrorDetailsException.code;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            num = processErrorDetailsException.code;
        }
        return processErrorDetailsException.copy(str, str2, paymentErrorType, num);
    }
}
