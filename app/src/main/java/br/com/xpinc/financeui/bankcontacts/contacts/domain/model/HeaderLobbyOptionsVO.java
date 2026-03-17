package br.com.xpinc.financeui.bankcontacts.contacts.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/HeaderLobbyOptionsVO;", "", "", "title", "", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/TransferOptionsVO;", "options", "", "hasMyAccounts", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/util/List;Z)Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/HeaderLobbyOptionsVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getOptions", "Z", "getHasMyAccounts"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HeaderLobbyOptionsVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean hasMyAccounts;
    private final List<TransferOptionsVO> options;
    private final String title;

    public HeaderLobbyOptionsVO(String str, List<TransferOptionsVO> list, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.options = list;
        this.hasMyAccounts = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HeaderLobbyOptionsVO(String str, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ColorUtilsCompanion + 77;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 1;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            z = false;
        }
        this(str, list, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        List<TransferOptionsVO> list = this.options;
        boolean z = this.hasMyAccounts;
        StringBuilder sb = new StringBuilder("HeaderLobbyOptionsVO(title=");
        sb.append(str);
        sb.append(", options=");
        sb.append(list);
        sb.append(", hasMyAccounts=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.title.hashCode() << 56) << this.options.hashCode()) % 18) * UByte$$ExternalSyntheticBackport0.m(this.hasMyAccounts) : (((this.title.hashCode() * 31) + this.options.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasMyAccounts);
        int i3 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
        return str;
    }

    public final List<TransferOptionsVO> getOptions() {
        List<TransferOptionsVO> list;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.options;
            int i4 = 86 / 0;
        } else {
            list = this.options;
        }
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean getHasMyAccounts() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.hasMyAccounts;
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderLobbyOptionsVO)) {
            int i5 = i3 + 105;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        HeaderLobbyOptionsVO headerLobbyOptionsVO = (HeaderLobbyOptionsVO) other;
        if (!Intrinsics.areEqual(this.title, headerLobbyOptionsVO.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.options, headerLobbyOptionsVO.options)) {
            return this.hasMyAccounts == headerLobbyOptionsVO.hasMyAccounts;
        }
        int i7 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i7 % 128;
        return i7 % 2 != 0;
    }

    public final HeaderLobbyOptionsVO copy(String title, List<TransferOptionsVO> options, boolean hasMyAccounts) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(options, "");
        HeaderLobbyOptionsVO headerLobbyOptionsVO = new HeaderLobbyOptionsVO(title, options, hasMyAccounts);
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 72 / 0;
        }
        return headerLobbyOptionsVO;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.hasMyAccounts;
        int i4 = i2 + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return z;
    }

    public final List<TransferOptionsVO> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<TransferOptionsVO> list = this.options;
        int i5 = i2 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 12 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HeaderLobbyOptionsVO copy$default(HeaderLobbyOptionsVO headerLobbyOptionsVO, String str, List list, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = headerLobbyOptionsVO.title;
        }
        if ((i & 2) != 0) {
            list = headerLobbyOptionsVO.options;
            int i3 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 61;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                boolean z2 = headerLobbyOptionsVO.hasMyAccounts;
                throw null;
            }
            z = headerLobbyOptionsVO.hasMyAccounts;
        }
        return headerLobbyOptionsVO.copy(str, list, z);
    }
}
