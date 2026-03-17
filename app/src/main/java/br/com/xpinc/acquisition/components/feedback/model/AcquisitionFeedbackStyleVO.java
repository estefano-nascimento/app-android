package br.com.xpinc.acquisition.components.feedback.model;

import br.com.xpinc.acquisition.components.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackStyleVO;", "", "", "id", "", "theme", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getTheme", "()I", "Companion", "DEFAULT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFeedbackStyleVO {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionFeedbackStyleVO[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final AcquisitionFeedbackStyleVO DEFAULT = new AcquisitionFeedbackStyleVO("DEFAULT", 0, "default", R.style.IsEnabledMessageCompanion);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String id;
    private final int theme;

    private AcquisitionFeedbackStyleVO(String str, int i, String str2, int i2) {
        this.id = str2;
        this.theme = i2;
    }

    static {
        AcquisitionFeedbackStyleVO[] acquisitionFeedbackStyleVOArr$values = $values();
        $VALUES = acquisitionFeedbackStyleVOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionFeedbackStyleVOArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtils + 5;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackStyleVO$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackStyleVO;", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackStyleVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static AcquisitionFeedbackStyleVO FlutterError(String p0) {
            AcquisitionFeedbackStyleVO acquisitionFeedbackStyleVO;
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionFeedbackStyleVO[] acquisitionFeedbackStyleVOArrValues = AcquisitionFeedbackStyleVO.values();
            int length = acquisitionFeedbackStyleVOArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    acquisitionFeedbackStyleVO = null;
                    break;
                }
                acquisitionFeedbackStyleVO = acquisitionFeedbackStyleVOArrValues[i4];
                if (Intrinsics.areEqual(acquisitionFeedbackStyleVO.getId(), p0)) {
                    break;
                }
                i4++;
            }
            if (acquisitionFeedbackStyleVO != null) {
                return acquisitionFeedbackStyleVO;
            }
            int i5 = ColorUtils + 87;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return AcquisitionFeedbackStyleVO.DEFAULT;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionFeedbackStyleVO valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFeedbackStyleVO acquisitionFeedbackStyleVO = (AcquisitionFeedbackStyleVO) Enum.valueOf(AcquisitionFeedbackStyleVO.class, str);
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionFeedbackStyleVO;
        }
        throw null;
    }

    public static AcquisitionFeedbackStyleVO[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFeedbackStyleVO[] acquisitionFeedbackStyleVOArr = (AcquisitionFeedbackStyleVO[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFeedbackStyleVOArr;
    }

    public final int getTheme() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.theme;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
        return str;
    }

    public static EnumEntries<AcquisitionFeedbackStyleVO> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionFeedbackStyleVO> enumEntries = $ENTRIES;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionFeedbackStyleVO[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionFeedbackStyleVO[] acquisitionFeedbackStyleVOArr = {DEFAULT};
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionFeedbackStyleVOArr;
    }
}
