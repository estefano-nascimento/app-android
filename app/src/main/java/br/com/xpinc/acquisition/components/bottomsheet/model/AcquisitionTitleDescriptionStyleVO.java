package br.com.xpinc.acquisition.components.bottomsheet.model;

import br.com.xpinc.acquisition.components.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionStyleVO;", "", "", "id", "", "theme", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getTheme", "()I", "Companion", "HEADER", "BOLD", "DEFAULT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionTitleDescriptionStyleVO {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionTitleDescriptionStyleVO[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String id;
    private final int theme;
    public static final AcquisitionTitleDescriptionStyleVO HEADER = new AcquisitionTitleDescriptionStyleVO("HEADER", 0, "titleDescriptionHeader", R.style.ICustomTabsCallback);
    public static final AcquisitionTitleDescriptionStyleVO BOLD = new AcquisitionTitleDescriptionStyleVO("BOLD", 1, "titleDescriptionBold", R.style.WakelockPlusApiCompanionExternalSyntheticLambda0);
    public static final AcquisitionTitleDescriptionStyleVO DEFAULT = new AcquisitionTitleDescriptionStyleVO("DEFAULT", 2, "titleDescription", R.style.ArtificialStackFrames);

    private AcquisitionTitleDescriptionStyleVO(String str, int i, String str2, int i2) {
        this.id = str2;
        this.theme = i2;
    }

    static {
        AcquisitionTitleDescriptionStyleVO[] acquisitionTitleDescriptionStyleVOArr$values = $values();
        $VALUES = acquisitionTitleDescriptionStyleVOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionTitleDescriptionStyleVOArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 21;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionStyleVO$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionStyleVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionStyleVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static AcquisitionTitleDescriptionStyleVO IsEnabledMessageCompanion(String p0) {
            AcquisitionTitleDescriptionStyleVO acquisitionTitleDescriptionStyleVO;
            int i = 2 % 2;
            AcquisitionTitleDescriptionStyleVO[] acquisitionTitleDescriptionStyleVOArrValues = AcquisitionTitleDescriptionStyleVO.values();
            int length = acquisitionTitleDescriptionStyleVOArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    acquisitionTitleDescriptionStyleVO = null;
                    break;
                }
                acquisitionTitleDescriptionStyleVO = acquisitionTitleDescriptionStyleVOArrValues[i2];
                if (Intrinsics.areEqual(acquisitionTitleDescriptionStyleVO.getId(), p0)) {
                    break;
                }
                i2++;
            }
            if (acquisitionTitleDescriptionStyleVO != null) {
                return acquisitionTitleDescriptionStyleVO;
            }
            int i3 = IsEnabledMessageCompanion + 77;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                AcquisitionTitleDescriptionStyleVO acquisitionTitleDescriptionStyleVO2 = AcquisitionTitleDescriptionStyleVO.DEFAULT;
                throw null;
            }
            AcquisitionTitleDescriptionStyleVO acquisitionTitleDescriptionStyleVO3 = AcquisitionTitleDescriptionStyleVO.DEFAULT;
            int i4 = IsEnabledMessageCompanion + 19;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionTitleDescriptionStyleVO3;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionTitleDescriptionStyleVO valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionTitleDescriptionStyleVO acquisitionTitleDescriptionStyleVO = (AcquisitionTitleDescriptionStyleVO) Enum.valueOf(AcquisitionTitleDescriptionStyleVO.class, str);
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionTitleDescriptionStyleVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AcquisitionTitleDescriptionStyleVO[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (AcquisitionTitleDescriptionStyleVO[]) $VALUES.clone();
        }
        throw null;
    }

    public final int getTheme() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.theme;
        int i6 = i2 + 13;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<AcquisitionTitleDescriptionStyleVO> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        EnumEntries<AcquisitionTitleDescriptionStyleVO> enumEntries = $ENTRIES;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionTitleDescriptionStyleVO[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionTitleDescriptionStyleVO[] acquisitionTitleDescriptionStyleVOArr = {HEADER, BOLD, DEFAULT};
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionTitleDescriptionStyleVOArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
