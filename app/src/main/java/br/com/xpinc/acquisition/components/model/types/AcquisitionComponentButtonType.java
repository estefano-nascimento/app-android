package br.com.xpinc.acquisition.components.model.types;

import br.com.xpinc.acquisition.components.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentButtonType;", "", "", "type", "", "styleAttr", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "I", "getStyleAttr", "()I", "Companion", "PRIMARY", "SECONDARY", "PRIMARY_BLOCKED", "SECONDARY_BLOCKED", "GHOST", "LINK_TEXT", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionComponentButtonType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionComponentButtonType[] $VALUES;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int styleAttr;
    private final String type;
    public static final AcquisitionComponentButtonType PRIMARY = new AcquisitionComponentButtonType("PRIMARY", 0, "primary", R.attr.ColorUtils);
    public static final AcquisitionComponentButtonType SECONDARY = new AcquisitionComponentButtonType("SECONDARY", 1, "secondary", R.attr.ToggleMessage);
    public static final AcquisitionComponentButtonType PRIMARY_BLOCKED = new AcquisitionComponentButtonType("PRIMARY_BLOCKED", 2, "primaryBlocked", R.attr.FlutterError);
    public static final AcquisitionComponentButtonType SECONDARY_BLOCKED = new AcquisitionComponentButtonType("SECONDARY_BLOCKED", 3, "secondaryBlocked", R.attr.ColorUtilsCompanion);
    public static final AcquisitionComponentButtonType GHOST = new AcquisitionComponentButtonType("GHOST", 4, "ghost", R.attr.IsEnabledMessage);
    public static final AcquisitionComponentButtonType LINK_TEXT = new AcquisitionComponentButtonType("LINK_TEXT", 5, "linkText", R.attr.IsEnabledMessageCompanion);
    public static final AcquisitionComponentButtonType UNKNOWN = new AcquisitionComponentButtonType("UNKNOWN", 6, "", R.style.ICustomTabsServiceStubProxy);

    private AcquisitionComponentButtonType(String str, int i, String str2, int i2) {
        this.type = str2;
        this.styleAttr = i2;
    }

    static {
        AcquisitionComponentButtonType[] acquisitionComponentButtonTypeArr$values = $values();
        $VALUES = acquisitionComponentButtonTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionComponentButtonTypeArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentButtonType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentButtonType;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentButtonType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static AcquisitionComponentButtonType IsEnabledMessageCompanion(String p0) {
            AcquisitionComponentButtonType acquisitionComponentButtonType;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 101;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionComponentButtonType[] acquisitionComponentButtonTypeArrValues = AcquisitionComponentButtonType.values();
            int length = acquisitionComponentButtonTypeArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    acquisitionComponentButtonType = null;
                    break;
                }
                int i5 = FlutterError + 9;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    acquisitionComponentButtonType = acquisitionComponentButtonTypeArrValues[i4];
                    int i6 = 99 / 0;
                    if (Intrinsics.areEqual(acquisitionComponentButtonType.getType(), p0)) {
                        break;
                    }
                    i4++;
                    int i7 = FlutterError + 101;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                } else {
                    acquisitionComponentButtonType = acquisitionComponentButtonTypeArrValues[i4];
                    if (Intrinsics.areEqual(acquisitionComponentButtonType.getType(), p0)) {
                        break;
                    }
                    i4++;
                    int i72 = FlutterError + 101;
                    IsEnabledMessageCompanion = i72 % 128;
                    int i82 = i72 % 2;
                }
            }
            return acquisitionComponentButtonType == null ? AcquisitionComponentButtonType.UNKNOWN : acquisitionComponentButtonType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionComponentButtonType valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionComponentButtonType acquisitionComponentButtonType = (AcquisitionComponentButtonType) Enum.valueOf(AcquisitionComponentButtonType.class, str);
        int i3 = ColorUtilsCompanion + 97;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 88 / 0;
        }
        return acquisitionComponentButtonType;
    }

    public static AcquisitionComponentButtonType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentButtonType[] acquisitionComponentButtonTypeArr = (AcquisitionComponentButtonType[]) $VALUES.clone();
        int i4 = FlutterError + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionComponentButtonTypeArr;
        }
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getStyleAttr() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.styleAttr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<AcquisitionComponentButtonType> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionComponentButtonType> enumEntries = $ENTRIES;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ AcquisitionComponentButtonType[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentButtonType[] acquisitionComponentButtonTypeArr = {PRIMARY, SECONDARY, PRIMARY_BLOCKED, SECONDARY_BLOCKED, GHOST, LINK_TEXT, UNKNOWN};
        int i5 = i2 + 27;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 0 / 0;
        }
        return acquisitionComponentButtonTypeArr;
    }
}
