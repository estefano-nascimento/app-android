package br.com.xp.base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lbr/com/xp/base/InvestmentFundDetailCard;", "", "title", "", "label", "value", "tag", "cardItems", "", "Lbr/com/xp/base/InvestmentFundDetailCardItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getLabel", "getValue", "getTag", "getCardItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "base_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentFundDetailCard {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final List<InvestmentFundDetailCardItem> ColorUtils;
    private final String ColorUtilsCompanion;
    private final String FlutterError;
    private final String IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    private InvestmentFundDetailCard(String str, String str2, String str3, String str4, List<InvestmentFundDetailCardItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessageCompanion = str;
        this.FlutterError = str2;
        this.ColorUtilsCompanion = str3;
        this.IsEnabledMessage = str4;
        this.ColorUtils = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        String str2 = this.FlutterError;
        String str3 = this.ColorUtilsCompanion;
        String str4 = this.IsEnabledMessage;
        List<InvestmentFundDetailCardItem> list = this.ColorUtils;
        StringBuilder sb = new StringBuilder("InvestmentFundDetailCard(title=");
        sb.append(str);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(", tag=");
        sb.append(str4);
        sb.append(", cardItems=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.IsEnabledMessageCompanion.hashCode() * 31) + this.FlutterError.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.ColorUtils.hashCode();
        int i4 = Messages_gKt + 9;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = Messages_gKt + 101;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InvestmentFundDetailCard)) {
            int i4 = ToggleMessage + 67;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        InvestmentFundDetailCard investmentFundDetailCard = (InvestmentFundDetailCard) other;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, investmentFundDetailCard.IsEnabledMessageCompanion)) {
            int i6 = Messages_gKt + 79;
            int i7 = i6 % 128;
            ToggleMessage = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 123;
            Messages_gKt = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.FlutterError, investmentFundDetailCard.FlutterError)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, investmentFundDetailCard.ColorUtilsCompanion)) {
            int i11 = Messages_gKt + 115;
            ToggleMessage = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, investmentFundDetailCard.IsEnabledMessage)) {
            return Intrinsics.areEqual(this.ColorUtils, investmentFundDetailCard.ColorUtils);
        }
        int i13 = ToggleMessage + 31;
        Messages_gKt = i13 % 128;
        return i13 % 2 != 0;
    }

    private static InvestmentFundDetailCard ColorUtilsCompanion(String str, String str2, String str3, String str4, List<InvestmentFundDetailCardItem> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(list, "");
        InvestmentFundDetailCard investmentFundDetailCard = new InvestmentFundDetailCard(str, str2, str3, str4, list);
        int i2 = ToggleMessage + 37;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentFundDetailCard;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InvestmentFundDetailCard copy$default(InvestmentFundDetailCard investmentFundDetailCard, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 65;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = investmentFundDetailCard.IsEnabledMessageCompanion;
            int i6 = i4 + 13;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            int i8 = i4 + 75;
            ToggleMessage = i8 % 128;
            int i9 = i8 % 2;
            str2 = investmentFundDetailCard.FlutterError;
        }
        if ((i & 4) != 0) {
            str3 = investmentFundDetailCard.ColorUtilsCompanion;
        }
        if ((i & 8) != 0) {
            str4 = investmentFundDetailCard.IsEnabledMessage;
        }
        if ((i & 16) != 0) {
            list = investmentFundDetailCard.ColorUtils;
        }
        InvestmentFundDetailCard investmentFundDetailCardColorUtilsCompanion = ColorUtilsCompanion(str, str2, str3, str4, list);
        int i10 = ToggleMessage + 39;
        Messages_gKt = i10 % 128;
        int i11 = i10 % 2;
        return investmentFundDetailCardColorUtilsCompanion;
    }
}
