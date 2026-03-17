package br.com.xpinc.acquisition.components.simpletitle.model;

import br.com.xpinc.acquisition.components.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO;", "", "", "id", "", "theme", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getTheme", "()I", "Companion", "HEADER", "SUBTITLE", "SUBTITLE_TRANSPARENT", "LIGHT_HEADER", "DESCRIPTION", "INFORMATION", "DEFAULT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionSimpleTitleStyleVO {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionSimpleTitleStyleVO[] $VALUES;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String id;
    private final int theme;
    public static final AcquisitionSimpleTitleStyleVO HEADER = new AcquisitionSimpleTitleStyleVO("HEADER", 0, "simpleTitleHeader", R.style.WakelockPlusApiCompanion);
    public static final AcquisitionSimpleTitleStyleVO SUBTITLE = new AcquisitionSimpleTitleStyleVO("SUBTITLE", 1, "simpleTitleSubtitle", R.style.WakelockPlusApiCompanioncodec2);
    public static final AcquisitionSimpleTitleStyleVO SUBTITLE_TRANSPARENT = new AcquisitionSimpleTitleStyleVO("SUBTITLE_TRANSPARENT", 2, "simpleTitleHeaderTransparent", R.style.WakelockPlusApiCodec);
    public static final AcquisitionSimpleTitleStyleVO LIGHT_HEADER = new AcquisitionSimpleTitleStyleVO("LIGHT_HEADER", 3, "simpleTitleLightHeader", R.style.WakelockPlusApiCompanionExternalSyntheticLambda1);
    public static final AcquisitionSimpleTitleStyleVO DESCRIPTION = new AcquisitionSimpleTitleStyleVO("DESCRIPTION", 4, "simpleTitleDescription", R.style.ToggleMessage);
    public static final AcquisitionSimpleTitleStyleVO INFORMATION = new AcquisitionSimpleTitleStyleVO("INFORMATION", 5, "simpleTitleInformation", R.style.Messages_gKt);
    public static final AcquisitionSimpleTitleStyleVO DEFAULT = new AcquisitionSimpleTitleStyleVO("DEFAULT", 6, "default", R.style.ToggleMessage);

    private AcquisitionSimpleTitleStyleVO(String str, int i, String str2, int i2) {
        this.id = str2;
        this.theme = i2;
    }

    static {
        AcquisitionSimpleTitleStyleVO[] acquisitionSimpleTitleStyleVOArr$values = $values();
        $VALUES = acquisitionSimpleTitleStyleVOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionSimpleTitleStyleVOArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static AcquisitionSimpleTitleStyleVO IsEnabledMessageCompanion(String p0) {
            AcquisitionSimpleTitleStyleVO acquisitionSimpleTitleStyleVO;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionSimpleTitleStyleVO[] acquisitionSimpleTitleStyleVOArrValues = AcquisitionSimpleTitleStyleVO.values();
            int length = acquisitionSimpleTitleStyleVOArrValues.length;
            int i4 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    acquisitionSimpleTitleStyleVO = null;
                    break;
                }
                int i7 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                acquisitionSimpleTitleStyleVO = acquisitionSimpleTitleStyleVOArrValues[i6];
                if (Intrinsics.areEqual(acquisitionSimpleTitleStyleVO.getId(), p0)) {
                    break;
                }
                i6++;
            }
            if (acquisitionSimpleTitleStyleVO != null) {
                return acquisitionSimpleTitleStyleVO;
            }
            AcquisitionSimpleTitleStyleVO acquisitionSimpleTitleStyleVO2 = AcquisitionSimpleTitleStyleVO.DEFAULT;
            int i9 = IsEnabledMessage + 3;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return acquisitionSimpleTitleStyleVO2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionSimpleTitleStyleVO valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (AcquisitionSimpleTitleStyleVO) Enum.valueOf(AcquisitionSimpleTitleStyleVO.class, str);
        }
        throw null;
    }

    public static AcquisitionSimpleTitleStyleVO[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionSimpleTitleStyleVO[] acquisitionSimpleTitleStyleVOArr = (AcquisitionSimpleTitleStyleVO[]) $VALUES.clone();
        int i4 = FlutterError + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionSimpleTitleStyleVOArr;
    }

    public final int getTheme() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.theme;
        int i6 = i2 + 5;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return str;
    }

    public static EnumEntries<AcquisitionSimpleTitleStyleVO> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ AcquisitionSimpleTitleStyleVO[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionSimpleTitleStyleVO[] acquisitionSimpleTitleStyleVOArr = {HEADER, SUBTITLE, SUBTITLE_TRANSPARENT, LIGHT_HEADER, DESCRIPTION, INFORMATION, DEFAULT};
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 29 / 0;
        }
        return acquisitionSimpleTitleStyleVOArr;
    }
}
