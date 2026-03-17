package br.com.xpinc.financeui.bankcontacts.service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016JX\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b\u0006\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b%\u0010\u0010R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010\u0016R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b(\u0010\u0016"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactResponse;", "", "", "contactId", "name", "", "isFavorite", "document", "", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankAccountResponse;", "accounts", "Lbr/com/xpinc/financeui/bankcontacts/service/model/PixKeyContactResponse;", "pixKeys", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "()Ljava/util/List;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getContactId", "getName", "Z", "getDocument", "Ljava/util/List;", "getAccounts", "getPixKeys"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankContactResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final List<BankAccountResponse> accounts;
    private final String contactId;
    private final String document;
    private final boolean isFavorite;
    private final String name;
    private final List<PixKeyContactResponse> pixKeys;

    public BankContactResponse(String str, String str2, boolean z, String str3, List<BankAccountResponse> list, List<PixKeyContactResponse> list2) {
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
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.contactId;
        String str2 = this.name;
        boolean z = this.isFavorite;
        String str3 = this.document;
        List<BankAccountResponse> list = this.accounts;
        List<PixKeyContactResponse> list2 = this.pixKeys;
        StringBuilder sb = new StringBuilder("BankContactResponse(contactId=");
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
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isFavorite() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.isFavorite;
        int i4 = i3 + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.contactId.hashCode() * 31) + this.name.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isFavorite)) * 31) + this.document.hashCode()) * 31) + this.accounts.hashCode()) * 31) + this.pixKeys.hashCode();
        int i4 = IsEnabledMessage + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<PixKeyContactResponse> getPixKeys() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<PixKeyContactResponse> list = this.pixKeys;
        int i4 = i3 + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDocument() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.document;
            int i4 = 54 / 0;
        } else {
            str = this.document;
        }
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getContactId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.contactId;
        int i4 = i2 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final List<BankAccountResponse> getAccounts() {
        List<BankAccountResponse> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            list = this.accounts;
            int i4 = 19 / 0;
        } else {
            list = this.accounts;
        }
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankContactResponse)) {
            int i4 = i2 + 99;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        BankContactResponse bankContactResponse = (BankContactResponse) other;
        if (!Intrinsics.areEqual(this.contactId, bankContactResponse.contactId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.name, bankContactResponse.name)) {
            int i6 = ColorUtils + 71;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.isFavorite != bankContactResponse.isFavorite) {
            int i8 = IsEnabledMessage + 1;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.document, bankContactResponse.document)) {
            return Intrinsics.areEqual(this.accounts, bankContactResponse.accounts) && Intrinsics.areEqual(this.pixKeys, bankContactResponse.pixKeys);
        }
        int i10 = ColorUtils + 83;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final BankContactResponse copy(String contactId, String name, boolean isFavorite, String document, List<BankAccountResponse> accounts, List<PixKeyContactResponse> pixKeys) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contactId, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(document, "");
        Intrinsics.checkNotNullParameter(accounts, "");
        Intrinsics.checkNotNullParameter(pixKeys, "");
        BankContactResponse bankContactResponse = new BankContactResponse(contactId, name, isFavorite, document, accounts, pixKeys);
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 93 / 0;
        }
        return bankContactResponse;
    }

    public final List<PixKeyContactResponse> component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<PixKeyContactResponse> list = this.pixKeys;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<BankAccountResponse> component5() {
        List<BankAccountResponse> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            list = this.accounts;
            int i4 = 63 / 0;
        } else {
            list = this.accounts;
        }
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.document;
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isFavorite;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.contactId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankContactResponse copy$default(BankContactResponse bankContactResponse, String str, String str2, boolean z, String str3, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = bankContactResponse.contactId;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 61;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str2 = bankContactResponse.name;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 115;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            z = bankContactResponse.isFavorite;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessage + 43;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str3 = bankContactResponse.document;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            list = bankContactResponse.accounts;
        }
        List list3 = list;
        if ((i & 32) != 0) {
            int i9 = ColorUtils + 103;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            list2 = bankContactResponse.pixKeys;
        }
        return bankContactResponse.copy(str4, str5, z2, str6, list3, list2);
    }
}
