package br.com.xpinc.finance.activation.service.model.cards;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/cards/CardsTermsResponse;", "", "", "id", "forwardUri", "documentName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/activation/service/model/cards/CardsTermsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getForwardUri", "getDocumentName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardsTermsResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String documentName;
    private final String forwardUri;
    private final String id;

    public CardsTermsResponse(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = str;
        this.forwardUri = str2;
        this.documentName = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CardsTermsResponse(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessage + 75;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i4 = i3 + 71;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str3 = null;
        }
        this(str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.forwardUri;
        String str3 = this.documentName;
        StringBuilder sb = new StringBuilder("CardsTermsResponse(id=");
        sb.append(str);
        sb.append(", forwardUri=");
        sb.append(str2);
        sb.append(", documentName=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.id.hashCode();
            this.forwardUri.hashCode();
            throw null;
        }
        int iHashCode = this.id.hashCode();
        int iHashCode2 = this.forwardUri.hashCode();
        String str = this.documentName;
        if (str == null) {
            i = 0;
        } else {
            int iHashCode3 = str.hashCode();
            int i4 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = iHashCode3;
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + i;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getForwardUri() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.forwardUri;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDocumentName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.documentName;
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardsTermsResponse)) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 27;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 85;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 71 / 0;
            }
            return false;
        }
        CardsTermsResponse cardsTermsResponse = (CardsTermsResponse) other;
        if (!Intrinsics.areEqual(this.id, cardsTermsResponse.id)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.forwardUri, cardsTermsResponse.forwardUri)) {
            int i7 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.documentName, cardsTermsResponse.documentName))) {
            return true;
        }
        int i9 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final CardsTermsResponse copy(String id, String forwardUri, String documentName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(forwardUri, "");
        CardsTermsResponse cardsTermsResponse = new CardsTermsResponse(id, forwardUri, documentName);
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return cardsTermsResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.documentName;
        int i4 = i2 + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.forwardUri;
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.id;
        int i4 = i2 + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ CardsTermsResponse copy$default(CardsTermsResponse cardsTermsResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = cardsTermsResponse.id;
        }
        if ((i & 2) != 0) {
            str2 = cardsTermsResponse.forwardUri;
            int i5 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str3 = cardsTermsResponse.documentName;
        }
        return cardsTermsResponse.copy(str, str2, str3);
    }
}
