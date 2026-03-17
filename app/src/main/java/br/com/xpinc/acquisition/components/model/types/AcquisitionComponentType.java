package br.com.xpinc.acquisition.components.model.types;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentType;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Companion", "TITLE_VALUE", "ICON_VALUE", "SIMPLE_TITLE", "INPUT_QUANTITY", "INPUT_VALUE", "DIVIDER", "BUTTON", "STEP", "CHECKBOX", "CHECKBOX_TERM", "DIALOG", "DATE_PICKER", "FEEDBACK", "RADIO_BUTTON", "RISK_GENIUS_BOTTOM_SHEET", "RISK_GENIUS_SUMMARY", "ACTION_CELL", "WELCOME_INFO", "TITLE_VALUE_ICON", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionComponentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionComponentType[] $VALUES;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String id;
    public static final AcquisitionComponentType TITLE_VALUE = new AcquisitionComponentType("TITLE_VALUE", 0, "titleValue");
    public static final AcquisitionComponentType ICON_VALUE = new AcquisitionComponentType("ICON_VALUE", 1, "iconValue");
    public static final AcquisitionComponentType SIMPLE_TITLE = new AcquisitionComponentType("SIMPLE_TITLE", 2, "simpleTitle");
    public static final AcquisitionComponentType INPUT_QUANTITY = new AcquisitionComponentType("INPUT_QUANTITY", 3, "inputQuantity");
    public static final AcquisitionComponentType INPUT_VALUE = new AcquisitionComponentType("INPUT_VALUE", 4, "inputValue");
    public static final AcquisitionComponentType DIVIDER = new AcquisitionComponentType("DIVIDER", 5, "divider");
    public static final AcquisitionComponentType BUTTON = new AcquisitionComponentType("BUTTON", 6, "button");
    public static final AcquisitionComponentType STEP = new AcquisitionComponentType("STEP", 7, "step");
    public static final AcquisitionComponentType CHECKBOX = new AcquisitionComponentType("CHECKBOX", 8, "checkbox");
    public static final AcquisitionComponentType CHECKBOX_TERM = new AcquisitionComponentType("CHECKBOX_TERM", 9, "checkboxTerm");
    public static final AcquisitionComponentType DIALOG = new AcquisitionComponentType("DIALOG", 10, "dialog");
    public static final AcquisitionComponentType DATE_PICKER = new AcquisitionComponentType("DATE_PICKER", 11, "datePicker");
    public static final AcquisitionComponentType FEEDBACK = new AcquisitionComponentType("FEEDBACK", 12, "feedback");
    public static final AcquisitionComponentType RADIO_BUTTON = new AcquisitionComponentType("RADIO_BUTTON", 13, "radioButton");
    public static final AcquisitionComponentType RISK_GENIUS_BOTTOM_SHEET = new AcquisitionComponentType("RISK_GENIUS_BOTTOM_SHEET", 14, "riskGenius");
    public static final AcquisitionComponentType RISK_GENIUS_SUMMARY = new AcquisitionComponentType("RISK_GENIUS_SUMMARY", 15, "androidRiskGeniusWidget");
    public static final AcquisitionComponentType ACTION_CELL = new AcquisitionComponentType("ACTION_CELL", 16, "actionCell");
    public static final AcquisitionComponentType WELCOME_INFO = new AcquisitionComponentType("WELCOME_INFO", 17, "welcomeInfo");
    public static final AcquisitionComponentType TITLE_VALUE_ICON = new AcquisitionComponentType("TITLE_VALUE_ICON", 18, "titleValueIcon");
    public static final AcquisitionComponentType UNKNOWN = new AcquisitionComponentType("UNKNOWN", 19, "");

    private AcquisitionComponentType(String str, int i, String str2) {
        this.id = str2;
    }

    static {
        AcquisitionComponentType[] acquisitionComponentTypeArr$values = $values();
        $VALUES = acquisitionComponentTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionComponentTypeArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 121;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentType;", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static AcquisitionComponentType IsEnabledMessage(String p0) {
            AcquisitionComponentType acquisitionComponentType;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionComponentType[] acquisitionComponentTypeArrValues = AcquisitionComponentType.values();
            int length = acquisitionComponentTypeArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    acquisitionComponentType = null;
                    break;
                }
                acquisitionComponentType = acquisitionComponentTypeArrValues[i4];
                if (Intrinsics.areEqual(acquisitionComponentType.getId(), p0)) {
                    int i5 = IsEnabledMessage + 29;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 22 / 0;
                    }
                } else {
                    i4++;
                    int i7 = ColorUtilsCompanion + 25;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                }
            }
            if (acquisitionComponentType != null) {
                return acquisitionComponentType;
            }
            int i9 = IsEnabledMessage + 53;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return AcquisitionComponentType.UNKNOWN;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionComponentType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (AcquisitionComponentType) Enum.valueOf(AcquisitionComponentType.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AcquisitionComponentType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentType[] acquisitionComponentTypeArr = (AcquisitionComponentType[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return acquisitionComponentTypeArr;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<AcquisitionComponentType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionComponentType> enumEntries = $ENTRIES;
        int i5 = i2 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ AcquisitionComponentType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionComponentType[] acquisitionComponentTypeArr = {TITLE_VALUE, ICON_VALUE, SIMPLE_TITLE, INPUT_QUANTITY, INPUT_VALUE, DIVIDER, BUTTON, STEP, CHECKBOX, CHECKBOX_TERM, DIALOG, DATE_PICKER, FEEDBACK, RADIO_BUTTON, RISK_GENIUS_BOTTOM_SHEET, RISK_GENIUS_SUMMARY, ACTION_CELL, WELCOME_INFO, TITLE_VALUE_ICON, UNKNOWN};
        int i5 = i3 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionComponentTypeArr;
        }
        throw null;
    }
}
