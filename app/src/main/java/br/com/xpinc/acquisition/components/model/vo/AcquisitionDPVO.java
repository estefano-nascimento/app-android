package br.com.xpinc.acquisition.components.model.vo;

import br.com.xpinc.acquisition.components.R;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDPVO;", "", "", "height", ContentDisposition.Parameters.Size, "<init>", "(Ljava/lang/String;III)V", "I", "getHeight", "()I", "getSize", "Companion", "SIXTY_FOUR", "FIFTY_SIX", "FORTY_EIGHT", "FORTY", "THIRTY_TWO", "TWENTY_FOUR", "SIXTEEN", "EIGHT", "FOUR", "ONE", "ZERO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionDPVO {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionDPVO[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final int height;
    private final int size;
    public static final AcquisitionDPVO SIXTY_FOUR = new AcquisitionDPVO("SIXTY_FOUR", 0, 64, R.dimen.ArtificialStackFrames);
    public static final AcquisitionDPVO FIFTY_SIX = new AcquisitionDPVO("FIFTY_SIX", 1, 56, R.dimen.WakelockPlusApiCompanionExternalSyntheticLambda0);
    public static final AcquisitionDPVO FORTY_EIGHT = new AcquisitionDPVO("FORTY_EIGHT", 2, 48, R.dimen.WakelockPlusApi);
    public static final AcquisitionDPVO FORTY = new AcquisitionDPVO("FORTY", 3, 40, R.dimen.ToggleMessageCompanion);
    public static final AcquisitionDPVO THIRTY_TWO = new AcquisitionDPVO("THIRTY_TWO", 4, 32, R.dimen.ToggleMessage);
    public static final AcquisitionDPVO TWENTY_FOUR = new AcquisitionDPVO("TWENTY_FOUR", 5, 24, R.dimen.WakelockPlusApiCompanion);
    public static final AcquisitionDPVO SIXTEEN = new AcquisitionDPVO("SIXTEEN", 6, 16, R.dimen.Messages_gKt);
    public static final AcquisitionDPVO EIGHT = new AcquisitionDPVO("EIGHT", 7, 8, R.dimen.WakelockPlusApiCompanionExternalSyntheticLambda1);
    public static final AcquisitionDPVO FOUR = new AcquisitionDPVO("FOUR", 8, 4, R.dimen.WakelockPlusApiCompanioncodec2);
    public static final AcquisitionDPVO ONE = new AcquisitionDPVO("ONE", 9, 1, R.dimen.IsEnabledMessageCompanion);
    public static final AcquisitionDPVO ZERO = new AcquisitionDPVO("ZERO", 10, 0, R.dimen.ICustomTabsCallbackDefault);

    private AcquisitionDPVO(String str, int i, int i2, int i3) {
        this.height = i2;
        this.size = i3;
    }

    static {
        AcquisitionDPVO[] acquisitionDPVOArr$values = $values();
        $VALUES = acquisitionDPVOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionDPVOArr$values);
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDPVO$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDPVO;", "ColorUtilsCompanion", "(Ljava/lang/Integer;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDPVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static AcquisitionDPVO ColorUtilsCompanion(Integer p0) {
            AcquisitionDPVO acquisitionDPVO;
            int i = 2 % 2;
            AcquisitionDPVO[] acquisitionDPVOArrValues = AcquisitionDPVO.values();
            int length = acquisitionDPVOArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    acquisitionDPVO = null;
                    break;
                }
                acquisitionDPVO = acquisitionDPVOArrValues[i2];
                int height = acquisitionDPVO.getHeight();
                if (p0 != null && height == p0.intValue()) {
                    break;
                }
                i2++;
            }
            if (acquisitionDPVO == null) {
                int i3 = IsEnabledMessage + 53;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    AcquisitionDPVO acquisitionDPVO2 = AcquisitionDPVO.SIXTEEN;
                    throw null;
                }
                acquisitionDPVO = AcquisitionDPVO.SIXTEEN;
                int i4 = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 / 3;
                }
            }
            return acquisitionDPVO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionDPVO valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionDPVO acquisitionDPVO = (AcquisitionDPVO) Enum.valueOf(AcquisitionDPVO.class, str);
        int i4 = IsEnabledMessage + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionDPVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AcquisitionDPVO[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionDPVO[] acquisitionDPVOArr = (AcquisitionDPVO[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionDPVOArr;
    }

    public final int getSize() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 103;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0) {
            i = this.size;
            int i5 = 91 / 0;
        } else {
            i = this.size;
        }
        int i6 = i4 + 77;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 99 / 0;
        }
        return i;
    }

    public final int getHeight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.height;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<AcquisitionDPVO> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<AcquisitionDPVO> enumEntries = $ENTRIES;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionDPVO[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionDPVO[] acquisitionDPVOArr = {SIXTY_FOUR, FIFTY_SIX, FORTY_EIGHT, FORTY, THIRTY_TWO, TWENTY_FOUR, SIXTEEN, EIGHT, FOUR, ONE, ZERO};
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionDPVOArr;
    }
}
