package br.com.xpinc.xp.local.auth.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/xp/local/auth/model/InfoException;", "", "", "errorCode", "errorMessage", "", "errorDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Object;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lbr/com/xpinc/xp/local/auth/model/InfoException;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getErrorCode", "Ljava/lang/Object;", "getErrorDetails", "getErrorMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class InfoException extends Throwable {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String errorCode;
    private final Object errorDetails;
    private final String errorMessage;

    public InfoException(String str, String str2, Object obj) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(obj, "");
        this.errorCode = str;
        this.errorMessage = str2;
        this.errorDetails = obj;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        String str = this.errorCode;
        String str2 = this.errorMessage;
        Object obj = this.errorDetails;
        StringBuilder sb = new StringBuilder("InfoException(errorCode=");
        sb.append(str);
        sb.append(", errorMessage=");
        sb.append(str2);
        sb.append(", errorDetails=");
        sb.append(obj);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.errorCode.hashCode() * 31) + this.errorMessage.hashCode()) * 31) + this.errorDetails.hashCode();
        int i4 = IsEnabledMessageCompanion + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getErrorMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.errorMessage;
        int i4 = i3 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Object getErrorDetails() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Object obj = this.errorDetails;
        int i5 = i2 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return obj;
    }

    public final String getErrorCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.errorCode;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfoException)) {
            return false;
        }
        InfoException infoException = (InfoException) other;
        if (!Intrinsics.areEqual(this.errorCode, infoException.errorCode)) {
            int i2 = IsEnabledMessageCompanion + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.errorMessage, infoException.errorMessage)) {
            return Intrinsics.areEqual(this.errorDetails, infoException.errorDetails);
        }
        int i4 = IsEnabledMessageCompanion + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final InfoException copy(String errorCode, String errorMessage, Object errorDetails) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(errorCode, "");
        Intrinsics.checkNotNullParameter(errorMessage, "");
        Intrinsics.checkNotNullParameter(errorDetails, "");
        InfoException infoException = new InfoException(errorCode, errorMessage, errorDetails);
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return infoException;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Object component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Object obj = this.errorDetails;
        int i4 = i2 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return obj;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.errorMessage;
        int i5 = i2 + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.errorCode;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ InfoException copy$default(InfoException infoException, String str, String str2, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            String str3 = infoException.errorCode;
            int i6 = i3 + 61;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 4;
            }
            str = str3;
        }
        if ((i & 2) != 0) {
            str2 = infoException.errorMessage;
        }
        if ((i & 4) != 0) {
            obj = infoException.errorDetails;
        }
        return infoException.copy(str, str2, obj);
    }
}
