package br.com.xpinc.commons.shared.sse.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/shared/sse/model/AccountDataResponse;", "", "", "account", "brand", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/commons/shared/sse/model/AccountDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccount", "getBrand"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountDataResponse {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String account;
    private final String brand;

    public AccountDataResponse(@Json(name = "account") String str, @Json(name = "brand") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.account = str;
        this.brand = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.account;
        String str2 = this.brand;
        StringBuilder sb = new StringBuilder("AccountDataResponse(account=");
        sb.append(str);
        sb.append(", brand=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.account.hashCode() * 31) + this.brand.hashCode();
        int i4 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBrand() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.brand;
        int i5 = i2 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.account;
        int i4 = i2 + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r6 instanceof br.com.xpinc.commons.shared.sse.model.AccountDataResponse) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r6 = (br.com.xpinc.commons.shared.sse.model.AccountDataResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.account, r6.account) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        r6 = br.com.xpinc.commons.shared.sse.model.AccountDataResponse.IsEnabledMessageCompanion;
        r1 = r6 + 61;
        br.com.xpinc.commons.shared.sse.model.AccountDataResponse.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
        r6 = r6 + 51;
        br.com.xpinc.commons.shared.sse.model.AccountDataResponse.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if ((r6 % 2) != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.brand, r6.brand) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        r1 = r1 + 55;
        br.com.xpinc.commons.shared.sse.model.AccountDataResponse.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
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
            int r1 = br.com.xpinc.commons.shared.sse.model.AccountDataResponse.IsEnabledMessageCompanion
            int r2 = r1 + 53
            int r3 = r2 % 128
            br.com.xpinc.commons.shared.sse.model.AccountDataResponse.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L15
            int r2 = r4 / r4
            if (r5 != r6) goto L18
            goto L17
        L15:
            if (r5 != r6) goto L18
        L17:
            return r3
        L18:
            boolean r2 = r6 instanceof br.com.xpinc.commons.shared.sse.model.AccountDataResponse
            if (r2 == 0) goto L4c
            br.com.xpinc.commons.shared.sse.model.AccountDataResponse r6 = (br.com.xpinc.commons.shared.sse.model.AccountDataResponse) r6
            java.lang.String r1 = r5.account
            java.lang.String r2 = r6.account
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L40
            int r6 = br.com.xpinc.commons.shared.sse.model.AccountDataResponse.IsEnabledMessageCompanion
            int r1 = r6 + 61
            int r2 = r1 % 128
            br.com.xpinc.commons.shared.sse.model.AccountDataResponse.IsEnabledMessage = r2
            int r1 = r1 % r0
            int r6 = r6 + 51
            int r1 = r6 % 128
            br.com.xpinc.commons.shared.sse.model.AccountDataResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L3b
            return r4
        L3b:
            r6 = 0
            r6.hashCode()
            throw r6
        L40:
            java.lang.String r0 = r5.brand
            java.lang.String r6 = r6.brand
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L4b
            return r4
        L4b:
            return r3
        L4c:
            int r1 = r1 + 55
            int r6 = r1 % 128
            br.com.xpinc.commons.shared.sse.model.AccountDataResponse.IsEnabledMessage = r6
            int r1 = r1 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.shared.sse.model.AccountDataResponse.equals(java.lang.Object):boolean");
    }

    public final AccountDataResponse copy(@Json(name = "account") String account, @Json(name = "brand") String brand) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(brand, "");
        AccountDataResponse accountDataResponse = new AccountDataResponse(account, brand);
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return accountDataResponse;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.brand;
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AccountDataResponse copy$default(AccountDataResponse accountDataResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str3 = accountDataResponse.account;
                obj2.hashCode();
                throw null;
            }
            str = accountDataResponse.account;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                String str4 = accountDataResponse.brand;
                throw null;
            }
            str2 = accountDataResponse.brand;
        }
        AccountDataResponse accountDataResponseCopy = accountDataResponse.copy(str, str2);
        int i5 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return accountDataResponseCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
