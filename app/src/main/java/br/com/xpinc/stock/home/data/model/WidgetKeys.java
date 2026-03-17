package br.com.xpinc.stock.home.data.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013"}, d2 = {"Lbr/com/xpinc/stock/home/data/model/WidgetKeys;", "", "", Constants.KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "Companion", "QUICK_ACCESS", "AUTOMATED_WALLETS", "PRODUCTS", "SERVICES", "SELECTED_CONTENT", "ADVISOR", "FOOTER_LINKS", "CONTENT", "INVESTMENT", "SIMPLE_BANNER"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WidgetKeys {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WidgetKeys[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String key;
    public static final WidgetKeys QUICK_ACCESS = new WidgetKeys("QUICK_ACCESS", 0, "QUICK_ACCESS");
    public static final WidgetKeys AUTOMATED_WALLETS = new WidgetKeys("AUTOMATED_WALLETS", 1, "AUTOMATED_WALLETS");
    public static final WidgetKeys PRODUCTS = new WidgetKeys("PRODUCTS", 2, "PRODUCTS");
    public static final WidgetKeys SERVICES = new WidgetKeys("SERVICES", 3, "SERVICES");
    public static final WidgetKeys SELECTED_CONTENT = new WidgetKeys("SELECTED_CONTENT", 4, "SELECTED_CONTENT");
    public static final WidgetKeys ADVISOR = new WidgetKeys("ADVISOR", 5, "ADVISOR");
    public static final WidgetKeys FOOTER_LINKS = new WidgetKeys("FOOTER_LINKS", 6, "FEEDBACKS");
    public static final WidgetKeys CONTENT = new WidgetKeys("CONTENT", 7, "CONTENT");
    public static final WidgetKeys INVESTMENT = new WidgetKeys("INVESTMENT", 8, "INVEST");
    public static final WidgetKeys SIMPLE_BANNER = new WidgetKeys("SIMPLE_BANNER", 9, "SIMPLE_BANNER");

    private WidgetKeys(String str, int i, String str2) {
        this.key = str2;
    }

    static {
        WidgetKeys[] widgetKeysArr$values = $values();
        $VALUES = widgetKeysArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(widgetKeysArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessage + 97;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/data/model/WidgetKeys$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/home/data/model/WidgetKeys;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/stock/home/data/model/WidgetKeys;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static WidgetKeys ColorUtilsCompanion(String p0) {
            WidgetKeys widgetKeys;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            WidgetKeys[] widgetKeysArrValues = WidgetKeys.values();
            int length = widgetKeysArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    widgetKeys = null;
                    break;
                }
                int i3 = IsEnabledMessage + 9;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                widgetKeys = widgetKeysArrValues[i2];
                if (!(!StringsKt.equals(widgetKeys.getKey(), p0, true))) {
                    break;
                }
                i2++;
                int i5 = FlutterError + 27;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
            int i7 = IsEnabledMessage + 81;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return widgetKeys;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static WidgetKeys valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (WidgetKeys) Enum.valueOf(WidgetKeys.class, str);
        }
        int i3 = 79 / 0;
        return (WidgetKeys) Enum.valueOf(WidgetKeys.class, str);
    }

    public static WidgetKeys[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WidgetKeys[] widgetKeysArr = (WidgetKeys[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return widgetKeysArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getKey() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.key;
            int i4 = 32 / 0;
        } else {
            str = this.key;
        }
        int i5 = i3 + 99;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<WidgetKeys> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<WidgetKeys> enumEntries = $ENTRIES;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ WidgetKeys[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        WidgetKeys[] widgetKeysArr = {QUICK_ACCESS, AUTOMATED_WALLETS, PRODUCTS, SERVICES, SELECTED_CONTENT, ADVISOR, FOOTER_LINKS, CONTENT, INVESTMENT, SIMPLE_BANNER};
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return widgetKeysArr;
    }
}
