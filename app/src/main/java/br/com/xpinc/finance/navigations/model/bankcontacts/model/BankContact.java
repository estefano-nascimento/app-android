package br.com.xpinc.finance.navigations.model.bankcontacts.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014Jb\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b\u0006\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b'\u0010\u0011R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010\u0017R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b*\u0010\u0017R\u001a\u0010\r\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b+\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "", "", "contactId", "name", "", "isFavorite", "document", "", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/ContactBankAccount;", "accounts", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/PixKeyContact;", "pixKeys", "hasTypeError", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "()Ljava/util/List;", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Z)Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getContactId", "getName", "Z", "getDocument", "Ljava/util/List;", "getAccounts", "getPixKeys", "getHasTypeError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankContact {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final List<ContactBankAccount> accounts;
    private final String contactId;
    private final String document;
    private final boolean hasTypeError;
    private final boolean isFavorite;
    private final String name;
    private final List<PixKeyContact> pixKeys;

    public BankContact(String str, String str2, boolean z, String str3, List<ContactBankAccount> list, List<PixKeyContact> list2, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.contactId = str;
        this.name = str2;
        this.isFavorite = z;
        this.document = str3;
        this.accounts = list;
        this.pixKeys = list2;
        this.hasTypeError = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.contactId;
        String str2 = this.name;
        boolean z = this.isFavorite;
        String str3 = this.document;
        List<ContactBankAccount> list = this.accounts;
        List<PixKeyContact> list2 = this.pixKeys;
        boolean z2 = this.hasTypeError;
        StringBuilder sb = new StringBuilder("BankContact(contactId=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", isFavorite=");
        sb.append(z);
        sb.append(", document=");
        sb.append(str3);
        sb.append(", accounts=");
        sb.append(list);
        sb.append(", pixKeys=");
        sb.append(list2);
        sb.append(", hasTypeError=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isFavorite() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.isFavorite;
        int i4 = i2 + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.contactId.hashCode() * 31) + this.name.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isFavorite)) * 31) + this.document.hashCode()) * 31) + this.accounts.hashCode()) * 31) + this.pixKeys.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasTypeError);
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<PixKeyContact> getPixKeys() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<PixKeyContact> list = this.pixKeys;
        int i4 = i2 + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
        return list;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 59;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getHasTypeError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.hasTypeError;
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.document;
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        return str;
    }

    public final String getContactId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.contactId;
        int i5 = i2 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
        return str;
    }

    public final List<ContactBankAccount> getAccounts() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<ContactBankAccount> list = this.accounts;
        int i4 = i3 + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankContact)) {
            int i2 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        BankContact bankContact = (BankContact) other;
        if (!Intrinsics.areEqual(this.contactId, bankContact.contactId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.name, bankContact.name)) {
            int i4 = IsEnabledMessage + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.isFavorite != bankContact.isFavorite) {
            int i6 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.document, bankContact.document)) {
            return false;
        }
        if (Intrinsics.areEqual(this.accounts, bankContact.accounts)) {
            return Intrinsics.areEqual(this.pixKeys, bankContact.pixKeys) && this.hasTypeError == bankContact.hasTypeError;
        }
        int i7 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final BankContact copy(String contactId, String name, boolean isFavorite, String document, List<ContactBankAccount> accounts, List<PixKeyContact> pixKeys, boolean hasTypeError) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contactId, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(document, "");
        Intrinsics.checkNotNullParameter(accounts, "");
        Intrinsics.checkNotNullParameter(pixKeys, "");
        BankContact bankContact = new BankContact(contactId, name, isFavorite, document, accounts, pixKeys, hasTypeError);
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return bankContact;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component7() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.hasTypeError;
            int i4 = 11 / 0;
        } else {
            z = this.hasTypeError;
        }
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 23 / 0;
        }
        return z;
    }

    public final List<PixKeyContact> component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<PixKeyContact> list = this.pixKeys;
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<ContactBankAccount> component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accounts;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.document;
        int i4 = i2 + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isFavorite;
        int i5 = i2 + 35;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.contactId;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankContact copy$default(BankContact bankContact, String str, String str2, boolean z, String str3, List list, List list2, boolean z2, int i, Object obj) {
        List list3;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 65;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        String str4 = (i & 1) != 0 ? bankContact.contactId : str;
        String str5 = (i & 2) != 0 ? bankContact.name : str2;
        boolean z3 = (i & 4) != 0 ? bankContact.isFavorite : z;
        String str6 = (i & 8) != 0 ? bankContact.document : str3;
        if ((i & 16) != 0) {
            int i6 = i4 + 9;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            list3 = bankContact.accounts;
        } else {
            list3 = list;
        }
        return bankContact.copy(str4, str5, z3, str6, list3, (i & 32) != 0 ? bankContact.pixKeys : list2, (i & 64) != 0 ? bankContact.hasTypeError : z2);
    }
}
