package br.com.xpinc.finance.activation.service.model.cards;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/cards/CardsOnboardingResponse;", "", "", "hasFinancialService", "Lbr/com/xpinc/finance/activation/service/model/cards/CardsActivationContractResponse;", "cardActivationContract", "<init>", "(ZLbr/com/xpinc/finance/activation/service/model/cards/CardsActivationContractResponse;)V", "component1", "()Z", "component2", "()Lbr/com/xpinc/finance/activation/service/model/cards/CardsActivationContractResponse;", "copy", "(ZLbr/com/xpinc/finance/activation/service/model/cards/CardsActivationContractResponse;)Lbr/com/xpinc/finance/activation/service/model/cards/CardsOnboardingResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getHasFinancialService", "Lbr/com/xpinc/finance/activation/service/model/cards/CardsActivationContractResponse;", "getCardActivationContract"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardsOnboardingResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final CardsActivationContractResponse cardActivationContract;
    private final boolean hasFinancialService;

    public CardsOnboardingResponse(boolean z, CardsActivationContractResponse cardsActivationContractResponse) {
        this.hasFinancialService = z;
        this.cardActivationContract = cardsActivationContractResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.hasFinancialService;
        CardsActivationContractResponse cardsActivationContractResponse = this.cardActivationContract;
        StringBuilder sb = new StringBuilder("CardsOnboardingResponse(hasFinancialService=");
        sb.append(z);
        sb.append(", cardActivationContract=");
        sb.append(cardsActivationContractResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasFinancialService);
        CardsActivationContractResponse cardsActivationContractResponse = this.cardActivationContract;
        if (cardsActivationContractResponse == null) {
            int i2 = IsEnabledMessageCompanion + 105;
            int i3 = i2 % 128;
            ColorUtils = i3;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
            int i4 = i3 + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            iHashCode = cardsActivationContractResponse.hashCode();
        }
        return (iM * 31) + iHashCode;
    }

    public final boolean getHasFinancialService() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.hasFinancialService;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final CardsActivationContractResponse getCardActivationContract() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        CardsActivationContractResponse cardsActivationContractResponse = this.cardActivationContract;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return cardsActivationContractResponse;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        r2 = r2 + 23;
        br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.IsEnabledMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        r6 = (br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r5.hasFinancialService == r6.hasFinancialService) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.cardActivationContract, r6.cardActivationContract) == true) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        r6 = br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.IsEnabledMessageCompanion + 51;
        br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 61;
        br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.IsEnabledMessageCompanion = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r2 % 2) == 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.IsEnabledMessageCompanion
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 36
            int r1 = r1 / r4
            if (r5 != r6) goto L23
            goto L18
        L16:
            if (r5 != r6) goto L23
        L18:
            int r2 = r2 + 61
            int r6 = r2 % 128
            br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.IsEnabledMessageCompanion = r6
            int r2 = r2 % r0
            if (r2 == 0) goto L22
            return r4
        L22:
            return r3
        L23:
            boolean r1 = r6 instanceof br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse
            if (r1 != 0) goto L2f
            int r2 = r2 + 23
            int r6 = r2 % 128
            br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.IsEnabledMessageCompanion = r6
            int r2 = r2 % r0
            return r4
        L2f:
            br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse r6 = (br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse) r6
            boolean r1 = r5.hasFinancialService
            boolean r2 = r6.hasFinancialService
            if (r1 == r2) goto L38
            return r4
        L38:
            br.com.xpinc.finance.activation.service.model.cards.CardsActivationContractResponse r1 = r5.cardActivationContract
            br.com.xpinc.finance.activation.service.model.cards.CardsActivationContractResponse r6 = r6.cardActivationContract
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 == r3) goto L4c
            int r6 = br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.IsEnabledMessageCompanion
            int r6 = r6 + 51
            int r1 = r6 % 128
            br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        L4c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.service.model.cards.CardsOnboardingResponse.equals(java.lang.Object):boolean");
    }

    public final CardsOnboardingResponse copy(boolean hasFinancialService, CardsActivationContractResponse cardActivationContract) {
        int i = 2 % 2;
        CardsOnboardingResponse cardsOnboardingResponse = new CardsOnboardingResponse(hasFinancialService, cardActivationContract);
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return cardsOnboardingResponse;
    }

    public final CardsActivationContractResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        CardsActivationContractResponse cardsActivationContractResponse = this.cardActivationContract;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return cardsActivationContractResponse;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.hasFinancialService;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CardsOnboardingResponse copy$default(CardsOnboardingResponse cardsOnboardingResponse, boolean z, CardsActivationContractResponse cardsActivationContractResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            z = cardsOnboardingResponse.hasFinancialService;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 87;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                CardsActivationContractResponse cardsActivationContractResponse2 = cardsOnboardingResponse.cardActivationContract;
                obj2.hashCode();
                throw null;
            }
            cardsActivationContractResponse = cardsOnboardingResponse.cardActivationContract;
        }
        CardsOnboardingResponse cardsOnboardingResponseCopy = cardsOnboardingResponse.copy(z, cardsActivationContractResponse);
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return cardsOnboardingResponseCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
