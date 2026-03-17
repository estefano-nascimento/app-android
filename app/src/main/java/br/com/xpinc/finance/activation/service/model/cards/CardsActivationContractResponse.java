package br.com.xpinc.finance.activation.service.model.cards;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/cards/CardsActivationContractResponse;", "", "", "Lbr/com/xpinc/finance/activation/service/model/cards/CardsTermsResponse;", "terms", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/finance/activation/service/model/cards/CardsActivationContractResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getTerms"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardsActivationContractResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final List<CardsTermsResponse> terms;

    public CardsActivationContractResponse(List<CardsTermsResponse> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.terms = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<CardsTermsResponse> list = this.terms;
        StringBuilder sb = new StringBuilder("CardsActivationContractResponse(terms=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = this.terms.hashCode();
            int i3 = 47 / 0;
        } else {
            iHashCode = this.terms.hashCode();
        }
        int i4 = FlutterError + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<CardsTermsResponse> getTerms() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.terms;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardsActivationContractResponse)) {
            int i2 = FlutterError + 37;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.terms, ((CardsActivationContractResponse) other).terms)) {
            int i3 = ColorUtils + 39;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }
        int i5 = ColorUtils + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final CardsActivationContractResponse copy(List<CardsTermsResponse> terms) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(terms, "");
        CardsActivationContractResponse cardsActivationContractResponse = new CardsActivationContractResponse(terms);
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return cardsActivationContractResponse;
    }

    public final List<CardsTermsResponse> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<CardsTermsResponse> list = this.terms;
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardsActivationContractResponse copy$default(CardsActivationContractResponse cardsActivationContractResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 115;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 59;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                List<CardsTermsResponse> list2 = cardsActivationContractResponse.terms;
                throw null;
            }
            list = cardsActivationContractResponse.terms;
        }
        return cardsActivationContractResponse.copy(list);
    }
}
