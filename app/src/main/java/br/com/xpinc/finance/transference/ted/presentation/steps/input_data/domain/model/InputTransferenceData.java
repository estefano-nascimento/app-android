package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019Jb\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b)\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b*\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b+\u0010\u0012R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/TransferBankOption;", "transferBankOption", "", "branch", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "accountType", "account", "corporateName", "document", "", "saveContact", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/TransferBankOption;Ljava/lang/String;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/TransferBankOption;", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "component4", "component5", "component6", "component7", "()Z", "copy", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/TransferBankOption;Ljava/lang/String;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/TransferBankOption;", "getTransferBankOption", "Ljava/lang/String;", "getBranch", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "getAccountType", "getAccount", "getCorporateName", "getDocument", "Z", "getSaveContact"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InputTransferenceData {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String account;
    private final AccountType accountType;
    private final String branch;
    private final String corporateName;
    private final String document;
    private final boolean saveContact;
    private final TransferBankOption transferBankOption;

    public InputTransferenceData(TransferBankOption transferBankOption, String str, AccountType accountType, String str2, String str3, String str4, boolean z) {
        this.transferBankOption = transferBankOption;
        this.branch = str;
        this.accountType = accountType;
        this.account = str2;
        this.corporateName = str3;
        this.document = str4;
        this.saveContact = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InputTransferenceData(TransferBankOption transferBankOption, String str, AccountType accountType, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        AccountType accountType2;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 5;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            transferBankOption = null;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 115;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str5 = null;
        } else {
            str5 = str;
        }
        if ((i & 4) != 0) {
            int i8 = FlutterError + 21;
            int i9 = i8 % 128;
            ColorUtils = i9;
            int i10 = i8 % 2;
            int i11 = i9 + 27;
            FlutterError = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 2 % 2;
            }
            accountType2 = null;
        } else {
            accountType2 = accountType;
        }
        String str6 = (i & 8) != 0 ? null : str2;
        String str7 = (i & 16) != 0 ? null : str3;
        String str8 = (i & 32) == 0 ? str4 : null;
        if ((i & 64) != 0) {
            int i13 = 2 % 2;
            z = false;
        }
        this(transferBankOption, str5, accountType2, str6, str7, str8, z);
    }

    public final String toString() {
        int i = 2 % 2;
        TransferBankOption transferBankOption = this.transferBankOption;
        String str = this.branch;
        AccountType accountType = this.accountType;
        String str2 = this.account;
        String str3 = this.corporateName;
        String str4 = this.document;
        boolean z = this.saveContact;
        StringBuilder sb = new StringBuilder("InputTransferenceData(transferBankOption=");
        sb.append(transferBankOption);
        sb.append(", branch=");
        sb.append(str);
        sb.append(", accountType=");
        sb.append(accountType);
        sb.append(", account=");
        sb.append(str2);
        sb.append(", corporateName=");
        sb.append(str3);
        sb.append(", document=");
        sb.append(str4);
        sb.append(", saveContact=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        TransferBankOption transferBankOption;
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int iHashCode3 = (i2 % 2 == 0 ? (transferBankOption = this.transferBankOption) != null : (transferBankOption = this.transferBankOption) != null) ? transferBankOption.hashCode() : 0;
        String str = this.branch;
        if (str == null) {
            int i3 = ColorUtils + 99;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        AccountType accountType = this.accountType;
        if (accountType == null) {
            int i5 = FlutterError;
            int i6 = i5 + 51;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 91;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 3 % 4;
            }
            iHashCode2 = 0;
        } else {
            iHashCode2 = accountType.hashCode();
        }
        String str2 = this.account;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.corporateName;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.document;
        return (((((((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (str4 != null ? str4.hashCode() : 0)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.saveContact);
    }

    public final TransferBankOption getTransferBankOption() {
        TransferBankOption transferBankOption;
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            transferBankOption = this.transferBankOption;
            int i4 = 65 / 0;
        } else {
            transferBankOption = this.transferBankOption;
        }
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return transferBankOption;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getSaveContact() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.saveContact;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.document;
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        return str;
    }

    public final String getCorporateName() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.corporateName;
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return str;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.branch;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AccountType getAccountType() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.account;
        int i4 = i3 + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InputTransferenceData)) {
            int i4 = FlutterError + 117;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        InputTransferenceData inputTransferenceData = (InputTransferenceData) other;
        if (!Intrinsics.areEqual(this.transferBankOption, inputTransferenceData.transferBankOption) || !Intrinsics.areEqual(this.branch, inputTransferenceData.branch) || this.accountType != inputTransferenceData.accountType) {
            return false;
        }
        if (!Intrinsics.areEqual(this.account, inputTransferenceData.account)) {
            int i6 = FlutterError + 13;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.corporateName, inputTransferenceData.corporateName)) {
            return Intrinsics.areEqual(this.document, inputTransferenceData.document) && this.saveContact == inputTransferenceData.saveContact;
        }
        int i8 = ColorUtils + 21;
        FlutterError = i8 % 128;
        return i8 % 2 == 0;
    }

    public final InputTransferenceData copy(TransferBankOption transferBankOption, String branch, AccountType accountType, String account, String corporateName, String document, boolean saveContact) {
        int i = 2 % 2;
        InputTransferenceData inputTransferenceData = new InputTransferenceData(transferBankOption, branch, accountType, account, corporateName, document, saveContact);
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return inputTransferenceData;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.saveContact;
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.document;
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.corporateName;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AccountType component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AccountType accountType = this.accountType;
        int i4 = i3 + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return accountType;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.branch;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final TransferBankOption component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 61;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        TransferBankOption transferBankOption = this.transferBankOption;
        int i4 = i2 + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return transferBankOption;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InputTransferenceData copy$default(InputTransferenceData inputTransferenceData, TransferBankOption transferBankOption, String str, AccountType accountType, String str2, String str3, String str4, boolean z, int i, Object obj) {
        String str5;
        AccountType accountType2;
        String str6;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 123;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        TransferBankOption transferBankOption2 = (i & 1) != 0 ? inputTransferenceData.transferBankOption : transferBankOption;
        if ((i & 2) != 0) {
            int i6 = i4 + 87;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str5 = inputTransferenceData.branch;
        } else {
            str5 = str;
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtils + 117;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            accountType2 = inputTransferenceData.accountType;
        } else {
            accountType2 = accountType;
        }
        String str7 = (i & 8) != 0 ? inputTransferenceData.account : str2;
        String str8 = (i & 16) != 0 ? inputTransferenceData.corporateName : str3;
        if ((i & 32) != 0) {
            int i10 = FlutterError + 55;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            str6 = inputTransferenceData.document;
            if (i11 != 0) {
                int i12 = 49 / 0;
            }
        } else {
            str6 = str4;
        }
        return inputTransferenceData.copy(transferBankOption2, str5, accountType2, str7, str8, str6, (i & 64) != 0 ? inputTransferenceData.saveContact : z);
    }

    public InputTransferenceData() {
        this(null, null, null, null, null, null, false, 127, null);
    }
}
