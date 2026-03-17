package br.com.xpinc.finance.navigations.deeplinks.faq;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/FaqDeeplink;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "Z", "FlutterError", "FaqArticlesID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FaqDeeplink {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String ColorUtils;
    private final boolean IsEnabledMessage;

    public FaqDeeplink(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = str;
        this.IsEnabledMessage = z;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        FaqArticlesID.Companion companion = FaqArticlesID.INSTANCE;
        int iColorUtils = FaqArticlesID.Companion.ColorUtils(this.IsEnabledMessage);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://faq-list-articles?id=");
        sb.append(iColorUtils);
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/FaqDeeplink$FaqArticlesID;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "IsEnabledMessage", "I", "FlutterError", "()I", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class FaqArticlesID {
        private static final /* synthetic */ FaqArticlesID[] ColorUtils;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
        private static int Messages_gKt = 0;
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApi = 1;
        private static int WakelockPlusApiCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;
        public static final FaqArticlesID ColorUtilsCompanion = new FaqArticlesID("RICO", 0, 622);
        public static final FaqArticlesID FlutterError = new FaqArticlesID("XP", 1, 162);

        private FaqArticlesID(String str, int i, int i2) {
            this.ColorUtilsCompanion = i2;
        }

        static {
            FaqArticlesID[] faqArticlesIDArrColorUtilsCompanion = ColorUtilsCompanion();
            ColorUtils = faqArticlesIDArrColorUtilsCompanion;
            IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(faqArticlesIDArrColorUtilsCompanion);
            INSTANCE = new Companion(null);
            int i = WakelockPlusApi + 83;
            Messages_gKt = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/FaqDeeplink$FaqArticlesID$Companion;", "", "<init>", "()V", "", "p0", "", "ColorUtils", "(Z)I"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            private Companion() {
            }

            public static int ColorUtils(boolean p0) {
                FaqArticlesID faqArticlesID;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 89;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                Object obj = null;
                if (p0) {
                    int i5 = i3 + 57;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    faqArticlesID = FaqArticlesID.ColorUtilsCompanion;
                    if (i6 != 0) {
                        obj.hashCode();
                        throw null;
                    }
                } else {
                    faqArticlesID = FaqArticlesID.FlutterError;
                }
                int iFlutterError = faqArticlesID.FlutterError();
                int i7 = IsEnabledMessage + 103;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return iFlutterError;
                }
                throw null;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static FaqArticlesID valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 27;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            FaqArticlesID faqArticlesID = (FaqArticlesID) Enum.valueOf(FaqArticlesID.class, str);
            int i4 = ToggleMessageCompanion + 21;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return faqArticlesID;
        }

        public static FaqArticlesID[] values() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 41;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return (FaqArticlesID[]) ColorUtils.clone();
            }
            int i3 = 85 / 0;
            return (FaqArticlesID[]) ColorUtils.clone();
        }

        public final int FlutterError() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 63;
            ToggleMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = this.ColorUtilsCompanion;
            int i5 = i2 + 51;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return i4;
            }
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ FaqArticlesID[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 25;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return new FaqArticlesID[]{ColorUtilsCompanion, FlutterError};
            }
            FaqArticlesID[] faqArticlesIDArr = new FaqArticlesID[3];
            faqArticlesIDArr[0] = ColorUtilsCompanion;
            faqArticlesIDArr[0] = FlutterError;
            return faqArticlesIDArr;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        boolean z = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("FaqDeeplink(ColorUtils=");
        sb.append(str);
        sb.append(", IsEnabledMessage=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.ColorUtils.hashCode();
        return i3 != 0 ? (iHashCode >>> 105) * UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage) : (iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof FaqDeeplink)) {
            return false;
        }
        FaqDeeplink faqDeeplink = (FaqDeeplink) p0;
        if (!Intrinsics.areEqual(this.ColorUtils, faqDeeplink.ColorUtils) || this.IsEnabledMessage != faqDeeplink.IsEnabledMessage) {
            return false;
        }
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }
}
