package br.com.xpinc.finance.navigations.model.bankcontacts.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/PixKeyContact;", "", "", "accountId", Constants.KEY, "type", "nickName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/PixKeyContact;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccountId", "getKey", "getType", "getNickName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixKeyContact {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String accountId;
    private final String key;
    private final String nickName;
    private final String type;

    public PixKeyContact(String str, String str2, String str3, String str4) {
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
        StringBuilder sb = new StringBuilder("PixKeyContact(accountId=");
        sb.append(str);
        sb.append(", key=");
        sb.append(str2);
        sb.append(", type=");
        sb.append(str3);
        sb.append(", nickName=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.accountId.hashCode();
        int iHashCode2 = this.key.hashCode();
        int iHashCode3 = this.type.hashCode();
        String str = this.nickName;
        if (str == null) {
            int i3 = IsEnabledMessage + 75;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 83;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            i = 0;
        } else {
            int iHashCode4 = str.hashCode();
            int i8 = ColorUtils + 3;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            i = iHashCode4;
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getNickName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.nickName;
        }
        throw null;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccountId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.accountId;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r1 = r1 + 113;
        br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.accountId, r6.accountId) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.IsEnabledMessage + 53;
        br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.ColorUtils = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if ((r6 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.key, r6.key) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        r6 = br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.IsEnabledMessage + 37;
        br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.type, r6.type) == true) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.nickName, r6.nickName) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        r6 = br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.ColorUtils + 99;
        br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        return true;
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
            int r1 = br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.IsEnabledMessage
            int r2 = r1 + 99
            int r3 = r2 % 128
            br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.ColorUtils = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 66
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact
            if (r2 != 0) goto L25
            int r1 = r1 + 113
            int r6 = r1 % 128
            br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.ColorUtils = r6
            int r1 = r1 % r0
            return r4
        L25:
            br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact r6 = (br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact) r6
            java.lang.String r1 = r5.accountId
            java.lang.String r2 = r6.accountId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L42
            int r6 = br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.IsEnabledMessage
            int r6 = r6 + 53
            int r1 = r6 % 128
            br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.ColorUtils = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L3d
            return r4
        L3d:
            r6 = 0
            r6.hashCode()
            throw r6
        L42:
            java.lang.String r1 = r5.key
            java.lang.String r2 = r6.key
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L56
            int r6 = br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.IsEnabledMessage
            int r6 = r6 + 37
            int r1 = r6 % 128
            br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        L56:
            java.lang.String r1 = r5.type
            java.lang.String r2 = r6.type
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == r3) goto L61
            return r4
        L61:
            java.lang.String r1 = r5.nickName
            java.lang.String r6 = r6.nickName
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L75
            int r6 = br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.ColorUtils
            int r6 = r6 + 99
            int r1 = r6 % 128
            br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        L75:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact.equals(java.lang.Object):boolean");
    }

    public final PixKeyContact copy(String accountId, String key, String type, String nickName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountId, "");
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(type, "");
        PixKeyContact pixKeyContact = new PixKeyContact(accountId, key, type, nickName);
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixKeyContact;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.nickName;
        int i5 = i3 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 1 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.key;
        int i4 = i3 + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountId;
        int i5 = i2 + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PixKeyContact copy$default(PixKeyContact pixKeyContact, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 91;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                str = pixKeyContact.accountId;
                int i7 = 53 / 0;
            } else {
                str = pixKeyContact.accountId;
            }
        }
        if ((i & 2) != 0) {
            str2 = pixKeyContact.key;
        }
        if ((i & 4) != 0) {
            str3 = pixKeyContact.type;
        }
        if ((i & 8) != 0) {
            int i8 = i3 + 11;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str4 = pixKeyContact.nickName;
        }
        return pixKeyContact.copy(str, str2, str3, str4);
    }
}
