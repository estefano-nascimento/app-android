package br.com.xpinc.finance.navigations.deeplinks.faq;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/NeedHelpFaqDeeplink;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;Z)V", "FlutterError", "(Z)Ljava/lang/String;", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "Z", "ColorUtils", "NeedHelpFaqDeeplinkPath"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NeedHelpFaqDeeplink {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final boolean IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    public NeedHelpFaqDeeplink(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = z;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        String strFlutterError = FlutterError(this.IsEnabledMessage);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://");
        sb.append(strFlutterError);
        String string = sb.toString();
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    private static String FlutterError(boolean p0) {
        NeedHelpFaqDeeplinkPath needHelpFaqDeeplinkPath;
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (p0) {
            needHelpFaqDeeplinkPath = NeedHelpFaqDeeplinkPath.IsEnabledMessageCompanion;
        } else {
            needHelpFaqDeeplinkPath = NeedHelpFaqDeeplinkPath.IsEnabledMessage;
            int i4 = ColorUtils + 41;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 % 3;
            }
        }
        return needHelpFaqDeeplinkPath.ColorUtils();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/faq/NeedHelpFaqDeeplink$NeedHelpFaqDeeplinkPath;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "FlutterError", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class NeedHelpFaqDeeplinkPath {
        private static final /* synthetic */ EnumEntries ColorUtils;
        private static final /* synthetic */ NeedHelpFaqDeeplinkPath[] ColorUtilsCompanion;
        private static int Messages_gKt = 0;
        private static int ToggleMessage = 1;
        private static int WakelockPlusApi = 1;
        private static int WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtils;
        public static final NeedHelpFaqDeeplinkPath IsEnabledMessageCompanion = new NeedHelpFaqDeeplinkPath("RICO", 0, "faq-home");
        public static final NeedHelpFaqDeeplinkPath IsEnabledMessage = new NeedHelpFaqDeeplinkPath("XP", 1, "faq");

        private NeedHelpFaqDeeplinkPath(String str, int i, String str2) {
            this.ColorUtils = str2;
        }

        static {
            NeedHelpFaqDeeplinkPath[] needHelpFaqDeeplinkPathArrColorUtilsCompanion = ColorUtilsCompanion();
            ColorUtilsCompanion = needHelpFaqDeeplinkPathArrColorUtilsCompanion;
            ColorUtils = EnumEntriesKt.enumEntries(needHelpFaqDeeplinkPathArrColorUtilsCompanion);
            int i = ToggleMessage + 53;
            Messages_gKt = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static NeedHelpFaqDeeplinkPath valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 9;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            NeedHelpFaqDeeplinkPath needHelpFaqDeeplinkPath = (NeedHelpFaqDeeplinkPath) Enum.valueOf(NeedHelpFaqDeeplinkPath.class, str);
            int i4 = WakelockPlusApiCompanion + 35;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return needHelpFaqDeeplinkPath;
        }

        public static NeedHelpFaqDeeplinkPath[] values() {
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 21;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            NeedHelpFaqDeeplinkPath[] needHelpFaqDeeplinkPathArr = (NeedHelpFaqDeeplinkPath[]) ColorUtilsCompanion.clone();
            int i3 = WakelockPlusApiCompanion + 35;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 6 / 0;
            }
            return needHelpFaqDeeplinkPathArr;
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 93;
            int i3 = i2 % 128;
            WakelockPlusApi = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 115;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 64 / 0;
            }
            return str;
        }

        private static final /* synthetic */ NeedHelpFaqDeeplinkPath[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 25;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            NeedHelpFaqDeeplinkPath[] needHelpFaqDeeplinkPathArr = {IsEnabledMessageCompanion, IsEnabledMessage};
            int i5 = i2 + 61;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 != 0) {
                return needHelpFaqDeeplinkPathArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        boolean z = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("NeedHelpFaqDeeplink(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", IsEnabledMessage=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 64 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.IsEnabledMessageCompanion.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int i4 = ColorUtils + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof NeedHelpFaqDeeplink)) {
            return false;
        }
        NeedHelpFaqDeeplink needHelpFaqDeeplink = (NeedHelpFaqDeeplink) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, needHelpFaqDeeplink.IsEnabledMessageCompanion)) {
            int i2 = ColorUtils + 77;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (this.IsEnabledMessage == needHelpFaqDeeplink.IsEnabledMessage) {
            return true;
        }
        int i3 = ColorUtils + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }
}
