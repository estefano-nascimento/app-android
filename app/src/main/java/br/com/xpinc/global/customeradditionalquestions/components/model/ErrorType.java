package br.com.xpinc.global.customeradditionalquestions.components.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/components/model/ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "REQUIRED", "INVALID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ErrorType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ErrorType[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final ErrorType REQUIRED = new ErrorType("REQUIRED", 0);
    public static final ErrorType INVALID = new ErrorType("INVALID", 1);

    private ErrorType(String str, int i) {
    }

    static {
        ErrorType[] errorTypeArr$values = $values();
        $VALUES = errorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr$values);
        int i = FlutterError + 123;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static ErrorType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ErrorType errorType = (ErrorType) Enum.valueOf(ErrorType.class, str);
        int i3 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return errorType;
    }

    public static ErrorType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        ErrorType[] errorTypeArr = (ErrorType[]) $VALUES.clone();
        int i3 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return errorTypeArr;
    }

    public static EnumEntries<ErrorType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<ErrorType> enumEntries = $ENTRIES;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ ErrorType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ErrorType[] errorTypeArr = {REQUIRED, INVALID};
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return errorTypeArr;
    }
}
