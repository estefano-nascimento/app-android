package com.xpinc.soma.inputs.listener;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lcom/xpinc/soma/inputs/listener/QuantityErrorEnum;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuantityErrorEnum {
    public static final QuantityErrorEnum ColorUtils;
    public static final QuantityErrorEnum FlutterError;
    private static final /* synthetic */ QuantityErrorEnum[] IsEnabledMessage;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;

    private QuantityErrorEnum(String str, int i) {
    }

    static {
        QuantityErrorEnum quantityErrorEnum = new QuantityErrorEnum("MAX_REACHED", 0);
        FlutterError = quantityErrorEnum;
        QuantityErrorEnum quantityErrorEnum2 = new QuantityErrorEnum("MIN_REACHED", 1);
        ColorUtils = quantityErrorEnum2;
        QuantityErrorEnum[] quantityErrorEnumArr = {quantityErrorEnum, quantityErrorEnum2};
        IsEnabledMessage = quantityErrorEnumArr;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(quantityErrorEnumArr);
    }

    public static QuantityErrorEnum valueOf(String str) {
        return (QuantityErrorEnum) Enum.valueOf(QuantityErrorEnum.class, str);
    }

    public static QuantityErrorEnum[] values() {
        return (QuantityErrorEnum[]) IsEnabledMessage.clone();
    }
}
