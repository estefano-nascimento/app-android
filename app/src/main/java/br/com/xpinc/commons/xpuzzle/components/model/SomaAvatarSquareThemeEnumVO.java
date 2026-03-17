package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.commons.xpuzzle.components.R;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareThemeEnumVO;", "", "<init>", "(Ljava/lang/String;I)V", "", "getTheme", "()I", "SMALL", "MEDIUM", "LARGE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAvatarSquareThemeEnumVO {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SomaAvatarSquareThemeEnumVO[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;

    @JsonProperty("SMALL")
    public static final SomaAvatarSquareThemeEnumVO SMALL = new SomaAvatarSquareThemeEnumVO("SMALL", 0);

    @JsonProperty("MEDIUM")
    public static final SomaAvatarSquareThemeEnumVO MEDIUM = new SomaAvatarSquareThemeEnumVO("MEDIUM", 1);

    @JsonProperty("LARGE")
    public static final SomaAvatarSquareThemeEnumVO LARGE = new SomaAvatarSquareThemeEnumVO("LARGE", 2);

    private SomaAvatarSquareThemeEnumVO(String str, int i) {
    }

    static {
        SomaAvatarSquareThemeEnumVO[] somaAvatarSquareThemeEnumVOArr$values = $values();
        $VALUES = somaAvatarSquareThemeEnumVOArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(somaAvatarSquareThemeEnumVOArr$values);
        int i = IsEnabledMessage + 115;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public final int getTheme() {
        int i;
        int i2 = 2 % 2;
        int i3 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i3 == 1 || i3 == 2) {
            i = R.style.ColorUtilsCompanion;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = FlutterError + 123;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = R.style.IsEnabledMessageCompanion;
                throw null;
            }
            i = R.style.IsEnabledMessageCompanion;
        }
        int i6 = ColorUtils + 121;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public static SomaAvatarSquareThemeEnumVO valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        SomaAvatarSquareThemeEnumVO somaAvatarSquareThemeEnumVO = (SomaAvatarSquareThemeEnumVO) Enum.valueOf(SomaAvatarSquareThemeEnumVO.class, str);
        int i3 = FlutterError + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return somaAvatarSquareThemeEnumVO;
    }

    public static SomaAvatarSquareThemeEnumVO[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaAvatarSquareThemeEnumVO[] somaAvatarSquareThemeEnumVOArr = (SomaAvatarSquareThemeEnumVO[]) $VALUES.clone();
        int i4 = ColorUtils + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return somaAvatarSquareThemeEnumVOArr;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[SomaAvatarSquareThemeEnumVO.values().length];
            try {
                iArr[SomaAvatarSquareThemeEnumVO.SMALL.ordinal()] = 1;
                int i = IsEnabledMessage + 47;
                ColorUtils = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaAvatarSquareThemeEnumVO.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SomaAvatarSquareThemeEnumVO.LARGE.ordinal()] = 3;
                int i3 = IsEnabledMessage + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<SomaAvatarSquareThemeEnumVO> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        EnumEntries<SomaAvatarSquareThemeEnumVO> enumEntries = $ENTRIES;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ SomaAvatarSquareThemeEnumVO[] $values() {
        SomaAvatarSquareThemeEnumVO[] somaAvatarSquareThemeEnumVOArr;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            somaAvatarSquareThemeEnumVOArr = new SomaAvatarSquareThemeEnumVO[5];
            somaAvatarSquareThemeEnumVOArr[1] = SMALL;
            somaAvatarSquareThemeEnumVOArr[1] = MEDIUM;
            somaAvatarSquareThemeEnumVOArr[3] = LARGE;
        } else {
            somaAvatarSquareThemeEnumVOArr = new SomaAvatarSquareThemeEnumVO[]{SMALL, MEDIUM, LARGE};
        }
        int i4 = i2 + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return somaAvatarSquareThemeEnumVOArr;
    }
}
