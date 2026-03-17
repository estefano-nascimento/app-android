package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/exceptions/UserStatusRequestException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "httpCode", "", "message", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/exceptions/UserStatusRequestException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/Integer;", "getHttpCode", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserStatusRequestException extends Exception {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Integer httpCode;
    private final String message;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserStatusRequestException(Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            num = null;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = null;
        }
        this(num, str);
    }

    public UserStatusRequestException(Integer num, String str) {
        this.httpCode = num;
        this.message = str;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        Integer num = this.httpCode;
        String str = this.message;
        StringBuilder sb = new StringBuilder("UserStatusRequestException(httpCode=");
        sb.append(num);
        sb.append(", message=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 63 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        Integer num = this.httpCode;
        if (num == null) {
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
            int i4 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String str = this.message;
        int iHashCode2 = (iHashCode * 31) + (str != null ? str.hashCode() : 0);
        int i6 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return iHashCode2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.message;
        if (i3 == 0) {
            int i4 = 5 / 0;
        }
        return str;
    }

    public final Integer getHttpCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Integer num = this.httpCode;
        int i4 = i3 + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof UserStatusRequestException)) {
            return false;
        }
        UserStatusRequestException userStatusRequestException = (UserStatusRequestException) other;
        if (!Intrinsics.areEqual(this.httpCode, userStatusRequestException.httpCode)) {
            int i3 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.message, userStatusRequestException.message)) {
            return true;
        }
        int i5 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final UserStatusRequestException copy(Integer httpCode, String message) {
        int i = 2 % 2;
        UserStatusRequestException userStatusRequestException = new UserStatusRequestException(httpCode, message);
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return userStatusRequestException;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Integer component1() {
        Integer num;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            num = this.httpCode;
            int i4 = 93 / 0;
        } else {
            num = this.httpCode;
        }
        int i5 = i3 + 87;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public static /* synthetic */ UserStatusRequestException copy$default(UserStatusRequestException userStatusRequestException, Integer num, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Integer num2 = userStatusRequestException.httpCode;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            num = userStatusRequestException.httpCode;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str = userStatusRequestException.message;
        }
        return userStatusRequestException.copy(num, str);
    }

    public UserStatusRequestException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
