package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TEDBankResponse;", "", "", "bankCode", "fullName", "name", "logo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/TEDBankResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBankCode", "getFullName", "getName", "getLogo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TEDBankResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String bankCode;
    private final String fullName;
    private final String logo;
    private final String name;

    public TEDBankResponse(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.bankCode = str;
        this.fullName = str2;
        this.name = str3;
        this.logo = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.bankCode;
        String str2 = this.fullName;
        String str3 = this.name;
        String str4 = this.logo;
        StringBuilder sb = new StringBuilder("TEDBankResponse(bankCode=");
        sb.append(str);
        sb.append(", fullName=");
        sb.append(str2);
        sb.append(", name=");
        sb.append(str3);
        sb.append(", logo=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.bankCode.hashCode();
        int iHashCode2 = this.fullName.hashCode();
        int iHashCode3 = this.name.hashCode();
        String str = this.logo;
        if (str == null) {
            int i3 = ColorUtils + 9;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode4 = str.hashCode();
            int i5 = ColorUtils + 73;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode4;
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getLogo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.logo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFullName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.fullName;
        if (i3 != 0) {
            int i4 = 82 / 0;
        }
        return str;
    }

    public final String getBankCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.bankCode;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.transference.service.model.TEDBankResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.finance.transference.service.model.TEDBankResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.bankCode, r6.bankCode) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.fullName, r6.fullName) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.name, r6.name) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        r6 = br.com.xpinc.finance.transference.service.model.TEDBankResponse.ColorUtils + 111;
        br.com.xpinc.finance.transference.service.model.TEDBankResponse.IsEnabledMessageCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.logo, r6.logo) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        r6 = br.com.xpinc.finance.transference.service.model.TEDBankResponse.IsEnabledMessageCompanion + 89;
        br.com.xpinc.finance.transference.service.model.TEDBankResponse.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r6 = br.com.xpinc.finance.transference.service.model.TEDBankResponse.IsEnabledMessageCompanion + 85;
        br.com.xpinc.finance.transference.service.model.TEDBankResponse.ColorUtils = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        if ((r6 % 2) != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        throw null;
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
            int r1 = br.com.xpinc.finance.transference.service.model.TEDBankResponse.ColorUtils
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.service.model.TEDBankResponse.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 79
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.finance.transference.service.model.TEDBankResponse
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.finance.transference.service.model.TEDBankResponse r6 = (br.com.xpinc.finance.transference.service.model.TEDBankResponse) r6
            java.lang.String r1 = r5.bankCode
            java.lang.String r4 = r6.bankCode
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L2b
            return r3
        L2b:
            java.lang.String r1 = r5.fullName
            java.lang.String r4 = r6.fullName
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L36
            return r3
        L36:
            java.lang.String r1 = r5.name
            java.lang.String r4 = r6.name
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L4a
            int r6 = br.com.xpinc.finance.transference.service.model.TEDBankResponse.ColorUtils
            int r6 = r6 + 111
            int r1 = r6 % 128
            br.com.xpinc.finance.transference.service.model.TEDBankResponse.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            return r3
        L4a:
            java.lang.String r1 = r5.logo
            java.lang.String r6 = r6.logo
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L5e
            int r6 = br.com.xpinc.finance.transference.service.model.TEDBankResponse.IsEnabledMessageCompanion
            int r6 = r6 + 89
            int r1 = r6 % 128
            br.com.xpinc.finance.transference.service.model.TEDBankResponse.ColorUtils = r1
            int r6 = r6 % r0
            return r3
        L5e:
            int r6 = br.com.xpinc.finance.transference.service.model.TEDBankResponse.IsEnabledMessageCompanion
            int r6 = r6 + 85
            int r1 = r6 % 128
            br.com.xpinc.finance.transference.service.model.TEDBankResponse.ColorUtils = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L6a
            return r2
        L6a:
            r6 = 0
            r6.hashCode()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.service.model.TEDBankResponse.equals(java.lang.Object):boolean");
    }

    public final TEDBankResponse copy(String bankCode, String fullName, String name, String logo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankCode, "");
        Intrinsics.checkNotNullParameter(fullName, "");
        Intrinsics.checkNotNullParameter(name, "");
        TEDBankResponse tEDBankResponse = new TEDBankResponse(bankCode, fullName, name, logo);
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return tEDBankResponse;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.logo;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.fullName;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TEDBankResponse copy$default(TEDBankResponse tEDBankResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = tEDBankResponse.bankCode;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 69;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                String str5 = tEDBankResponse.fullName;
                obj2.hashCode();
                throw null;
            }
            str2 = tEDBankResponse.fullName;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtils;
            int i5 = i4 + 125;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str6 = tEDBankResponse.name;
                throw null;
            }
            String str7 = tEDBankResponse.name;
            int i6 = i4 + 43;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str3 = str7;
        }
        if ((i & 8) != 0) {
            str4 = tEDBankResponse.logo;
            int i8 = ColorUtils + 119;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        TEDBankResponse tEDBankResponseCopy = tEDBankResponse.copy(str, str2, str3, str4);
        int i10 = IsEnabledMessageCompanion + 31;
        ColorUtils = i10 % 128;
        if (i10 % 2 == 0) {
            return tEDBankResponseCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
