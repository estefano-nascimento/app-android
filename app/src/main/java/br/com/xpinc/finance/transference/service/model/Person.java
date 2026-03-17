package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/Person;", "", "", "name", "document", "agencyCode", "accountCode", "bankName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/Person;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getDocument", "getAgencyCode", "getAccountCode", "getBankName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Person {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String accountCode;
    private final String agencyCode;
    private final String bankName;
    private final String document;
    private final String name;

    public Person(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.name = str;
        this.document = str2;
        this.agencyCode = str3;
        this.accountCode = str4;
        this.bankName = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.document;
        String str3 = this.agencyCode;
        String str4 = this.accountCode;
        String str5 = this.bankName;
        StringBuilder sb = new StringBuilder("Person(name=");
        sb.append(str);
        sb.append(", document=");
        sb.append(str2);
        sb.append(", agencyCode=");
        sb.append(str3);
        sb.append(", accountCode=");
        sb.append(str4);
        sb.append(", bankName=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.name.hashCode() * 31) + this.document.hashCode()) * 31) + this.agencyCode.hashCode()) * 31) + this.accountCode.hashCode()) * 31) + this.bankName.hashCode();
        int i4 = IsEnabledMessageCompanion + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
        return iHashCode;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.document;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.bankName;
        int i4 = i3 + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return str;
    }

    public final String getAgencyCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.agencyCode;
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccountCode() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.accountCode;
            int i4 = 29 / 0;
        } else {
            str = this.accountCode;
        }
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.transference.service.model.Person) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.finance.transference.service.model.Person) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.name, r6.name) == true) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.document, r6.document) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        r6 = br.com.xpinc.finance.transference.service.model.Person.IsEnabledMessageCompanion + 115;
        br.com.xpinc.finance.transference.service.model.Person.FlutterError = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if ((r6 % 2) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.agencyCode, r6.agencyCode) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.accountCode, r6.accountCode) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        r6 = br.com.xpinc.finance.transference.service.model.Person.IsEnabledMessageCompanion + 63;
        br.com.xpinc.finance.transference.service.model.Person.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.bankName, r6.bankName) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        r6 = br.com.xpinc.finance.transference.service.model.Person.IsEnabledMessageCompanion + 71;
        br.com.xpinc.finance.transference.service.model.Person.FlutterError = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007b, code lost:
    
        if ((r6 % 2) != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 105;
        br.com.xpinc.finance.transference.service.model.Person.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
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
            int r1 = br.com.xpinc.finance.transference.service.model.Person.IsEnabledMessageCompanion
            int r2 = r1 + 67
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.service.model.Person.FlutterError = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 83
            int r2 = r2 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r1 = r1 + 105
            int r6 = r1 % 128
            br.com.xpinc.finance.transference.service.model.Person.FlutterError = r6
            int r1 = r1 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.finance.transference.service.model.Person
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.finance.transference.service.model.Person r6 = (br.com.xpinc.finance.transference.service.model.Person) r6
            java.lang.String r1 = r5.name
            java.lang.String r2 = r6.name
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == r3) goto L32
            return r4
        L32:
            java.lang.String r1 = r5.document
            java.lang.String r2 = r6.document
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L49
            int r6 = br.com.xpinc.finance.transference.service.model.Person.IsEnabledMessageCompanion
            int r6 = r6 + 115
            int r1 = r6 % 128
            br.com.xpinc.finance.transference.service.model.Person.FlutterError = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L48
            return r3
        L48:
            return r4
        L49:
            java.lang.String r1 = r5.agencyCode
            java.lang.String r2 = r6.agencyCode
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L54
            return r4
        L54:
            java.lang.String r1 = r5.accountCode
            java.lang.String r2 = r6.accountCode
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L68
            int r6 = br.com.xpinc.finance.transference.service.model.Person.IsEnabledMessageCompanion
            int r6 = r6 + 63
            int r1 = r6 % 128
            br.com.xpinc.finance.transference.service.model.Person.FlutterError = r1
            int r6 = r6 % r0
            return r4
        L68:
            java.lang.String r1 = r5.bankName
            java.lang.String r6 = r6.bankName
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L83
            int r6 = br.com.xpinc.finance.transference.service.model.Person.IsEnabledMessageCompanion
            int r6 = r6 + 71
            int r1 = r6 % 128
            br.com.xpinc.finance.transference.service.model.Person.FlutterError = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L7e
            return r4
        L7e:
            r6 = 0
            r6.hashCode()
            throw r6
        L83:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.service.model.Person.equals(java.lang.Object):boolean");
    }

    public final Person copy(String name, String document, String agencyCode, String accountCode, String bankName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(document, "");
        Intrinsics.checkNotNullParameter(agencyCode, "");
        Intrinsics.checkNotNullParameter(accountCode, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        Person person = new Person(name, document, agencyCode, accountCode, bankName);
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 77 / 0;
        }
        return person;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankName;
        int i5 = i2 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.accountCode;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.agencyCode;
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.document;
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.name;
            int i4 = 60 / 0;
        } else {
            str = this.name;
        }
        int i5 = i2 + 61;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ Person copy$default(Person person, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = person.name;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 77;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                String str7 = person.document;
                throw null;
            }
            str2 = person.document;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = person.agencyCode;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 73;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str4 = person.accountCode;
            int i7 = i4 + 5;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = person.bankName;
        }
        return person.copy(str6, str8, str9, str10, str5);
    }
}
