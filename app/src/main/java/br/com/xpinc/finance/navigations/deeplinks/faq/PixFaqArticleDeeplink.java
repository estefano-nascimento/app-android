package br.com.xpinc.finance.navigations.deeplinks.faq;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/PixFaqArticleDeeplink;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError", "Z", "PixFaqArticlesID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixFaqArticleDeeplink {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    private final boolean FlutterError;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/PixFaqArticleDeeplink$PixFaqArticlesID;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "IsEnabledMessage", "I", "ColorUtilsCompanion", "Companion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class PixFaqArticlesID {
        private static final /* synthetic */ PixFaqArticlesID[] ColorUtils;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static final /* synthetic */ EnumEntries FlutterError;
        private static int Messages_gKt = 0;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApi = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;
        public static final PixFaqArticlesID ColorUtilsCompanion = new PixFaqArticlesID("RICO", 0, 623);
        public static final PixFaqArticlesID IsEnabledMessageCompanion = new PixFaqArticlesID("XP", 1, 209);

        private PixFaqArticlesID(String str, int i, int i2) {
            this.ColorUtilsCompanion = i2;
        }

        static {
            PixFaqArticlesID[] pixFaqArticlesIDArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            ColorUtils = pixFaqArticlesIDArrIsEnabledMessageCompanion;
            FlutterError = EnumEntriesKt.enumEntries(pixFaqArticlesIDArrIsEnabledMessageCompanion);
            INSTANCE = new Companion(null);
            int i = Messages_gKt + 37;
            WakelockPlusApi = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/PixFaqArticleDeeplink$PixFaqArticlesID$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static PixFaqArticlesID valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessage + 109;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PixFaqArticlesID pixFaqArticlesID = (PixFaqArticlesID) Enum.valueOf(PixFaqArticlesID.class, str);
            int i4 = ToggleMessage + 13;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return pixFaqArticlesID;
            }
            throw null;
        }

        public static PixFaqArticlesID[] values() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 105;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PixFaqArticlesID[] pixFaqArticlesIDArr = (PixFaqArticlesID[]) ColorUtils.clone();
            int i4 = ToggleMessage + 17;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return pixFaqArticlesIDArr;
        }

        private static final /* synthetic */ PixFaqArticlesID[] IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessage;
            int i3 = i2 + 13;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            PixFaqArticlesID[] pixFaqArticlesIDArr = {ColorUtilsCompanion, IsEnabledMessageCompanion};
            int i5 = i2 + 43;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return pixFaqArticlesIDArr;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        boolean z = this.FlutterError;
        StringBuilder sb = new StringBuilder("PixFaqArticleDeeplink(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.IsEnabledMessageCompanion.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtils + 39;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof PixFaqArticleDeeplink)) {
            int i4 = IsEnabledMessageCompanion + 51;
            ColorUtils = i4 % 128;
            return i4 % 2 == 0;
        }
        PixFaqArticleDeeplink pixFaqArticleDeeplink = (PixFaqArticleDeeplink) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, pixFaqArticleDeeplink.IsEnabledMessageCompanion)) {
            int i5 = ColorUtils + 99;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.FlutterError == pixFaqArticleDeeplink.FlutterError) {
            return true;
        }
        int i7 = IsEnabledMessageCompanion + 93;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
