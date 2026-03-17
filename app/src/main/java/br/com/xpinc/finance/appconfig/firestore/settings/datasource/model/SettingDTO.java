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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/model/SettingDTO;", "", "", Constants.IDENTIFIER, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getIdentifier", "()Ljava/lang/String;", "Companion", CodePackage.SECURITY, "MY_KEYS", "MY_LIMITS", "NOTIFICATIONS", "USER_DATA"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SettingDTO extends Enum<SettingDTO> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SettingDTO[] $VALUES;
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static final Map<String, SettingDTO> map;
    private final String identifier;
    public static final SettingDTO SECURITY = new SettingDTO(CodePackage.SECURITY, 0, "security");
    public static final SettingDTO MY_KEYS = new SettingDTO("MY_KEYS", 1, "myKeys");
    public static final SettingDTO MY_LIMITS = new SettingDTO("MY_LIMITS", 2, "myLimits");
    public static final SettingDTO NOTIFICATIONS = new SettingDTO("NOTIFICATIONS", 3, "notifications");
    public static final SettingDTO USER_DATA = new SettingDTO("USER_DATA", 4, "userData");

    private SettingDTO(String str, int i, String str2) {
        super(str, i);
        this.identifier = str2;
    }

    static {
        int i = 0;
        SettingDTO[] settingDTOArr$values = $values();
        $VALUES = settingDTOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(settingDTOArr$values);
        INSTANCE = new Companion(null);
        SettingDTO[] settingDTOArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(settingDTOArrValues.length), 16));
        int length = settingDTOArrValues.length;
        int i2 = 2 % 2;
        while (i < length) {
            int i3 = ColorUtils + 31;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                SettingDTO settingDTO = settingDTOArrValues[i];
                linkedHashMap.put(settingDTO.identifier, settingDTO);
                i++;
            } else {
                SettingDTO settingDTO2 = settingDTOArrValues[i];
                linkedHashMap.put(settingDTO2.identifier, settingDTO2);
                i += 42;
            }
        }
        map = linkedHashMap;
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/model/SettingDTO$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/model/SettingDTO;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/model/SettingDTO;", "", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static SettingDTO ColorUtils(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SettingDTO settingDTO = (SettingDTO) SettingDTO.access$getMap$cp().get(p0);
            if (settingDTO == null) {
                throw new RuntimeException();
            }
            int i2 = FlutterError;
            int i3 = i2 + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 39;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return settingDTO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SettingDTO valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        SettingDTO settingDTO = (SettingDTO) Enum.valueOf(SettingDTO.class, str);
        int i3 = FlutterError + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return settingDTO;
    }

    public static SettingDTO[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        SettingDTO[] settingDTOArr = (SettingDTO[]) $VALUES.clone();
        int i3 = IsEnabledMessage + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return settingDTOArr;
    }

    public final String getIdentifier() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.identifier;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<SettingDTO> getEntries() {
        EnumEntries<SettingDTO> enumEntries;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 44 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Map<String, SettingDTO> map2 = map;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return map2;
    }

    private static final /* synthetic */ SettingDTO[] $values() {
        SettingDTO[] settingDTOArr;
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            settingDTOArr = new SettingDTO[3];
            settingDTOArr[1] = SECURITY;
            settingDTOArr[1] = MY_KEYS;
            settingDTOArr[2] = MY_LIMITS;
            settingDTOArr[2] = NOTIFICATIONS;
            settingDTOArr[4] = USER_DATA;
        } else {
            settingDTOArr = new SettingDTO[]{SECURITY, MY_KEYS, MY_LIMITS, NOTIFICATIONS, USER_DATA};
        }
        int i4 = i3 + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return settingDTOArr;
    }
}
