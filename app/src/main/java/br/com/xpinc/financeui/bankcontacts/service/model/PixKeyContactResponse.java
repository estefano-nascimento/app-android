package br.com.xpinc.financeui.bankcontacts.service.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/model/PixKeyContactResponse;", "", "", "accountId", Constants.KEY, "type", "nickName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/service/model/PixKeyContactResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccountId", "getKey", "getType", "getNickName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixKeyContactResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String accountId;
    private final String key;
    private final String nickName;
    private final String type;

    public PixKeyContactResponse(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.accountId = str;
        this.key = str2;
        this.type = str3;
        this.nickName = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.accountId;
        String str2 = this.key;
        String str3 = this.type;
        String str4 = this.nickName;
        StringBuilder sb = new StringBuilder("PixKeyContactResponse(accountId=");
        sb.append(str);
        sb.append(", key=");
        sb.append(str2);
        sb.append(", type=");
        sb.append(str3);
        sb.append(", nickName=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041 A[PHI: r1 r3 r4 r5
      0x0041: PHI (r1v14 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r3v7 int) = (r3v1 int), (r3v9 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r4v5 int) = (r4v1 int), (r4v7 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[PHI: r1 r3 r4
      0x003f: PHI (r1v6 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r3v2 int) = (r3v1 int), (r3v9 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r4v2 int) = (r4v1 int), (r4v7 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.service.model.PixKeyContactResponse.FlutterError
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.service.model.PixKeyContactResponse.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L29
            java.lang.String r1 = r7.accountId
            int r1 = r1.hashCode()
            java.lang.String r3 = r7.key
            int r3 = r3.hashCode()
            java.lang.String r4 = r7.type
            int r4 = r4.hashCode()
            java.lang.String r5 = r7.nickName
            r6 = 62
            int r6 = r6 / r2
            if (r5 != 0) goto L41
            goto L3f
        L29:
            java.lang.String r1 = r7.accountId
            int r1 = r1.hashCode()
            java.lang.String r3 = r7.key
            int r3 = r3.hashCode()
            java.lang.String r4 = r7.type
            int r4 = r4.hashCode()
            java.lang.String r5 = r7.nickName
            if (r5 != 0) goto L41
        L3f:
            r5 = r2
            goto L45
        L41:
            int r5 = r5.hashCode()
        L45:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r3 = br.com.xpinc.financeui.bankcontacts.service.model.PixKeyContactResponse.ColorUtils
            int r3 = r3 + 101
            int r4 = r3 % 128
            br.com.xpinc.financeui.bankcontacts.service.model.PixKeyContactResponse.FlutterError = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L5c
            r0 = 46
            int r0 = r0 / r2
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.service.model.PixKeyContactResponse.hashCode():int");
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getNickName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.nickName;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.key;
        }
        throw null;
    }

    public final String getAccountId() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountId;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixKeyContactResponse)) {
            return false;
        }
        PixKeyContactResponse pixKeyContactResponse = (PixKeyContactResponse) other;
        if (!Intrinsics.areEqual(this.accountId, pixKeyContactResponse.accountId)) {
            int i2 = ColorUtils + 79;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.key, pixKeyContactResponse.key)) {
            int i3 = ColorUtils + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.type, pixKeyContactResponse.type)) {
            int i5 = FlutterError + 23;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.nickName, pixKeyContactResponse.nickName)) {
            return true;
        }
        int i7 = ColorUtils + 59;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final PixKeyContactResponse copy(String accountId, String key, String type, String nickName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountId, "");
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(type, "");
        PixKeyContactResponse pixKeyContactResponse = new PixKeyContactResponse(accountId, key, type, nickName);
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 36 / 0;
        }
        return pixKeyContactResponse;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.nickName;
        int i4 = i3 + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.type;
        int i4 = i3 + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.key;
            int i4 = 18 / 0;
        } else {
            str = this.key;
        }
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountId;
        }
        throw null;
    }

    public static /* synthetic */ PixKeyContactResponse copy$default(PixKeyContactResponse pixKeyContactResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 123;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                String str5 = pixKeyContactResponse.accountId;
                throw null;
            }
            str = pixKeyContactResponse.accountId;
        }
        if ((i & 2) != 0) {
            str2 = pixKeyContactResponse.key;
        }
        if ((i & 4) != 0) {
            str3 = pixKeyContactResponse.type;
            int i4 = FlutterError + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i & 8) != 0) {
            int i6 = FlutterError + 67;
            int i7 = i6 % 128;
            ColorUtils = i7;
            int i8 = i6 % 2;
            str4 = pixKeyContactResponse.nickName;
            int i9 = i7 + 113;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
        return pixKeyContactResponse.copy(str, str2, str3, str4);
    }
}
