package br.com.xpinc.finance.navigations.deeplinks.faq;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/WithdrawalArticleDeeplink;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "FlutterError", "ColorUtilsCompanion", "Z", "WithdrawalFaqArticlesID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WithdrawalArticleDeeplink {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/WithdrawalArticleDeeplink$WithdrawalFaqArticlesID;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "Companion", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class WithdrawalFaqArticlesID {
        public static final WithdrawalFaqArticlesID ColorUtils = new WithdrawalFaqArticlesID("RICO", 0, 625);
        public static final WithdrawalFaqArticlesID ColorUtilsCompanion = new WithdrawalFaqArticlesID("XP", 1, 165);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static final /* synthetic */ WithdrawalFaqArticlesID[] FlutterError;
        private static final /* synthetic */ EnumEntries IsEnabledMessage;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApi = 0;
        private static int WakelockPlusApiCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        private WithdrawalFaqArticlesID(String str, int i, int i2) {
            this.IsEnabledMessage = i2;
        }

        static {
            WithdrawalFaqArticlesID[] withdrawalFaqArticlesIDArrColorUtils = ColorUtils();
            FlutterError = withdrawalFaqArticlesIDArrColorUtils;
            IsEnabledMessage = EnumEntriesKt.enumEntries(withdrawalFaqArticlesIDArrColorUtils);
            INSTANCE = new Companion(null);
            int i = ToggleMessageCompanion + 3;
            ToggleMessage = i % 128;
            int i2 = i % 2;
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/WithdrawalArticleDeeplink$WithdrawalFaqArticlesID$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static WithdrawalFaqArticlesID valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 73;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            WithdrawalFaqArticlesID withdrawalFaqArticlesID = (WithdrawalFaqArticlesID) Enum.valueOf(WithdrawalFaqArticlesID.class, str);
            int i4 = WakelockPlusApiCompanion + 63;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                return withdrawalFaqArticlesID;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static WithdrawalFaqArticlesID[] values() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 55;
            WakelockPlusApi = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            WithdrawalFaqArticlesID[] withdrawalFaqArticlesIDArr = (WithdrawalFaqArticlesID[]) FlutterError.clone();
            int i3 = WakelockPlusApiCompanion + 25;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                return withdrawalFaqArticlesIDArr;
            }
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ WithdrawalFaqArticlesID[] ColorUtils() {
            WithdrawalFaqArticlesID[] withdrawalFaqArticlesIDArr;
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 47;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 != 0) {
                withdrawalFaqArticlesIDArr = new WithdrawalFaqArticlesID[3];
                withdrawalFaqArticlesIDArr[1] = ColorUtils;
                withdrawalFaqArticlesIDArr[1] = ColorUtilsCompanion;
            } else {
                withdrawalFaqArticlesIDArr = new WithdrawalFaqArticlesID[]{ColorUtils, ColorUtilsCompanion};
            }
            int i4 = i2 + 115;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                return withdrawalFaqArticlesIDArr;
            }
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.FlutterError;
        boolean z = this.ColorUtils;
        StringBuilder sb = new StringBuilder("WithdrawalArticleDeeplink(FlutterError=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.FlutterError.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        int i4 = IsEnabledMessageCompanion + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof WithdrawalArticleDeeplink)) {
            int i2 = IsEnabledMessageCompanion + 27;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        WithdrawalArticleDeeplink withdrawalArticleDeeplink = (WithdrawalArticleDeeplink) p0;
        if (!Intrinsics.areEqual(this.FlutterError, withdrawalArticleDeeplink.FlutterError)) {
            int i4 = FlutterError;
            int i5 = i4 + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 113;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.ColorUtils != withdrawalArticleDeeplink.ColorUtils) {
            int i9 = FlutterError + 55;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        int i11 = IsEnabledMessageCompanion + 47;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        return true;
    }
}
