package br.com.xpinc.acquisition.components.model.types;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentAlignmentType;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "LEFT", "RIGHT", "CENTER", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionComponentAlignmentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionComponentAlignmentType[] $VALUES;
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String type;
    public static final AcquisitionComponentAlignmentType LEFT = new AcquisitionComponentAlignmentType("LEFT", 0, TtmlNode.LEFT);
    public static final AcquisitionComponentAlignmentType RIGHT = new AcquisitionComponentAlignmentType("RIGHT", 1, TtmlNode.RIGHT);
    public static final AcquisitionComponentAlignmentType CENTER = new AcquisitionComponentAlignmentType("CENTER", 2, TtmlNode.CENTER);
    public static final AcquisitionComponentAlignmentType UNKNOWN = new AcquisitionComponentAlignmentType("UNKNOWN", 3, "");

    private AcquisitionComponentAlignmentType(String str, int i, String str2) {
        this.type = str2;
    }

    static {
        AcquisitionComponentAlignmentType[] acquisitionComponentAlignmentTypeArr$values = $values();
        $VALUES = acquisitionComponentAlignmentTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionComponentAlignmentTypeArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 81;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentAlignmentType$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionComponentAlignmentType valueOf(String str) {
        AcquisitionComponentAlignmentType acquisitionComponentAlignmentType;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            acquisitionComponentAlignmentType = (AcquisitionComponentAlignmentType) Enum.valueOf(AcquisitionComponentAlignmentType.class, str);
            int i3 = 39 / 0;
        } else {
            acquisitionComponentAlignmentType = (AcquisitionComponentAlignmentType) Enum.valueOf(AcquisitionComponentAlignmentType.class, str);
        }
        int i4 = ColorUtils + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentAlignmentType;
    }

    public static AcquisitionComponentAlignmentType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (AcquisitionComponentAlignmentType[]) $VALUES.clone();
        }
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<AcquisitionComponentAlignmentType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionComponentAlignmentType> enumEntries = $ENTRIES;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionComponentAlignmentType[] $values() {
        AcquisitionComponentAlignmentType[] acquisitionComponentAlignmentTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            acquisitionComponentAlignmentTypeArr = new AcquisitionComponentAlignmentType[3];
            acquisitionComponentAlignmentTypeArr[1] = LEFT;
            acquisitionComponentAlignmentTypeArr[1] = RIGHT;
            acquisitionComponentAlignmentTypeArr[5] = CENTER;
            acquisitionComponentAlignmentTypeArr[5] = UNKNOWN;
        } else {
            acquisitionComponentAlignmentTypeArr = new AcquisitionComponentAlignmentType[]{LEFT, RIGHT, CENTER, UNKNOWN};
        }
        int i4 = i2 + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentAlignmentTypeArr;
    }
}
