package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ|\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b+\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b,\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b-\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b.\u0010\u0012R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b1\u0010\u0012R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b2\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b4\u0010\u001e"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/BeneficiaryTed;", "", "", "nickname", "name", "document", "bankName", "personType", "accountType", "", "financialInstitution", "agencyCode", "account", "", "saveContact", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Z)V", "toJson", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "()J", "component8", "component9", "component10", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/finance/transference/service/model/BeneficiaryTed;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNickname", "getName", "getDocument", "getBankName", "getPersonType", "getAccountType", "J", "getFinancialInstitution", "getAgencyCode", "getAccount", "Z", "getSaveContact"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BeneficiaryTed {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String account;
    private final String accountType;
    private final String agencyCode;
    private final String bankName;
    private final String document;
    private final long financialInstitution;
    private final String name;
    private final String nickname;
    private final String personType;
    private final boolean saveContact;

    public BeneficiaryTed(String str, String str2, String str3, String str4, String str5, String str6, long j, String str7, String str8, boolean z) {
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(str8, "");
        this.nickname = str;
        this.name = str2;
        this.document = str3;
        this.bankName = str4;
        this.personType = str5;
        this.accountType = str6;
        this.financialInstitution = j;
        this.agencyCode = str7;
        this.account = str8;
        this.saveContact = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BeneficiaryTed(String str, String str2, String str3, String str4, String str5, String str6, long j, String str7, String str8, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str9;
        String str10;
        String str11;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str9 = null;
        } else {
            str9 = str;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            str10 = null;
        } else {
            str10 = str2;
        }
        String str12 = (i & 4) != 0 ? null : str3;
        if ((i & 16) != 0) {
            int i6 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            str11 = null;
        } else {
            str11 = str5;
        }
        this(str9, str10, str12, str4, str11, str6, j, str7, str8, z);
    }

    public final String toJson() throws JSONException {
        int i = 2 % 2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("nickname", this.nickname);
        jSONObject.put("name", this.name);
        jSONObject.put("document", this.document);
        jSONObject.put("bankName", this.bankName);
        jSONObject.put("personType", this.personType);
        jSONObject.put("accountType", this.accountType);
        jSONObject.put("financialInstitution", this.financialInstitution);
        jSONObject.put("agencyCode", this.agencyCode);
        jSONObject.put("account", this.account);
        jSONObject.put("saveContact", this.saveContact);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.nickname;
        String str2 = this.name;
        String str3 = this.document;
        String str4 = this.bankName;
        String str5 = this.personType;
        String str6 = this.accountType;
        long j = this.financialInstitution;
        String str7 = this.agencyCode;
        String str8 = this.account;
        boolean z = this.saveContact;
        StringBuilder sb = new StringBuilder("BeneficiaryTed(nickname=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", document=");
        sb.append(str3);
        sb.append(", bankName=");
        sb.append(str4);
        sb.append(", personType=");
        sb.append(str5);
        sb.append(", accountType=");
        sb.append(str6);
        sb.append(", financialInstitution=");
        sb.append(j);
        sb.append(", agencyCode=");
        sb.append(str7);
        sb.append(", account=");
        sb.append(str8);
        sb.append(", saveContact=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v25 java.lang.String) = (r1v4 java.lang.String), (r1v27 java.lang.String) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v6 int) = (r3v0 int), (r3v7 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v7 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L15
            java.lang.String r1 = r7.nickname
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            java.lang.String r1 = r7.nickname
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L2d
        L1c:
            int r1 = r1.hashCode()
            int r4 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage
            int r4 = r4 + 29
            int r5 = r4 % 128
            br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L2d
            int r4 = r0 / r0
        L2d:
            java.lang.String r4 = r7.name
            if (r4 != 0) goto L3c
            int r4 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage
            int r4 = r4 + 119
            int r5 = r4 % 128
            br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            r4 = r2
            goto L40
        L3c:
            int r4 = r4.hashCode()
        L40:
            java.lang.String r5 = r7.document
            if (r5 != 0) goto L45
            goto L49
        L45:
            int r2 = r5.hashCode()
        L49:
            java.lang.String r5 = r7.bankName
            int r5 = r5.hashCode()
            java.lang.String r6 = r7.personType
            if (r6 == 0) goto L57
            int r3 = r6.hashCode()
        L57:
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            java.lang.String r2 = r7.accountType
            int r2 = r2.hashCode()
            int r1 = r1 + r2
            int r1 = r1 * 31
            long r2 = r7.financialInstitution
            int r2 = kotlin.UByte$$ExternalSyntheticBackport0.m(r2)
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r7.agencyCode
            int r2 = r2.hashCode()
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r7.account
            int r2 = r2.hashCode()
            int r1 = r1 + r2
            int r1 = r1 * 31
            boolean r2 = r7.saveContact
            int r2 = kotlin.UByte$$ExternalSyntheticBackport0.m(r2)
            int r1 = r1 + r2
            int r2 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage
            int r2 = r2 + 87
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.service.model.BeneficiaryTed.hashCode():int");
    }

    public final boolean getSaveContact() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.saveContact;
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return z;
    }

    public final String getPersonType() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.personType;
            int i4 = 32 / 0;
        } else {
            str = this.personType;
        }
        int i5 = i3 + 9;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 55 / 0;
        }
        return str;
    }

    public final String getNickname() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.nickname;
            int i4 = 89 / 0;
        } else {
            str = this.nickname;
        }
        int i5 = i2 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    public final String getName() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.name;
            int i4 = 33 / 0;
        } else {
            str = this.name;
        }
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long getFinancialInstitution() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.financialInstitution;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.document;
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        return str;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bankName;
        }
        throw null;
    }

    public final String getAgencyCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.agencyCode;
        int i5 = i3 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccountType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountType;
        }
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.account;
        int i4 = i2 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r8 instanceof br.com.xpinc.finance.transference.service.model.BeneficiaryTed) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r1 = r1 + 83;
        br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r8 = (br.com.xpinc.finance.transference.service.model.BeneficiaryTed) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.nickname, r8.nickname) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.name, r8.name) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.document, r8.document) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        r8 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion + 99;
        br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if ((r8 % 2) != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        r8 = 5 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.bankName, r8.bankName) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.personType, r8.personType) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0073, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.accountType, r8.accountType) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0075, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
    
        if (r7.financialInstitution == r8.financialInstitution) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        r8 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage + 75;
        br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion = r8 % 128;
        r8 = r8 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0090, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.agencyCode, r8.agencyCode) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0092, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.account, r8.account) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009d, code lost:
    
        r8 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion + 63;
        br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a6, code lost:
    
        if ((r8 % 2) != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a8, code lost:
    
        r8 = 9 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ab, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
    
        if (r7.saveContact == r8.saveContact) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b2, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage
            int r2 = r1 + 113
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 49
            int r2 = r2 / r4
            if (r7 != r8) goto L19
            goto L18
        L16:
            if (r7 != r8) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r8 instanceof br.com.xpinc.finance.transference.service.model.BeneficiaryTed
            if (r2 != 0) goto L25
            int r1 = r1 + 83
            int r8 = r1 % 128
            br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion = r8
            int r1 = r1 % r0
            return r4
        L25:
            br.com.xpinc.finance.transference.service.model.BeneficiaryTed r8 = (br.com.xpinc.finance.transference.service.model.BeneficiaryTed) r8
            java.lang.String r1 = r7.nickname
            java.lang.String r2 = r8.nickname
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            java.lang.String r1 = r7.name
            java.lang.String r2 = r8.name
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3d
            return r4
        L3d:
            java.lang.String r1 = r7.document
            java.lang.String r2 = r8.document
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L55
            int r8 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion
            int r8 = r8 + 99
            int r1 = r8 % 128
            br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage = r1
            int r8 = r8 % r0
            if (r8 != 0) goto L54
            r8 = 5
            int r8 = r8 / r4
        L54:
            return r4
        L55:
            java.lang.String r1 = r7.bankName
            java.lang.String r2 = r8.bankName
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L60
            return r4
        L60:
            java.lang.String r1 = r7.personType
            java.lang.String r2 = r8.personType
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L6b
            return r4
        L6b:
            java.lang.String r1 = r7.accountType
            java.lang.String r2 = r8.accountType
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L76
            return r4
        L76:
            long r1 = r7.financialInstitution
            long r5 = r8.financialInstitution
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L88
            int r8 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage
            int r8 = r8 + 75
            int r1 = r8 % 128
            br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion = r1
            int r8 = r8 % r0
            return r4
        L88:
            java.lang.String r1 = r7.agencyCode
            java.lang.String r2 = r8.agencyCode
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L93
            return r4
        L93:
            java.lang.String r1 = r7.account
            java.lang.String r2 = r8.account
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto Lac
            int r8 = br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessageCompanion
            int r8 = r8 + 63
            int r1 = r8 % 128
            br.com.xpinc.finance.transference.service.model.BeneficiaryTed.IsEnabledMessage = r1
            int r8 = r8 % r0
            if (r8 != 0) goto Lab
            r8 = 9
            int r8 = r8 / r4
        Lab:
            return r4
        Lac:
            boolean r0 = r7.saveContact
            boolean r8 = r8.saveContact
            if (r0 == r8) goto Lb3
            return r4
        Lb3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.service.model.BeneficiaryTed.equals(java.lang.Object):boolean");
    }

    public final BeneficiaryTed copy(String nickname, String name, String document, String bankName, String personType, String accountType, long financialInstitution, String agencyCode, String account, boolean saveContact) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        Intrinsics.checkNotNullParameter(agencyCode, "");
        Intrinsics.checkNotNullParameter(account, "");
        BeneficiaryTed beneficiaryTed = new BeneficiaryTed(nickname, name, document, bankName, personType, accountType, financialInstitution, agencyCode, account, saveContact);
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return beneficiaryTed;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.account;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 56 / 0;
        }
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.agencyCode;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final long component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        long j = this.financialInstitution;
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.accountType;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.personType;
            int i4 = 98 / 0;
        } else {
            str = this.personType;
        }
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankName;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.document;
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        return str;
    }

    public final boolean component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.saveContact;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.nickname;
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ BeneficiaryTed copy$default(BeneficiaryTed beneficiaryTed, String str, String str2, String str3, String str4, String str5, String str6, long j, String str7, String str8, boolean z, int i, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        boolean z2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 49;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 125;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str9 = beneficiaryTed.nickname;
        } else {
            str9 = str;
        }
        String str15 = (i & 2) != 0 ? beneficiaryTed.name : str2;
        if ((i & 4) != 0) {
            int i8 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                str10 = beneficiaryTed.document;
                int i9 = 8 / 0;
            } else {
                str10 = beneficiaryTed.document;
            }
        } else {
            str10 = str3;
        }
        Object obj2 = null;
        if ((i & 8) != 0) {
            int i10 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 == 0) {
                String str16 = beneficiaryTed.bankName;
                obj2.hashCode();
                throw null;
            }
            str11 = beneficiaryTed.bankName;
        } else {
            str11 = str4;
        }
        String str17 = (i & 16) != 0 ? beneficiaryTed.personType : str5;
        if ((i & 32) != 0) {
            str12 = beneficiaryTed.accountType;
            int i11 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
        } else {
            str12 = str6;
        }
        long j2 = (i & 64) != 0 ? beneficiaryTed.financialInstitution : j;
        if ((i & 128) != 0) {
            int i13 = IsEnabledMessage + 65;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                str13 = beneficiaryTed.agencyCode;
                int i14 = 38 / 0;
            } else {
                str13 = beneficiaryTed.agencyCode;
            }
        } else {
            str13 = str7;
        }
        if ((i & 256) != 0) {
            int i15 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i15 % 128;
            if (i15 % 2 != 0) {
                str14 = beneficiaryTed.account;
                int i16 = 62 / 0;
            } else {
                str14 = beneficiaryTed.account;
            }
        } else {
            str14 = str8;
        }
        if ((i & 512) != 0) {
            int i17 = IsEnabledMessageCompanion + 91;
            IsEnabledMessage = i17 % 128;
            if (i17 % 2 == 0) {
                boolean z3 = beneficiaryTed.saveContact;
                obj2.hashCode();
                throw null;
            }
            z2 = beneficiaryTed.saveContact;
        } else {
            z2 = z;
        }
        return beneficiaryTed.copy(str9, str15, str10, str11, str17, str12, j2, str13, str14, z2);
    }
}
