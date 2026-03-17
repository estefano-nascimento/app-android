package br.com.xpinc.finance.navigations.deeplinks.faq;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/VehicularDebitsFaqArticleDeeplink;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError", "Z", "VehicularDebitsFaqArticlesID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VehicularDebitsFaqArticleDeeplink {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/VehicularDebitsFaqArticleDeeplink$VehicularDebitsFaqArticlesID;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "IsEnabledMessage", "I", "Companion", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class VehicularDebitsFaqArticlesID {
        private static final /* synthetic */ EnumEntries ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static final /* synthetic */ VehicularDebitsFaqArticlesID[] IsEnabledMessageCompanion;
        private static int Messages_gKt = 0;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApi;
        private final int IsEnabledMessage;
        public static final VehicularDebitsFaqArticlesID FlutterError = new VehicularDebitsFaqArticlesID("RICO", 0, 3144);
        public static final VehicularDebitsFaqArticlesID ColorUtils = new VehicularDebitsFaqArticlesID("XP", 1, 3143);

        private VehicularDebitsFaqArticlesID(String str, int i, int i2) {
            this.IsEnabledMessage = i2;
        }

        static {
            VehicularDebitsFaqArticlesID[] vehicularDebitsFaqArticlesIDArrColorUtilsCompanion = ColorUtilsCompanion();
            IsEnabledMessageCompanion = vehicularDebitsFaqArticlesIDArrColorUtilsCompanion;
            ColorUtilsCompanion = EnumEntriesKt.enumEntries(vehicularDebitsFaqArticlesIDArrColorUtilsCompanion);
            INSTANCE = new Companion(null);
            int i = ToggleMessage + 89;
            WakelockPlusApi = i % 128;
            int i2 = i % 2;
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/VehicularDebitsFaqArticleDeeplink$VehicularDebitsFaqArticlesID$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static VehicularDebitsFaqArticlesID valueOf(String str) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 39;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            VehicularDebitsFaqArticlesID vehicularDebitsFaqArticlesID = (VehicularDebitsFaqArticlesID) Enum.valueOf(VehicularDebitsFaqArticlesID.class, str);
            int i4 = Messages_gKt + 19;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return vehicularDebitsFaqArticlesID;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static VehicularDebitsFaqArticlesID[] values() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 95;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            VehicularDebitsFaqArticlesID[] vehicularDebitsFaqArticlesIDArr = (VehicularDebitsFaqArticlesID[]) IsEnabledMessageCompanion.clone();
            int i4 = Messages_gKt + 103;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 68 / 0;
            }
            return vehicularDebitsFaqArticlesIDArr;
        }

        private static final /* synthetic */ VehicularDebitsFaqArticlesID[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 27;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            VehicularDebitsFaqArticlesID[] vehicularDebitsFaqArticlesIDArr = {FlutterError, ColorUtils};
            int i5 = i2 + 31;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 38 / 0;
            }
            return vehicularDebitsFaqArticlesIDArr;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        boolean z = this.ColorUtils;
        StringBuilder sb = new StringBuilder("VehicularDebitsFaqArticleDeeplink(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.IsEnabledMessageCompanion.hashCode() + 81) >> UByte$$ExternalSyntheticBackport0.m(this.ColorUtils) : (this.IsEnabledMessageCompanion.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        int i3 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof VehicularDebitsFaqArticleDeeplink)) {
            return false;
        }
        VehicularDebitsFaqArticleDeeplink vehicularDebitsFaqArticleDeeplink = (VehicularDebitsFaqArticleDeeplink) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, vehicularDebitsFaqArticleDeeplink.IsEnabledMessageCompanion)) {
            return false;
        }
        if (this.ColorUtils == vehicularDebitsFaqArticleDeeplink.ColorUtils) {
            return true;
        }
        int i3 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }
}
