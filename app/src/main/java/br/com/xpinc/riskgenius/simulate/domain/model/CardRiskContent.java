package br.com.xpinc.riskgenius.simulate.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "", "", "title", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardScoreContent;", "cardScore", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/riskgenius/simulate/domain/model/CardScoreContent;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/CardScoreContent;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/riskgenius/simulate/domain/model/CardScoreContent;)Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardScoreContent;", "getCardScore"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardRiskContent {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CardScoreContent cardScore;
    private final String title;

    public CardRiskContent(String str, CardScoreContent cardScoreContent) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.cardScore = cardScoreContent;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        CardScoreContent cardScoreContent = this.cardScore;
        StringBuilder sb = new StringBuilder("CardRiskContent(title=");
        sb.append(str);
        sb.append(", cardScore=");
        sb.append(cardScoreContent);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.title.hashCode();
        CardScoreContent cardScoreContent = this.cardScore;
        if (cardScoreContent == null) {
            int i4 = FlutterError + 57;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = cardScoreContent.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 91 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CardScoreContent getCardScore() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        CardScoreContent cardScoreContent = this.cardScore;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return cardScoreContent;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardRiskContent)) {
            return false;
        }
        CardRiskContent cardRiskContent = (CardRiskContent) other;
        if (Intrinsics.areEqual(this.title, cardRiskContent.title)) {
            return Intrinsics.areEqual(this.cardScore, cardRiskContent.cardScore);
        }
        int i4 = IsEnabledMessageCompanion + 103;
        int i5 = i4 % 128;
        FlutterError = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 99;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 48 / 0;
        }
        return false;
    }

    public final CardRiskContent copy(String title, CardScoreContent cardScore) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        CardRiskContent cardRiskContent = new CardRiskContent(title, cardScore);
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return cardRiskContent;
        }
        throw null;
    }

    public final CardScoreContent component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        CardScoreContent cardScoreContent = this.cardScore;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return cardScoreContent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CardRiskContent copy$default(CardRiskContent cardRiskContent, String str, CardScoreContent cardScoreContent, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 49;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = cardRiskContent.title;
            int i5 = i4 + 77;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = i4 + 97;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            cardScoreContent = cardRiskContent.cardScore;
            if (i8 != 0) {
                int i9 = 64 / 0;
            }
        }
        return cardRiskContent.copy(str, cardScoreContent);
    }
}
