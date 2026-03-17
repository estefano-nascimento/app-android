package br.com.xpinc.acquisition.components.titlevalue.model;

import br.com.xpinc.acquisition.components.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016"}, d2 = {"Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO;", "", "", "id", "", "theme", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getTheme", "()I", "Companion", "HEADER", "NEGATIVE", "BOLD", "COLORED_SUCCESS", "ALTERNATIVE", "COLORED_WARNING", "COLORED_ERROR", "DEFAULT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionTitleValueStyleVO {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionTitleValueStyleVO[] $VALUES;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String id;
    private final int theme;
    public static final AcquisitionTitleValueStyleVO HEADER = new AcquisitionTitleValueStyleVO("HEADER", 0, "titleValueHeader", R.style.ICustomTabsCallbackStub);
    public static final AcquisitionTitleValueStyleVO NEGATIVE = new AcquisitionTitleValueStyleVO("NEGATIVE", 1, "titleValueNegative", R.style.ICustomTabsServiceDefault);
    public static final AcquisitionTitleValueStyleVO BOLD = new AcquisitionTitleValueStyleVO("BOLD", 2, "titleValueBold", R.style._CREATION);
    public static final AcquisitionTitleValueStyleVO COLORED_SUCCESS = new AcquisitionTitleValueStyleVO("COLORED_SUCCESS", 3, "titleValueSuccess", R.style.ICustomTabsCallbackStubProxy);
    public static final AcquisitionTitleValueStyleVO ALTERNATIVE = new AcquisitionTitleValueStyleVO("ALTERNATIVE", 4, "titleValueInformationAlternative", R.style.CoroutineDebuggingKt);
    public static final AcquisitionTitleValueStyleVO COLORED_WARNING = new AcquisitionTitleValueStyleVO("COLORED_WARNING", 5, "titleValueWarning", R.style.ICustomTabsService);
    public static final AcquisitionTitleValueStyleVO COLORED_ERROR = new AcquisitionTitleValueStyleVO("COLORED_ERROR", 6, "titleValueError", R.style._BOUNDARY);
    public static final AcquisitionTitleValueStyleVO DEFAULT = new AcquisitionTitleValueStyleVO("DEFAULT", 7, "titleValueInformation", R.style.ICustomTabsCallback_Parcel);

    private AcquisitionTitleValueStyleVO(String str, int i, String str2, int i2) {
        this.id = str2;
        this.theme = i2;
    }

    static {
        AcquisitionTitleValueStyleVO[] acquisitionTitleValueStyleVOArr$values = $values();
        $VALUES = acquisitionTitleValueStyleVOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionTitleValueStyleVOArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 57;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 80 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueStyleVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static AcquisitionTitleValueStyleVO ColorUtilsCompanion(String p0) {
            AcquisitionTitleValueStyleVO acquisitionTitleValueStyleVO;
            int i = 2 % 2;
            AcquisitionTitleValueStyleVO[] acquisitionTitleValueStyleVOArrValues = AcquisitionTitleValueStyleVO.values();
            int length = acquisitionTitleValueStyleVOArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    acquisitionTitleValueStyleVO = null;
                    break;
                }
                int i3 = IsEnabledMessage + 59;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                acquisitionTitleValueStyleVO = acquisitionTitleValueStyleVOArrValues[i2];
                if (!(!Intrinsics.areEqual(acquisitionTitleValueStyleVO.getId(), p0))) {
                    int i5 = IsEnabledMessage + 5;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    break;
                }
                i2++;
            }
            if (acquisitionTitleValueStyleVO != null) {
                return acquisitionTitleValueStyleVO;
            }
            int i7 = FlutterError + 7;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return AcquisitionTitleValueStyleVO.DEFAULT;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionTitleValueStyleVO valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionTitleValueStyleVO acquisitionTitleValueStyleVO = (AcquisitionTitleValueStyleVO) Enum.valueOf(AcquisitionTitleValueStyleVO.class, str);
        int i3 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionTitleValueStyleVO;
    }

    public static AcquisitionTitleValueStyleVO[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionTitleValueStyleVO[] acquisitionTitleValueStyleVOArr = (AcquisitionTitleValueStyleVO[]) $VALUES.clone();
        int i3 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionTitleValueStyleVOArr;
    }

    public final int getTheme() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.theme;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        throw null;
    }

    public static EnumEntries<AcquisitionTitleValueStyleVO> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionTitleValueStyleVO> enumEntries = $ENTRIES;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ AcquisitionTitleValueStyleVO[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionTitleValueStyleVO[] acquisitionTitleValueStyleVOArr = {HEADER, NEGATIVE, BOLD, COLORED_SUCCESS, ALTERNATIVE, COLORED_WARNING, COLORED_ERROR, DEFAULT};
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionTitleValueStyleVOArr;
    }
}
