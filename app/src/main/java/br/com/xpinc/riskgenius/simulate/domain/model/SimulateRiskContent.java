package br.com.xpinc.riskgenius.simulate.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJb\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u0018R\u001a\u0010\n\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b/\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b0\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b1\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b3\u0010\u001d"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;", "", "", "walletRiskState", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "cardRiskContent", "", "shouldOpenBottomSheet", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "alert", FirebaseAnalytics.Param.TERM, "disclaimer", "checkboxText", "Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;", "state", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;ZLbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;Ljava/lang/String;Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "component3", "()Z", "component4", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "component5", "component6", "component7", "component8", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;ZLbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;Ljava/lang/String;Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;)Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getWalletRiskState", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "getCardRiskContent", "Z", "getShouldOpenBottomSheet", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "getAlert", "getTerm", "getDisclaimer", "getCheckboxText", "Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;", "getState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimulateRiskContent {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final SimulateTextContent alert;
    private final CardRiskContent cardRiskContent;
    private final String checkboxText;
    private final SimulateTextContent disclaimer;
    private final boolean shouldOpenBottomSheet;
    private final GeniusState state;
    private final SimulateTextContent term;
    private final String walletRiskState;

    public SimulateRiskContent(String str, CardRiskContent cardRiskContent, boolean z, SimulateTextContent simulateTextContent, SimulateTextContent simulateTextContent2, SimulateTextContent simulateTextContent3, String str2, GeniusState geniusState) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(cardRiskContent, "");
        Intrinsics.checkNotNullParameter(simulateTextContent, "");
        Intrinsics.checkNotNullParameter(simulateTextContent2, "");
        Intrinsics.checkNotNullParameter(simulateTextContent3, "");
        Intrinsics.checkNotNullParameter(geniusState, "");
        this.walletRiskState = str;
        this.cardRiskContent = cardRiskContent;
        this.shouldOpenBottomSheet = z;
        this.alert = simulateTextContent;
        this.term = simulateTextContent2;
        this.disclaimer = simulateTextContent3;
        this.checkboxText = str2;
        this.state = geniusState;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.walletRiskState;
        CardRiskContent cardRiskContent = this.cardRiskContent;
        boolean z = this.shouldOpenBottomSheet;
        SimulateTextContent simulateTextContent = this.alert;
        SimulateTextContent simulateTextContent2 = this.term;
        SimulateTextContent simulateTextContent3 = this.disclaimer;
        String str2 = this.checkboxText;
        GeniusState geniusState = this.state;
        StringBuilder sb = new StringBuilder("SimulateRiskContent(walletRiskState=");
        sb.append(str);
        sb.append(", cardRiskContent=");
        sb.append(cardRiskContent);
        sb.append(", shouldOpenBottomSheet=");
        sb.append(z);
        sb.append(", alert=");
        sb.append(simulateTextContent);
        sb.append(", term=");
        sb.append(simulateTextContent2);
        sb.append(", disclaimer=");
        sb.append(simulateTextContent3);
        sb.append(", checkboxText=");
        sb.append(str2);
        sb.append(", state=");
        sb.append(geniusState);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.walletRiskState.hashCode();
        int iHashCode3 = this.cardRiskContent.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.shouldOpenBottomSheet);
        int iHashCode4 = this.alert.hashCode();
        int iHashCode5 = this.term.hashCode();
        int iHashCode6 = this.disclaimer.hashCode();
        String str = this.checkboxText;
        if (str == null) {
            int i2 = ColorUtils + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode7 = (((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iM) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + this.state.hashCode();
        int i4 = IsEnabledMessage + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode7;
    }

    public final String getWalletRiskState() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.walletRiskState;
        int i5 = i2 + 45;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SimulateTextContent getTerm() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SimulateTextContent simulateTextContent = this.term;
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return simulateTextContent;
    }

    public final GeniusState getState() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        GeniusState geniusState = this.state;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return geniusState;
        }
        throw null;
    }

    public final boolean getShouldOpenBottomSheet() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.shouldOpenBottomSheet;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 90 / 0;
        }
        return z;
    }

    public final SimulateTextContent getDisclaimer() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SimulateTextContent simulateTextContent = this.disclaimer;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return simulateTextContent;
    }

    public final String getCheckboxText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.checkboxText;
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final CardRiskContent getCardRiskContent() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CardRiskContent cardRiskContent = this.cardRiskContent;
        int i4 = i2 + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return cardRiskContent;
    }

    public final SimulateTextContent getAlert() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SimulateTextContent simulateTextContent = this.alert;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return simulateTextContent;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 71;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SimulateRiskContent)) {
            int i4 = IsEnabledMessage + 95;
            ColorUtils = i4 % 128;
            return i4 % 2 == 0;
        }
        SimulateRiskContent simulateRiskContent = (SimulateRiskContent) other;
        if (!Intrinsics.areEqual(this.walletRiskState, simulateRiskContent.walletRiskState) || !Intrinsics.areEqual(this.cardRiskContent, simulateRiskContent.cardRiskContent) || this.shouldOpenBottomSheet != simulateRiskContent.shouldOpenBottomSheet || !Intrinsics.areEqual(this.alert, simulateRiskContent.alert)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.term, simulateRiskContent.term)) {
            int i5 = IsEnabledMessage + 73;
            ColorUtils = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.disclaimer, simulateRiskContent.disclaimer)) {
            int i6 = ColorUtils + 83;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.checkboxText, simulateRiskContent.checkboxText)) {
            int i8 = IsEnabledMessage + 125;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.state != simulateRiskContent.state) {
            int i10 = IsEnabledMessage + 15;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        int i12 = ColorUtils + 25;
        IsEnabledMessage = i12 % 128;
        int i13 = i12 % 2;
        return true;
    }

    public final SimulateRiskContent copy(String walletRiskState, CardRiskContent cardRiskContent, boolean shouldOpenBottomSheet, SimulateTextContent alert, SimulateTextContent term, SimulateTextContent disclaimer, String checkboxText, GeniusState state) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(walletRiskState, "");
        Intrinsics.checkNotNullParameter(cardRiskContent, "");
        Intrinsics.checkNotNullParameter(alert, "");
        Intrinsics.checkNotNullParameter(term, "");
        Intrinsics.checkNotNullParameter(disclaimer, "");
        Intrinsics.checkNotNullParameter(state, "");
        SimulateRiskContent simulateRiskContent = new SimulateRiskContent(walletRiskState, cardRiskContent, shouldOpenBottomSheet, alert, term, disclaimer, checkboxText, state);
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return simulateRiskContent;
    }

    public final GeniusState component8() {
        GeniusState geniusState;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            geniusState = this.state;
            int i4 = 61 / 0;
        } else {
            geniusState = this.state;
        }
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return geniusState;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.checkboxText;
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    public final SimulateTextContent component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.disclaimer;
        }
        throw null;
    }

    public final SimulateTextContent component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        SimulateTextContent simulateTextContent = this.term;
        int i4 = i3 + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return simulateTextContent;
        }
        throw null;
    }

    public final SimulateTextContent component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SimulateTextContent simulateTextContent = this.alert;
        int i4 = i3 + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return simulateTextContent;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.shouldOpenBottomSheet;
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
        return z;
    }

    public final CardRiskContent component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        CardRiskContent cardRiskContent = this.cardRiskContent;
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return cardRiskContent;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.walletRiskState;
        }
        throw null;
    }

    public static /* synthetic */ SimulateRiskContent copy$default(SimulateRiskContent simulateRiskContent, String str, CardRiskContent cardRiskContent, boolean z, SimulateTextContent simulateTextContent, SimulateTextContent simulateTextContent2, SimulateTextContent simulateTextContent3, String str2, GeniusState geniusState, int i, Object obj) {
        SimulateTextContent simulateTextContent4;
        SimulateTextContent simulateTextContent5;
        String str3;
        GeniusState geniusState2;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 29;
        IsEnabledMessage = i4 % 128;
        String str4 = (i4 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : simulateRiskContent.walletRiskState;
        CardRiskContent cardRiskContent2 = (i & 2) != 0 ? simulateRiskContent.cardRiskContent : cardRiskContent;
        boolean z2 = (i & 4) != 0 ? simulateRiskContent.shouldOpenBottomSheet : z;
        SimulateTextContent simulateTextContent6 = (i & 8) != 0 ? simulateRiskContent.alert : simulateTextContent;
        Object obj2 = null;
        if ((i & 16) != 0) {
            int i5 = i3 + 29;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                SimulateTextContent simulateTextContent7 = simulateRiskContent.term;
                throw null;
            }
            simulateTextContent4 = simulateRiskContent.term;
        } else {
            simulateTextContent4 = simulateTextContent2;
        }
        if ((i & 32) != 0) {
            int i6 = i3 + 61;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                SimulateTextContent simulateTextContent8 = simulateRiskContent.disclaimer;
                obj2.hashCode();
                throw null;
            }
            simulateTextContent5 = simulateRiskContent.disclaimer;
        } else {
            simulateTextContent5 = simulateTextContent3;
        }
        if ((i & 64) != 0) {
            int i7 = IsEnabledMessage + 59;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str3 = simulateRiskContent.checkboxText;
        } else {
            str3 = str2;
        }
        if ((i & 128) != 0) {
            geniusState2 = simulateRiskContent.state;
            int i9 = IsEnabledMessage + 99;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 2 / 3;
            }
        } else {
            geniusState2 = geniusState;
        }
        return simulateRiskContent.copy(str4, cardRiskContent2, z2, simulateTextContent6, simulateTextContent4, simulateTextContent5, str3, geniusState2);
    }
}
