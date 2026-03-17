package br.com.xpinc.finance.navigations.deeplinks.cards;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/cards/CardsOnboardingDeeplink;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardsOnboardingDeeplink {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String IsEnabledMessageCompanion;

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("CardsOnboardingDeeplink(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        int i4 = FlutterError + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof CardsOnboardingDeeplink)) {
            int i2 = FlutterError + 31;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((CardsOnboardingDeeplink) p0).IsEnabledMessageCompanion)) {
            return true;
        }
        int i3 = ColorUtils + 85;
        FlutterError = i3 % 128;
        return i3 % 2 != 0;
    }
}
