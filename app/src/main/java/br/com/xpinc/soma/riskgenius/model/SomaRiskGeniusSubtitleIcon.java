package br.com.xpinc.soma.riskgenius.model;

import br.com.xpinc.soma.riskgenius.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusSubtitleIcon;", "", "", "icon", "<init>", "(Ljava/lang/String;II)V", "I", "getIcon", "()I", "Companion", "POINT", "DASH", "LINE", "RECOMMENDED"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaRiskGeniusSubtitleIcon {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SomaRiskGeniusSubtitleIcon[] $VALUES;
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final int icon;
    public static final SomaRiskGeniusSubtitleIcon POINT = new SomaRiskGeniusSubtitleIcon("POINT", 0, R.drawable.FlutterError);
    public static final SomaRiskGeniusSubtitleIcon DASH = new SomaRiskGeniusSubtitleIcon("DASH", 1, R.drawable.ColorUtilsCompanion);
    public static final SomaRiskGeniusSubtitleIcon LINE = new SomaRiskGeniusSubtitleIcon("LINE", 2, R.drawable.IsEnabledMessage);
    public static final SomaRiskGeniusSubtitleIcon RECOMMENDED = new SomaRiskGeniusSubtitleIcon("RECOMMENDED", 3, R.drawable.IsEnabledMessageCompanion);

    private SomaRiskGeniusSubtitleIcon(String str, int i, int i2) {
        this.icon = i2;
    }

    static {
        SomaRiskGeniusSubtitleIcon[] somaRiskGeniusSubtitleIconArr$values = $values();
        $VALUES = somaRiskGeniusSubtitleIconArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(somaRiskGeniusSubtitleIconArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessageCompanion + 31;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusSubtitleIcon$Companion;", "", "<init>", "()V", "", "p0", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/Integer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static Integer IsEnabledMessageCompanion(String p0) {
            SomaRiskGeniusSubtitleIcon somaRiskGeniusSubtitleIcon;
            int i = 2 % 2;
            SomaRiskGeniusSubtitleIcon[] somaRiskGeniusSubtitleIconArrValues = SomaRiskGeniusSubtitleIcon.values();
            int length = somaRiskGeniusSubtitleIconArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    somaRiskGeniusSubtitleIcon = null;
                    break;
                }
                int i3 = ColorUtils + 49;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    somaRiskGeniusSubtitleIcon = somaRiskGeniusSubtitleIconArrValues[i2];
                    if (StringsKt.equals(somaRiskGeniusSubtitleIcon.name(), p0, true)) {
                        break;
                    }
                    i2++;
                    int i4 = FlutterError + 25;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                } else {
                    somaRiskGeniusSubtitleIcon = somaRiskGeniusSubtitleIconArrValues[i2];
                    if (StringsKt.equals(somaRiskGeniusSubtitleIcon.name(), p0, true)) {
                        break;
                    }
                    i2++;
                    int i42 = FlutterError + 25;
                    ColorUtils = i42 % 128;
                    int i52 = i42 % 2;
                }
            }
            if (somaRiskGeniusSubtitleIcon != null) {
                return Integer.valueOf(somaRiskGeniusSubtitleIcon.getIcon());
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SomaRiskGeniusSubtitleIcon valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (SomaRiskGeniusSubtitleIcon) Enum.valueOf(SomaRiskGeniusSubtitleIcon.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SomaRiskGeniusSubtitleIcon[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (SomaRiskGeniusSubtitleIcon[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.icon;
        int i6 = i2 + 55;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 79 / 0;
        }
        return i5;
    }

    public static EnumEntries<SomaRiskGeniusSubtitleIcon> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<SomaRiskGeniusSubtitleIcon> enumEntries = $ENTRIES;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ SomaRiskGeniusSubtitleIcon[] $values() {
        SomaRiskGeniusSubtitleIcon[] somaRiskGeniusSubtitleIconArr;
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            somaRiskGeniusSubtitleIconArr = new SomaRiskGeniusSubtitleIcon[5];
            somaRiskGeniusSubtitleIconArr[1] = POINT;
            somaRiskGeniusSubtitleIconArr[1] = DASH;
            somaRiskGeniusSubtitleIconArr[5] = LINE;
            somaRiskGeniusSubtitleIconArr[3] = RECOMMENDED;
        } else {
            somaRiskGeniusSubtitleIconArr = new SomaRiskGeniusSubtitleIcon[]{POINT, DASH, LINE, RECOMMENDED};
        }
        int i4 = i3 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
        return somaRiskGeniusSubtitleIconArr;
    }
}
