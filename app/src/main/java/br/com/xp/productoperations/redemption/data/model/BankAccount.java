package br.com.xp.productoperations.redemption.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.productoperations.acquisition.domain.model.RedemptionAccount;
import br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0013J\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0013J\u0010\u0010 \u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u0013J\u0012\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b#\u0010$Jx\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0002¢\u0006\u0004\b'\u0010\u0018J\u001a\u0010*\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u0018J\u0010\u0010-\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b-\u0010\u0013J\u001d\u00102\u001a\u0002012\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u0002¢\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b8\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b;\u0010\u0013R\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b<\u0010\u0013R\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b=\u0010\u0013R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010>\u001a\u0004\b\f\u0010!R\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b?\u0010\u0013R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bA\u0010$"}, d2 = {"Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "Landroid/os/Parcelable;", "", "bankCode", "", "bankName", "agency", "agencyDigit", "account", "accountDigit", "bankAccountType", "", "isSelected", "accountFullName", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "bankAccountInformation", "<init>", "(ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;)V", "getAccountTypeString", "()Ljava/lang/String;", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionAccount;", "toRedemptionAccount", "()Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionAccount;", "component1", "()I", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component5", "component6", "component7", "component8", "()Z", "component9", "component10", "()Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "copy", "(ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;)Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getBankCode", "Ljava/lang/String;", "getBankName", "getAgency", "Ljava/lang/Integer;", "getAgencyDigit", "getAccount", "getAccountDigit", "getBankAccountType", "Z", "getAccountFullName", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "getBankAccountInformation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankAccount implements Parcelable {
    public static final Parcelable.Creator<BankAccount> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String account;
    private final String accountDigit;
    private final String accountFullName;
    private final int agency;
    private final Integer agencyDigit;
    private final RedemptionInformative bankAccountInformation;
    private final String bankAccountType;
    private final int bankCode;
    private final String bankName;
    private final boolean isSelected;

    public BankAccount(int i, String str, int i2, Integer num, String str2, String str3, String str4, boolean z, String str5, RedemptionInformative redemptionInformative) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.bankCode = i;
        this.bankName = str;
        this.agency = i2;
        this.agencyDigit = num;
        this.account = str2;
        this.accountDigit = str3;
        this.bankAccountType = str4;
        this.isSelected = z;
        this.accountFullName = str5;
        this.bankAccountInformation = redemptionInformative;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BankAccount(int i, String str, int i2, Integer num, String str2, String str3, String str4, boolean z, String str5, RedemptionInformative redemptionInformative, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        RedemptionInformative redemptionInformative2;
        if ((i3 & 512) != 0) {
            int i4 = IsEnabledMessage;
            int i5 = i4 + 35;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 33;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            redemptionInformative2 = null;
        } else {
            redemptionInformative2 = redemptionInformative;
        }
        this(i, str, i2, num, str2, str3, str4, z, str5, redemptionInformative2);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0091 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getAccountTypeString() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = r6.bankAccountType
            int r2 = r1.hashCode()
            r3 = 67
            if (r2 == r3) goto L94
            int r3 = br.com.xp.productoperations.redemption.data.model.BankAccount.FlutterError
            int r4 = r3 + 1
            int r5 = r4 % 128
            br.com.xp.productoperations.redemption.data.model.BankAccount.IsEnabledMessage = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L1d
            r4 = 21
            if (r2 == r4) goto L89
            goto L21
        L1d:
            r4 = 73
            if (r2 == r4) goto L89
        L21:
            r4 = 78
            if (r2 == r4) goto L80
            r4 = 80
            if (r2 == r4) goto L75
            int r4 = r3 + 69
            int r5 = r4 % 128
            br.com.xp.productoperations.redemption.data.model.BankAccount.IsEnabledMessage = r5
            int r4 = r4 % r0
            r4 = 2144(0x860, float:3.004E-42)
            if (r2 == r4) goto L5e
            r4 = 2150(0x866, float:3.013E-42)
            if (r2 == r4) goto L55
            int r3 = r3 + 87
            int r4 = r3 % 128
            br.com.xp.productoperations.redemption.data.model.BankAccount.IsEnabledMessage = r4
            int r3 = r3 % r0
            r3 = 2498(0x9c2, float:3.5E-42)
            if (r2 != r3) goto L9e
            java.lang.String r2 = "NP"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7d
            int r1 = br.com.xp.productoperations.redemption.data.model.BankAccount.IsEnabledMessage
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xp.productoperations.redemption.data.model.BankAccount.FlutterError = r2
            int r1 = r1 % r0
            goto L9e
        L55:
            java.lang.String r0 = "CI"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L91
            goto L9e
        L5e:
            java.lang.String r2 = "CC"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto La1
            int r1 = br.com.xp.productoperations.redemption.data.model.BankAccount.IsEnabledMessage
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xp.productoperations.redemption.data.model.BankAccount.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L9e
            r0 = 3
            int r0 = r0 % 4
            goto L9e
        L75:
            java.lang.String r0 = "P"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L9e
        L7d:
            java.lang.String r0 = "Conta Poupança"
            goto La3
        L80:
            java.lang.String r0 = "N"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L9e
            goto La1
        L89:
            java.lang.String r0 = "I"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L9e
        L91:
            java.lang.String r0 = "Conta Investimento"
            goto La3
        L94:
            java.lang.String r0 = "C"
            boolean r0 = r1.equals(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto La1
        L9e:
            java.lang.String r0 = "Outro"
            goto La3
        La1:
            java.lang.String r0 = "Conta Corrente"
        La3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.data.model.BankAccount.getAccountTypeString():java.lang.String");
    }

    public final RedemptionAccount toRedemptionAccount() {
        int i = 2 % 2;
        RedemptionAccount redemptionAccount = new RedemptionAccount(this.bankCode, this.bankName, this.agency, this.account, this.accountDigit, this.bankAccountType);
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return redemptionAccount;
        }
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeInt(this.bankCode);
            dest.writeString(this.bankName);
            dest.writeInt(this.agency);
            obj.hashCode();
            throw null;
        }
        dest.writeInt(this.bankCode);
        dest.writeString(this.bankName);
        dest.writeInt(this.agency);
        Integer num = this.agencyDigit;
        if (num == null) {
            dest.writeInt(0);
            int i4 = IsEnabledMessage + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.account);
        dest.writeString(this.accountDigit);
        dest.writeString(this.bankAccountType);
        dest.writeInt(this.isSelected ? 1 : 0);
        dest.writeString(this.accountFullName);
        RedemptionInformative redemptionInformative = this.bankAccountInformation;
        if (redemptionInformative == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        redemptionInformative.writeToParcel(dest, flags);
        int i6 = FlutterError + 29;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.bankCode;
        String str = this.bankName;
        int i3 = this.agency;
        Integer num = this.agencyDigit;
        String str2 = this.account;
        String str3 = this.accountDigit;
        String str4 = this.bankAccountType;
        boolean z = this.isSelected;
        String str5 = this.accountFullName;
        RedemptionInformative redemptionInformative = this.bankAccountInformation;
        StringBuilder sb = new StringBuilder("BankAccount(bankCode=");
        sb.append(i2);
        sb.append(", bankName=");
        sb.append(str);
        sb.append(", agency=");
        sb.append(i3);
        sb.append(", agencyDigit=");
        sb.append(num);
        sb.append(", account=");
        sb.append(str2);
        sb.append(", accountDigit=");
        sb.append(str3);
        sb.append(", bankAccountType=");
        sb.append(str4);
        sb.append(", isSelected=");
        sb.append(z);
        sb.append(", accountFullName=");
        sb.append(str5);
        sb.append(", bankAccountInformation=");
        sb.append(redemptionInformative);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final boolean isSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isSelected;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b A[PHI: r1 r3 r4 r5 r6
      0x003b: PHI (r1v25 int) = (r1v5 int), (r1v26 int) binds: [B:15:0x003e, B:11:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r3v4 int) = (r3v1 int), (r3v0 int) binds: [B:15:0x003e, B:11:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r4v4 int) = (r4v2 int), (r4v5 int) binds: [B:15:0x003e, B:11:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r5v3 int) = (r5v1 int), (r5v4 int) binds: [B:15:0x003e, B:11:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r6v10 int) = (r6v6 int), (r6v11 int) binds: [B:15:0x003e, B:11:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.redemption.data.model.BankAccount.IsEnabledMessage
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xp.productoperations.redemption.data.model.BankAccount.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L20
            int r1 = r11.bankCode
            java.lang.String r4 = r11.bankName
            int r4 = r4.hashCode()
            int r5 = r11.agency
            java.lang.Integer r6 = r11.agencyDigit
            if (r6 != 0) goto L3e
            r6 = r2
            goto L2f
        L20:
            int r1 = r11.bankCode
            java.lang.String r4 = r11.bankName
            int r4 = r4.hashCode()
            int r5 = r11.agency
            java.lang.Integer r6 = r11.agencyDigit
            if (r6 != 0) goto L3d
            r6 = r3
        L2f:
            int r7 = br.com.xp.productoperations.redemption.data.model.BankAccount.FlutterError
            int r7 = r7 + 9
            int r8 = r7 % 128
            br.com.xp.productoperations.redemption.data.model.BankAccount.IsEnabledMessage = r8
            int r7 = r7 % r0
            if (r7 == 0) goto L3b
            goto L4d
        L3b:
            r2 = r3
            goto L4d
        L3d:
            r2 = r3
        L3e:
            int r3 = r6.hashCode()
            int r6 = br.com.xp.productoperations.redemption.data.model.BankAccount.FlutterError
            int r6 = r6 + 23
            int r7 = r6 % 128
            br.com.xp.productoperations.redemption.data.model.BankAccount.IsEnabledMessage = r7
            int r6 = r6 % r0
            r6 = r2
            goto L3b
        L4d:
            java.lang.String r0 = r11.account
            int r0 = r0.hashCode()
            java.lang.String r3 = r11.accountDigit
            int r3 = r3.hashCode()
            java.lang.String r7 = r11.bankAccountType
            int r7 = r7.hashCode()
            boolean r8 = r11.isSelected
            int r8 = br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0.m(r8)
            java.lang.String r9 = r11.accountFullName
            int r9 = r9.hashCode()
            br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative r10 = r11.bankAccountInformation
            if (r10 == 0) goto L73
            int r6 = r10.hashCode()
        L73:
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r7
            int r1 = r1 * 31
            int r1 = r1 + r8
            int r1 = r1 * 31
            int r1 = r1 + r9
            int r1 = r1 * 31
            int r1 = r1 + r6
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.data.model.BankAccount.hashCode():int");
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.bankName;
        int i4 = i2 + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int getBankCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.bankCode;
        int i6 = i2 + 15;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String getBankAccountType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankAccountType;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final RedemptionInformative getBankAccountInformation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RedemptionInformative redemptionInformative = this.bankAccountInformation;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        return redemptionInformative;
    }

    public final Integer getAgencyDigit() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.agencyDigit;
        int i4 = i3 + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return num;
    }

    public final int getAgency() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.agency;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccountFullName() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountFullName;
        int i5 = i2 + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    public final String getAccountDigit() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.accountDigit;
        int i4 = i2 + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.account;
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankAccount)) {
            return false;
        }
        BankAccount bankAccount = (BankAccount) other;
        if (this.bankCode != bankAccount.bankCode || (!Intrinsics.areEqual(this.bankName, bankAccount.bankName)) || this.agency != bankAccount.agency) {
            return false;
        }
        if (!Intrinsics.areEqual(this.agencyDigit, bankAccount.agencyDigit)) {
            int i4 = FlutterError + 25;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.account, bankAccount.account) || !Intrinsics.areEqual(this.accountDigit, bankAccount.accountDigit)) {
            return false;
        }
        if (Intrinsics.areEqual(this.bankAccountType, bankAccount.bankAccountType)) {
            return this.isSelected == bankAccount.isSelected && Intrinsics.areEqual(this.accountFullName, bankAccount.accountFullName) && Intrinsics.areEqual(this.bankAccountInformation, bankAccount.bankAccountInformation);
        }
        int i5 = IsEnabledMessage + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return 0;
    }

    public final BankAccount copy(int bankCode, String bankName, int agency, Integer agencyDigit, String account, String accountDigit, String bankAccountType, boolean isSelected, String accountFullName, RedemptionInformative bankAccountInformation) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(accountDigit, "");
        Intrinsics.checkNotNullParameter(bankAccountType, "");
        Intrinsics.checkNotNullParameter(accountFullName, "");
        BankAccount bankAccount = new BankAccount(bankCode, bankName, agency, agencyDigit, account, accountDigit, bankAccountType, isSelected, accountFullName, bankAccountInformation);
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 63 / 0;
        }
        return bankAccount;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountFullName;
        int i5 = i2 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component8() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.isSelected;
            int i4 = 24 / 0;
        } else {
            z = this.isSelected;
        }
        int i5 = i2 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.bankAccountType;
        int i5 = i3 + 9;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.accountDigit;
        int i4 = i2 + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Integer num = this.agencyDigit;
        int i4 = i2 + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BankAccount> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BankAccount[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 101;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            BankAccount[] bankAccountArrIsEnabledMessage = IsEnabledMessage(i);
            if (i4 != 0) {
                int i5 = 17 / 0;
            }
            return bankAccountArrIsEnabledMessage;
        }

        private static BankAccount[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 15;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            BankAccount[] bankAccountArr = new BankAccount[i];
            int i6 = i3 + 3;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return bankAccountArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BankAccount createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            BankAccount bankAccountColorUtils = ColorUtils(parcel);
            int i4 = ColorUtils + 63;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return bankAccountColorUtils;
        }

        private static BankAccount ColorUtils(Parcel parcel) {
            Integer numValueOf;
            int i;
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i3 = parcel.readInt();
            String string = parcel.readString();
            int i4 = parcel.readInt();
            RedemptionInformative redemptionInformativeCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                int i5 = FlutterError + 87;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i7 = FlutterError + 61;
                int i8 = i7 % 128;
                ColorUtils = i8;
                z = i7 % 2 != 0;
                int i9 = i8 + 19;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
            }
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                i = FlutterError + 29;
                ColorUtils = i % 128;
            } else {
                redemptionInformativeCreateFromParcel = RedemptionInformative.CREATOR.createFromParcel(parcel);
                i = ColorUtils + 61;
                FlutterError = i % 128;
            }
            int i11 = i % 2;
            return new BankAccount(i3, string, i4, numValueOf, string2, string3, string4, z, string5, redemptionInformativeCreateFromParcel);
        }
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.agency;
        int i6 = i3 + 41;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 15 / 0;
        }
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.bankName;
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 78 / 0;
        }
        return str;
    }

    public final RedemptionInformative component10() {
        RedemptionInformative redemptionInformative;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            redemptionInformative = this.bankAccountInformation;
            int i4 = 81 / 0;
        } else {
            redemptionInformative = this.bankAccountInformation;
        }
        int i5 = i3 + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return redemptionInformative;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.bankCode;
        if (i3 != 0) {
            int i5 = 65 / 0;
        }
        return i4;
    }

    public static /* synthetic */ BankAccount copy$default(BankAccount bankAccount, int i, String str, int i2, Integer num, String str2, String str3, String str4, boolean z, String str5, RedemptionInformative redemptionInformative, int i3, Object obj) {
        String str6;
        boolean z2;
        String str7;
        RedemptionInformative redemptionInformative2;
        int i4 = 2 % 2;
        int i5 = IsEnabledMessage + 73;
        int i6 = i5 % 128;
        FlutterError = i6;
        int i7 = i5 % 2;
        int i8 = (i3 & 1) != 0 ? bankAccount.bankCode : i;
        String str8 = (i3 & 2) != 0 ? bankAccount.bankName : str;
        int i9 = (i3 & 4) != 0 ? bankAccount.agency : i2;
        Integer num2 = (i3 & 8) != 0 ? bankAccount.agencyDigit : num;
        if ((i3 & 16) != 0) {
            str6 = bankAccount.account;
            int i10 = i6 + 99;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
        } else {
            str6 = str2;
        }
        String str9 = (i3 & 32) != 0 ? bankAccount.accountDigit : str3;
        String str10 = (i3 & 64) != 0 ? bankAccount.bankAccountType : str4;
        Object obj2 = null;
        if ((i3 & 128) != 0) {
            int i12 = i6 + 37;
            IsEnabledMessage = i12 % 128;
            if (i12 % 2 != 0) {
                boolean z3 = bankAccount.isSelected;
                throw null;
            }
            z2 = bankAccount.isSelected;
        } else {
            z2 = z;
        }
        if ((i3 & 256) != 0) {
            int i13 = IsEnabledMessage + 85;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            str7 = bankAccount.accountFullName;
        } else {
            str7 = str5;
        }
        if ((i3 & 512) != 0) {
            int i15 = FlutterError + 13;
            IsEnabledMessage = i15 % 128;
            if (i15 % 2 != 0) {
                RedemptionInformative redemptionInformative3 = bankAccount.bankAccountInformation;
                obj2.hashCode();
                throw null;
            }
            redemptionInformative2 = bankAccount.bankAccountInformation;
        } else {
            redemptionInformative2 = redemptionInformative;
        }
        return bankAccount.copy(i8, str8, i9, num2, str6, str9, str10, z2, str7, redemptionInformative2);
    }

    static {
        int i = ColorUtils + 119;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
