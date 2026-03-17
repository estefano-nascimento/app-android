package br.com.xpinc.finance.navigations.deeplinks.faq;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/LimitsFaqArticleDeeplink;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "LimitsFaqArticlesID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LimitsFaqArticleDeeplink {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;
    private final String IsEnabledMessageCompanion;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/LimitsFaqArticleDeeplink$LimitsFaqArticlesID;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "Companion", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class LimitsFaqArticlesID {
        private static final /* synthetic */ EnumEntries ColorUtils;
        private static final /* synthetic */ LimitsFaqArticlesID[] ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static int Messages_gKt = 0;
        private static int ToggleMessage = 1;
        private static int WakelockPlusApi = 0;
        private static int WakelockPlusApiCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;
        public static final LimitsFaqArticlesID IsEnabledMessage = new LimitsFaqArticlesID("RICO", 0, 624);
        public static final LimitsFaqArticlesID FlutterError = new LimitsFaqArticlesID("XP", 1, 239);

        private LimitsFaqArticlesID(String str, int i, int i2) {
            this.ColorUtilsCompanion = i2;
        }

        static {
            LimitsFaqArticlesID[] limitsFaqArticlesIDArrIsEnabledMessage = IsEnabledMessage();
            ColorUtilsCompanion = limitsFaqArticlesIDArrIsEnabledMessage;
            ColorUtils = EnumEntriesKt.enumEntries(limitsFaqArticlesIDArrIsEnabledMessage);
            DefaultConstructorMarker defaultConstructorMarker = null;
            INSTANCE = new Companion(defaultConstructorMarker);
            int i = WakelockPlusApiCompanion + 1;
            WakelockPlusApi = i % 128;
            if (i % 2 == 0) {
                return;
            }
            defaultConstructorMarker.hashCode();
            throw null;
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/LimitsFaqArticleDeeplink$LimitsFaqArticlesID$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static LimitsFaqArticlesID valueOf(String str) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 59;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            LimitsFaqArticlesID limitsFaqArticlesID = (LimitsFaqArticlesID) Enum.valueOf(LimitsFaqArticlesID.class, str);
            int i4 = ToggleMessage + 99;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                return limitsFaqArticlesID;
            }
            throw null;
        }

        public static LimitsFaqArticlesID[] values() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 121;
            ToggleMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            LimitsFaqArticlesID[] limitsFaqArticlesIDArr = (LimitsFaqArticlesID[]) ColorUtilsCompanion.clone();
            int i3 = Messages_gKt + 25;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return limitsFaqArticlesIDArr;
            }
            throw null;
        }

        private static final /* synthetic */ LimitsFaqArticlesID[] IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 69;
            Messages_gKt = i2 % 128;
            LimitsFaqArticlesID[] limitsFaqArticlesIDArr = new LimitsFaqArticlesID[2];
            if (i2 % 2 != 0) {
                limitsFaqArticlesIDArr[0] = IsEnabledMessage;
                limitsFaqArticlesIDArr[0] = FlutterError;
            } else {
                limitsFaqArticlesIDArr[0] = IsEnabledMessage;
                limitsFaqArticlesIDArr[1] = FlutterError;
            }
            return limitsFaqArticlesIDArr;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        boolean z = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("LimitsFaqArticleDeeplink(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.IsEnabledMessageCompanion.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
        int i4 = ColorUtils + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = FlutterError + 41;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(p0 instanceof LimitsFaqArticleDeeplink)) {
            return false;
        }
        LimitsFaqArticleDeeplink limitsFaqArticleDeeplink = (LimitsFaqArticleDeeplink) p0;
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, limitsFaqArticleDeeplink.IsEnabledMessageCompanion)) {
            return this.ColorUtilsCompanion == limitsFaqArticleDeeplink.ColorUtilsCompanion;
        }
        int i3 = ColorUtils + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }
}
