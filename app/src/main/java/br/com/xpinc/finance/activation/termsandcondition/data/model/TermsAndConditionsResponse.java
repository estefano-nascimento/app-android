package br.com.xpinc.finance.activation.termsandcondition.data.model;

import com.google.firebase.firestore.PropertyName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermsAndConditionsResponse;", "", "", "Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermAndConditionResponse;", "terms", "", "accountTermId", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermsAndConditionsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermsAndConditionsResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    @PropertyName("accountTermId")
    public final String accountTermId;

    @PropertyName("terms")
    public final List<TermAndConditionResponse> terms;

    public TermsAndConditionsResponse(List<TermAndConditionResponse> list, String str) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.terms = list;
        this.accountTermId = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TermsAndConditionsResponse(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 113;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            list = CollectionsKt.emptyList();
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
        }
        if ((i & 2) != 0) {
            int i6 = ColorUtils + 33;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            int i7 = 2 % 2;
            str = "";
        }
        this(list, str);
    }

    public final String toString() {
        int i = 2 % 2;
        List<TermAndConditionResponse> list = this.terms;
        String str = this.accountTermId;
        StringBuilder sb = new StringBuilder("TermsAndConditionsResponse(terms=");
        sb.append(list);
        sb.append(", accountTermId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.terms.hashCode() * 31) + this.accountTermId.hashCode();
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return iHashCode;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 55;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 3 / 0;
            }
            return true;
        }
        if (!(other instanceof TermsAndConditionsResponse)) {
            return false;
        }
        TermsAndConditionsResponse termsAndConditionsResponse = (TermsAndConditionsResponse) other;
        if (!Intrinsics.areEqual(this.terms, termsAndConditionsResponse.terms)) {
            return false;
        }
        if (Intrinsics.areEqual(this.accountTermId, termsAndConditionsResponse.accountTermId)) {
            int i7 = ColorUtils + 109;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }
        int i9 = ColorUtils + 117;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final TermsAndConditionsResponse copy(List<TermAndConditionResponse> terms, String accountTermId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(terms, "");
        Intrinsics.checkNotNullParameter(accountTermId, "");
        TermsAndConditionsResponse termsAndConditionsResponse = new TermsAndConditionsResponse(terms, accountTermId);
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return termsAndConditionsResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountTermId;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<TermAndConditionResponse> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<TermAndConditionResponse> list = this.terms;
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TermsAndConditionsResponse copy$default(TermsAndConditionsResponse termsAndConditionsResponse, List list, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = termsAndConditionsResponse.terms;
        }
        if ((i & 2) != 0) {
            str = termsAndConditionsResponse.accountTermId;
            int i3 = ColorUtils + 25;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        TermsAndConditionsResponse termsAndConditionsResponseCopy = termsAndConditionsResponse.copy(list, str);
        int i5 = ColorUtils + 81;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return termsAndConditionsResponseCopy;
    }

    public TermsAndConditionsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
