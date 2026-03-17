package br.com.xpinc.finance.service.core.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001d\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/ProcessErrorDetails;", "", "", "code", "codeType", "", "title", "message", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "copy", "(IILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/service/core/model/ProcessErrorDetails;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getCode", "getCodeType", "Ljava/lang/String;", "getTitle", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProcessErrorDetails {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final int code;
    private final int codeType;
    private final String message;
    private final String title;

    public ProcessErrorDetails(int i, int i2, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.code = i;
        this.codeType = i2;
        this.title = str;
        this.message = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.code;
        int i3 = this.codeType;
        String str = this.title;
        String str2 = this.message;
        StringBuilder sb = new StringBuilder("ProcessErrorDetails(code=");
        sb.append(i2);
        sb.append(", codeType=");
        sb.append(i3);
        sb.append(", title=");
        sb.append(str);
        sb.append(", message=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.code * 31) + this.codeType) * 31) + this.title.hashCode()) * 31) + this.message.hashCode();
        int i4 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCodeType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.codeType;
        if (i3 == 0) {
            int i5 = 6 / 0;
        }
        return i4;
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.code;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessErrorDetails)) {
            return false;
        }
        ProcessErrorDetails processErrorDetails = (ProcessErrorDetails) other;
        if (this.code != processErrorDetails.code) {
            int i2 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (this.codeType != processErrorDetails.codeType) {
            int i4 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.title, processErrorDetails.title)) {
            return Intrinsics.areEqual(this.message, processErrorDetails.message);
        }
        int i6 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ProcessErrorDetails copy(int code, int codeType, String title, String message) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(message, "");
        ProcessErrorDetails processErrorDetails = new ProcessErrorDetails(code, codeType, title, message);
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return processErrorDetails;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 58 / 0;
        }
        return str;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.codeType;
        int i6 = i3 + 77;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.code;
        int i6 = i2 + 5;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ProcessErrorDetails copy$default(ProcessErrorDetails processErrorDetails, int i, int i2, String str, String str2, int i3, Object obj) {
        int i4 = 2 % 2;
        if ((i3 & 1) != 0) {
            i = processErrorDetails.code;
        }
        if ((i3 & 2) != 0) {
            i2 = processErrorDetails.codeType;
        }
        if ((i3 & 4) != 0) {
            int i5 = IsEnabledMessage;
            int i6 = i5 + 75;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            String str3 = processErrorDetails.title;
            int i8 = i5 + 39;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str = str3;
        }
        if ((i3 & 8) != 0) {
            int i10 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                String str4 = processErrorDetails.message;
                throw null;
            }
            str2 = processErrorDetails.message;
        }
        return processErrorDetails.copy(i, i2, str, str2);
    }
}
