package br.com.xpinc.stock.commons.data.model;

import com.squareup.moshi.JsonClass;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "This class is deprecated for ErrorResponse", replaceWith = @ReplaceWith(expression = "StockErrorResponse", imports = {}))
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "", "", "Code", "Environment", "Title", "Message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCode", "getEnvironment", "getTitle", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ErrorResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String Code;
    private final String Environment;
    private final String Message;
    private final String Title;

    public ErrorResponse(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.Code = str;
        this.Environment = str2;
        this.Title = str3;
        this.Message = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ErrorResponse(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 109;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 69 / 0;
            }
            int i4 = 2 % 2;
            str = "";
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage;
            int i6 = i5 + 19;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 67;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            str2 = "";
        }
        str3 = (i & 4) != 0 ? "" : str3;
        if ((i & 8) != 0) {
            int i11 = 2 % 2;
            str4 = "";
        }
        this(str, str2, str3, str4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.Code;
        String str2 = this.Environment;
        String str3 = this.Title;
        String str4 = this.Message;
        StringBuilder sb = new StringBuilder("ErrorResponse(Code=");
        sb.append(str);
        sb.append(", Environment=");
        sb.append(str2);
        sb.append(", Title=");
        sb.append(str3);
        sb.append(", Message=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.Code.hashCode();
        return i3 != 0 ? (((((iHashCode >>> 74) + this.Environment.hashCode()) >>> 91) * this.Title.hashCode()) / 102) << this.Message.hashCode() : (((((iHashCode * 31) + this.Environment.hashCode()) * 31) + this.Title.hashCode()) * 31) + this.Message.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.Title;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
        return str;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.Message;
        int i4 = i3 + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getEnvironment() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.Environment;
            int i4 = 21 / 0;
        } else {
            str = this.Environment;
        }
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.Code;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.commons.data.model.ErrorResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.stock.commons.data.model.ErrorResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.Code, r6.Code) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r6 = br.com.xpinc.stock.commons.data.model.ErrorResponse.ColorUtilsCompanion + 61;
        br.com.xpinc.stock.commons.data.model.ErrorResponse.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.Environment, r6.Environment) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.Title, r6.Title) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.Message, r6.Message) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        r6 = br.com.xpinc.stock.commons.data.model.ErrorResponse.ColorUtilsCompanion + 83;
        br.com.xpinc.stock.commons.data.model.ErrorResponse.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if ((r6 % 2) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commons.data.model.ErrorResponse.IsEnabledMessage
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.data.model.ErrorResponse.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            r1 = 44
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.stock.commons.data.model.ErrorResponse
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.stock.commons.data.model.ErrorResponse r6 = (br.com.xpinc.stock.commons.data.model.ErrorResponse) r6
            java.lang.String r1 = r5.Code
            java.lang.String r4 = r6.Code
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L34
            int r6 = br.com.xpinc.stock.commons.data.model.ErrorResponse.ColorUtilsCompanion
            int r6 = r6 + 61
            int r1 = r6 % 128
            br.com.xpinc.stock.commons.data.model.ErrorResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r3
        L34:
            java.lang.String r1 = r5.Environment
            java.lang.String r4 = r6.Environment
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L3f
            return r3
        L3f:
            java.lang.String r1 = r5.Title
            java.lang.String r4 = r6.Title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 == 0) goto L65
            java.lang.String r1 = r5.Message
            java.lang.String r6 = r6.Message
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L54
            return r3
        L54:
            int r6 = br.com.xpinc.stock.commons.data.model.ErrorResponse.ColorUtilsCompanion
            int r6 = r6 + 83
            int r1 = r6 % 128
            br.com.xpinc.stock.commons.data.model.ErrorResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L60
            return r2
        L60:
            r6 = 0
            r6.hashCode()
            throw r6
        L65:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.data.model.ErrorResponse.equals(java.lang.Object):boolean");
    }

    public final ErrorResponse copy(String Code, String Environment, String Title, String Message) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(Code, "");
        Intrinsics.checkNotNullParameter(Environment, "");
        Intrinsics.checkNotNullParameter(Title, "");
        Intrinsics.checkNotNullParameter(Message, "");
        ErrorResponse errorResponse = new ErrorResponse(Code, Environment, Title, Message);
        int i2 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return errorResponse;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.Message;
        if (i3 == 0) {
            int i4 = 1 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.Title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.Environment;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.Code;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ErrorResponse copy$default(ErrorResponse errorResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 23;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = errorResponse.Code;
        }
        if ((i & 2) != 0) {
            str2 = errorResponse.Environment;
            int i5 = i4 + 115;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str3 = errorResponse.Title;
        }
        if ((i & 8) != 0) {
            int i9 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            str4 = errorResponse.Message;
        }
        return errorResponse.copy(str, str2, str3, str4);
    }

    public ErrorResponse() {
        this(null, null, null, null, 15, null);
    }
}
