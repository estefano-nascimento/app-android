package br.com.xpinc.credit.network.exception;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B+\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ4\u0010\t\u001a\u00020\u00002\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0014"}, d2 = {"Lbr/com/xpinc/credit/network/exception/ResponseException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "errorType", "errorTitle", "errorSubtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/network/exception/ResponseException;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ResponseException extends Exception {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ResponseException(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 71;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str2 = null;
        }
        this(str, str2, (i & 4) != 0 ? null : str3);
    }

    public ResponseException(@Json(name = "errorType") String str, @Json(name = "errorTitle") String str2, @Json(name = "errorSubtitle") String str3) {
        this.IsEnabledMessage = str;
        this.FlutterError = str2;
        this.IsEnabledMessageCompanion = str3;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        String str2 = this.FlutterError;
        String str3 = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("ResponseException(IsEnabledMessage=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(str2);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.IsEnabledMessage;
        int iHashCode = 0;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.FlutterError;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.IsEnabledMessageCompanion;
        if (str3 != null) {
            int i4 = ColorUtilsCompanion + 71;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = str3.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == p0) {
            int i4 = i3 + 27;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 58 / 0;
            }
            return true;
        }
        if (!(p0 instanceof ResponseException)) {
            int i6 = i3 + 121;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        ResponseException responseException = (ResponseException) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessage, responseException.IsEnabledMessage)) {
            int i8 = ColorUtilsCompanion + 113;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.FlutterError, responseException.FlutterError)) {
            return Intrinsics.areEqual(this.IsEnabledMessageCompanion, responseException.IsEnabledMessageCompanion);
        }
        int i10 = ColorUtilsCompanion + 107;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final ResponseException copy(@Json(name = "errorType") String errorType, @Json(name = "errorTitle") String errorTitle, @Json(name = "errorSubtitle") String errorSubtitle) {
        int i = 2 % 2;
        ResponseException responseException = new ResponseException(errorType, errorTitle, errorSubtitle);
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return responseException;
        }
        throw null;
    }

    public static /* synthetic */ ResponseException copy$default(ResponseException responseException, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 3;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = responseException.IsEnabledMessage;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 117;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str2 = responseException.FlutterError;
        }
        if ((i & 4) != 0) {
            str3 = responseException.IsEnabledMessageCompanion;
        }
        return responseException.copy(str, str2, str3);
    }

    public ResponseException() {
        this(null, null, null, 7, null);
    }
}
