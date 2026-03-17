package br.com.xpinc.finance.appconfig.firestore.settings.datasource.model;

import com.google.android.gms.stats.CodePackage;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/model/InvestmentSettingDTO;", "", "", Constants.IDENTIFIER, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getIdentifier", "()Ljava/lang/String;", "Companion", CodePackage.SECURITY, "NOTIFICATIONS", "USER_DATA", "DIGITAL_ACCOUNT_REACTIVATION"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentSettingDTO extends Enum<InvestmentSettingDTO> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvestmentSettingDTO[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private static final Map<String, InvestmentSettingDTO> map;
    private final String identifier;
    public static final InvestmentSettingDTO SECURITY = new InvestmentSettingDTO(CodePackage.SECURITY, 0, "security");
    public static final InvestmentSettingDTO NOTIFICATIONS = new InvestmentSettingDTO("NOTIFICATIONS", 1, "notifications");
    public static final InvestmentSettingDTO USER_DATA = new InvestmentSettingDTO("USER_DATA", 2, "userData");
    public static final InvestmentSettingDTO DIGITAL_ACCOUNT_REACTIVATION = new InvestmentSettingDTO("DIGITAL_ACCOUNT_REACTIVATION", 3, "digitalAccountReactivation");

    private InvestmentSettingDTO(String str, int i, String str2) {
        super(str, i);
        this.identifier = str2;
    }

    static {
        int i = 0;
        InvestmentSettingDTO[] investmentSettingDTOArr$values = $values();
        $VALUES = investmentSettingDTOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(investmentSettingDTOArr$values);
        INSTANCE = new Companion(null);
        InvestmentSettingDTO[] investmentSettingDTOArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(investmentSettingDTOArrValues.length), 16));
        int length = investmentSettingDTOArrValues.length;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 2 % 2;
        while (i < length) {
            int i5 = ColorUtils + 105;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                InvestmentSettingDTO investmentSettingDTO = investmentSettingDTOArrValues[i];
                linkedHashMap.put(investmentSettingDTO.identifier, investmentSettingDTO);
                i++;
            } else {
                InvestmentSettingDTO investmentSettingDTO2 = investmentSettingDTOArrValues[i];
                linkedHashMap.put(investmentSettingDTO2.identifier, investmentSettingDTO2);
                i += 89;
            }
        }
        map = linkedHashMap;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/model/InvestmentSettingDTO$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/model/InvestmentSettingDTO;", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/model/InvestmentSettingDTO;", "", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0021, code lost:
        
            if (r3 != null) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
        
            if (r3 != null) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
        
            r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.Companion.ColorUtilsCompanion + 107;
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.Companion.FlutterError = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
        
            return r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
        
            throw new java.lang.RuntimeException();
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO FlutterError(java.lang.String r3) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.Companion.ColorUtilsCompanion
                int r1 = r1 + 21
                int r2 = r1 % 128
                br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.Companion.FlutterError = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 == 0) goto L24
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                java.util.Map r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.access$getMap$cp()
                java.lang.Object r3 = r1.get(r3)
                br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO r3 = (br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO) r3
                r1 = 55
                int r1 = r1 / 0
                if (r3 == 0) goto L3d
                goto L33
            L24:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                java.util.Map r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.access$getMap$cp()
                java.lang.Object r3 = r1.get(r3)
                br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO r3 = (br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO) r3
                if (r3 == 0) goto L3d
            L33:
                int r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.Companion.ColorUtilsCompanion
                int r1 = r1 + 107
                int r2 = r1 % 128
                br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.Companion.FlutterError = r2
                int r1 = r1 % r0
                return r3
            L3d:
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                r3.<init>()
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.Companion.FlutterError(java.lang.String):br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static InvestmentSettingDTO valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        InvestmentSettingDTO investmentSettingDTO = (InvestmentSettingDTO) Enum.valueOf(InvestmentSettingDTO.class, str);
        int i3 = FlutterError + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return investmentSettingDTO;
    }

    public static InvestmentSettingDTO[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InvestmentSettingDTO[] investmentSettingDTOArr = (InvestmentSettingDTO[]) $VALUES.clone();
        int i4 = FlutterError + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
        return investmentSettingDTOArr;
    }

    public final String getIdentifier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.identifier;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 25 / 0;
        }
        return str;
    }

    public static EnumEntries<InvestmentSettingDTO> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<InvestmentSettingDTO> enumEntries = $ENTRIES;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Map<String, InvestmentSettingDTO> map2 = map;
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
        return map2;
    }

    private static final /* synthetic */ InvestmentSettingDTO[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        InvestmentSettingDTO[] investmentSettingDTOArr = {SECURITY, NOTIFICATIONS, USER_DATA, DIGITAL_ACCOUNT_REACTIVATION};
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 22 / 0;
        }
        return investmentSettingDTOArr;
    }
}
