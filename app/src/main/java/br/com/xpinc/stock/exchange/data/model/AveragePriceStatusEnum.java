package br.com.xpinc.stock.exchange.data.model;

import br.com.xpinc.stock.exchange.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "getDescription", "()I", "I", "getCode", "PROCESSED", "UNDEFINED", "PROCESSING"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AveragePriceStatusEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AveragePriceStatusEnum[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final int code;
    public static final AveragePriceStatusEnum PROCESSED = new AveragePriceStatusEnum("PROCESSED", 0, 1);
    public static final AveragePriceStatusEnum UNDEFINED = new AveragePriceStatusEnum("UNDEFINED", 1, 2);
    public static final AveragePriceStatusEnum PROCESSING = new AveragePriceStatusEnum("PROCESSING", 2, 3);

    private AveragePriceStatusEnum(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        AveragePriceStatusEnum[] averagePriceStatusEnumArr$values = $values();
        $VALUES = averagePriceStatusEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(averagePriceStatusEnumArr$values);
        int i = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final int getDescription() {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return R.string.ColorUtils;
        }
        if (i2 == 2) {
            return R.string.FlutterError;
        }
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = ColorUtils + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = R.string.IsEnabledMessageCompanion;
        int i6 = FlutterError + 9;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static AveragePriceStatusEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AveragePriceStatusEnum averagePriceStatusEnum = (AveragePriceStatusEnum) Enum.valueOf(AveragePriceStatusEnum.class, str);
        int i4 = FlutterError + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return averagePriceStatusEnum;
    }

    public static AveragePriceStatusEnum[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AveragePriceStatusEnum[] averagePriceStatusEnumArr = (AveragePriceStatusEnum[]) $VALUES.clone();
        int i4 = FlutterError + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return averagePriceStatusEnumArr;
        }
        throw null;
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.code;
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        static {
            int[] iArr = new int[AveragePriceStatusEnum.values().length];
            try {
                iArr[AveragePriceStatusEnum.PROCESSED.ordinal()] = 1;
                int i = ColorUtils + 103;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AveragePriceStatusEnum.UNDEFINED.ordinal()] = 2;
                int i3 = ColorUtils + 117;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 4 % 4;
                } else {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AveragePriceStatusEnum.PROCESSING.ordinal()] = 3;
                int i6 = ColorUtilsCompanion + 3;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                int i8 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<AveragePriceStatusEnum> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        EnumEntries<AveragePriceStatusEnum> enumEntries = $ENTRIES;
        int i4 = i3 + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return enumEntries;
        }
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ AveragePriceStatusEnum[] $values() {
        AveragePriceStatusEnum[] averagePriceStatusEnumArr;
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            averagePriceStatusEnumArr = new AveragePriceStatusEnum[5];
            averagePriceStatusEnumArr[1] = PROCESSED;
            averagePriceStatusEnumArr[1] = UNDEFINED;
            averagePriceStatusEnumArr[4] = PROCESSING;
        } else {
            averagePriceStatusEnumArr = new AveragePriceStatusEnum[]{PROCESSED, UNDEFINED, PROCESSING};
        }
        int i4 = i3 + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return averagePriceStatusEnumArr;
    }
}
