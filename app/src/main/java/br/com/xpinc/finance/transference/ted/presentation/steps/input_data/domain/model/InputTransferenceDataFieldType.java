package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceDataFieldType;", "", "<init>", "(Ljava/lang/String;I)V", "BRANCH", "ACCOUNT_AND_DAC", "CORPORATE_NAME", "DOCUMENT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputTransferenceDataFieldType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InputTransferenceDataFieldType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final InputTransferenceDataFieldType BRANCH = new InputTransferenceDataFieldType("BRANCH", 0);
    public static final InputTransferenceDataFieldType ACCOUNT_AND_DAC = new InputTransferenceDataFieldType("ACCOUNT_AND_DAC", 1);
    public static final InputTransferenceDataFieldType CORPORATE_NAME = new InputTransferenceDataFieldType("CORPORATE_NAME", 2);
    public static final InputTransferenceDataFieldType DOCUMENT = new InputTransferenceDataFieldType("DOCUMENT", 3);

    private InputTransferenceDataFieldType(String str, int i) {
    }

    static {
        InputTransferenceDataFieldType[] inputTransferenceDataFieldTypeArr$values = $values();
        $VALUES = inputTransferenceDataFieldTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(inputTransferenceDataFieldTypeArr$values);
        int i = ColorUtils + 47;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InputTransferenceDataFieldType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        InputTransferenceDataFieldType inputTransferenceDataFieldType = (InputTransferenceDataFieldType) Enum.valueOf(InputTransferenceDataFieldType.class, str);
        int i3 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return inputTransferenceDataFieldType;
        }
        obj.hashCode();
        throw null;
    }

    public static InputTransferenceDataFieldType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        InputTransferenceDataFieldType[] inputTransferenceDataFieldTypeArr = (InputTransferenceDataFieldType[]) $VALUES.clone();
        int i3 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return inputTransferenceDataFieldTypeArr;
    }

    public static EnumEntries<InputTransferenceDataFieldType> getEntries() {
        EnumEntries<InputTransferenceDataFieldType> enumEntries;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 91 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ InputTransferenceDataFieldType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        InputTransferenceDataFieldType[] inputTransferenceDataFieldTypeArr = {BRANCH, ACCOUNT_AND_DAC, CORPORATE_NAME, DOCUMENT};
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return inputTransferenceDataFieldTypeArr;
    }
}
