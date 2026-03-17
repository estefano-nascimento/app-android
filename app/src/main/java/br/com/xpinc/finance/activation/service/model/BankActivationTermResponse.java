package br.com.xpinc.finance.activation.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;", "", "", "termId", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTermId", "getContent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankActivationTermResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String content;
    private final String termId;

    public BankActivationTermResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.termId = str;
        this.content = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.termId;
        String str2 = this.content;
        StringBuilder sb = new StringBuilder("BankActivationTermResponse(termId=");
        sb.append(str);
        sb.append(", content=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.termId.hashCode() * 31) + this.content.hashCode();
        int i4 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTermId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.termId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getContent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.content;
        int i4 = i3 + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof BankActivationTermResponse)) {
            int i4 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.termId, ((BankActivationTermResponse) other).termId)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.content, r6.content))) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i6 % 128;
        return i6 % 2 == 0;
    }

    public final BankActivationTermResponse copy(String termId, String content) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termId, "");
        Intrinsics.checkNotNullParameter(content, "");
        BankActivationTermResponse bankActivationTermResponse = new BankActivationTermResponse(termId, content);
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bankActivationTermResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.content;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.termId;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ BankActivationTermResponse copy$default(BankActivationTermResponse bankActivationTermResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = bankActivationTermResponse.termId;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 29;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str3 = bankActivationTermResponse.content;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = bankActivationTermResponse.content;
        }
        BankActivationTermResponse bankActivationTermResponseCopy = bankActivationTermResponse.copy(str, str2);
        int i6 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return bankActivationTermResponseCopy;
    }
}
