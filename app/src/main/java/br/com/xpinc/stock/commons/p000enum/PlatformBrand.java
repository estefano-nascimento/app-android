package br.com.xpinc.stock.commons.p000enum;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/stock/commons/enum/PlatformBrand;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlatformBrand {
    private static final /* synthetic */ PlatformBrand[] ColorUtils;
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final PlatformBrand FlutterError = new PlatformBrand("RICO", 0);
    public static final PlatformBrand IsEnabledMessageCompanion = new PlatformBrand("XP", 1);

    private PlatformBrand(String str, int i) {
    }

    static {
        PlatformBrand[] platformBrandArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ColorUtils = platformBrandArrIsEnabledMessageCompanion;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(platformBrandArrIsEnabledMessageCompanion);
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 49;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commons/enum/PlatformBrand$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p0", "Lbr/com/xpinc/stock/commons/enum/PlatformBrand;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/environment/Environments;)Lbr/com/xpinc/stock/commons/enum/PlatformBrand;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
        
            r5 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.FlutterError;
            r1 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.ColorUtilsCompanion + 79;
            br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.ColorUtils = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
        
            return br.com.xpinc.stock.commons.p000enum.PlatformBrand.IsEnabledMessageCompanion;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x001e, code lost:
        
            if (kotlin.text.StringsKt.equals(r5.FlutterError(), "xp", true) != false) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
        
            if (kotlin.text.StringsKt.equals(r5.FlutterError(), "xp", true) != false) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.stock.commons.p000enum.PlatformBrand FlutterError(br.com.xpinc.mobile.commons.environment.Environments r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.ColorUtilsCompanion
                int r1 = r1 + 117
                int r2 = r1 % 128
                br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.ColorUtils = r2
                int r1 = r1 % r0
                r2 = 1
                java.lang.String r3 = "xp"
                java.lang.String r4 = ""
                if (r1 != 0) goto L21
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
                java.lang.String r5 = r5.FlutterError()
                boolean r5 = kotlin.text.StringsKt.equals(r5, r3, r2)
                if (r5 == 0) goto L31
                goto L2e
            L21:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
                java.lang.String r5 = r5.FlutterError()
                boolean r5 = kotlin.text.StringsKt.equals(r5, r3, r2)
                if (r5 == 0) goto L31
            L2e:
                br.com.xpinc.stock.commons.enum.PlatformBrand r5 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.IsEnabledMessageCompanion
                goto L3c
            L31:
                br.com.xpinc.stock.commons.enum.PlatformBrand r5 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.FlutterError
                int r1 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.ColorUtilsCompanion
                int r1 = r1 + 79
                int r2 = r1 % 128
                br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.ColorUtils = r2
                int r1 = r1 % r0
            L3c:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(br.com.xpinc.mobile.commons.environment.Environments):br.com.xpinc.stock.commons.enum.PlatformBrand");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static PlatformBrand valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PlatformBrand platformBrand = (PlatformBrand) Enum.valueOf(PlatformBrand.class, str);
        int i3 = IsEnabledMessage + 61;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return platformBrand;
    }

    public static PlatformBrand[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PlatformBrand[] platformBrandArr = (PlatformBrand[]) ColorUtils.clone();
        int i4 = WakelockPlusApiCompanion + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return platformBrandArr;
    }

    private static final /* synthetic */ PlatformBrand[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return new PlatformBrand[]{FlutterError, IsEnabledMessageCompanion};
        }
        PlatformBrand[] platformBrandArr = new PlatformBrand[3];
        platformBrandArr[1] = FlutterError;
        platformBrandArr[0] = IsEnabledMessageCompanion;
        return platformBrandArr;
    }
}
