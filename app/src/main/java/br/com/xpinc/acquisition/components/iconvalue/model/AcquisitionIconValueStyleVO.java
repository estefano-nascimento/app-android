package br.com.xpinc.acquisition.components.iconvalue.model;

import br.com.xpinc.acquisition.components.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueStyleVO;", "", "", "id", "", "theme", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getTheme", "()I", "Companion", "SUCCESS", "WARNING", "ERROR", "DEFAULT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionIconValueStyleVO {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionIconValueStyleVO[] $VALUES;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String id;
    private final int theme;
    public static final AcquisitionIconValueStyleVO SUCCESS = new AcquisitionIconValueStyleVO("SUCCESS", 0, "iconValueSuccess", R.style.IsEnabledMessage);
    public static final AcquisitionIconValueStyleVO WARNING = new AcquisitionIconValueStyleVO("WARNING", 1, "iconValueWarning", R.style.WakelockPlusApi);
    public static final AcquisitionIconValueStyleVO ERROR = new AcquisitionIconValueStyleVO("ERROR", 2, "iconValueError", R.style.ColorUtilsCompanion);
    public static final AcquisitionIconValueStyleVO DEFAULT = new AcquisitionIconValueStyleVO("DEFAULT", 3, "iconValueSuccess", R.style.IsEnabledMessage);

    private AcquisitionIconValueStyleVO(String str, int i, String str2, int i2) {
        this.id = str2;
        this.theme = i2;
    }

    static {
        AcquisitionIconValueStyleVO[] acquisitionIconValueStyleVOArr$values = $values();
        $VALUES = acquisitionIconValueStyleVOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionIconValueStyleVOArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 83;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueStyleVO$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueStyleVO;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueStyleVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static AcquisitionIconValueStyleVO ColorUtilsCompanion(String p0) {
            AcquisitionIconValueStyleVO acquisitionIconValueStyleVO;
            int i = 2 % 2;
            int i2 = FlutterError + 73;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionIconValueStyleVO[] acquisitionIconValueStyleVOArrValues = AcquisitionIconValueStyleVO.values();
            int length = acquisitionIconValueStyleVOArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    acquisitionIconValueStyleVO = null;
                    break;
                }
                int i5 = IsEnabledMessage + 109;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                acquisitionIconValueStyleVO = acquisitionIconValueStyleVOArrValues[i4];
                if (!(!Intrinsics.areEqual(acquisitionIconValueStyleVO.getId(), p0))) {
                    break;
                }
                i4++;
            }
            if (acquisitionIconValueStyleVO != null) {
                return acquisitionIconValueStyleVO;
            }
            int i7 = IsEnabledMessage + 65;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return AcquisitionIconValueStyleVO.DEFAULT;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionIconValueStyleVO valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionIconValueStyleVO acquisitionIconValueStyleVO = (AcquisitionIconValueStyleVO) Enum.valueOf(AcquisitionIconValueStyleVO.class, str);
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionIconValueStyleVO;
        }
        throw null;
    }

    public static AcquisitionIconValueStyleVO[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionIconValueStyleVO[] acquisitionIconValueStyleVOArr = (AcquisitionIconValueStyleVO[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionIconValueStyleVOArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getTheme() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.theme;
        }
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<AcquisitionIconValueStyleVO> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ AcquisitionIconValueStyleVO[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionIconValueStyleVO[] acquisitionIconValueStyleVOArr = {SUCCESS, WARNING, ERROR, DEFAULT};
        int i5 = i3 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionIconValueStyleVOArr;
    }
}
