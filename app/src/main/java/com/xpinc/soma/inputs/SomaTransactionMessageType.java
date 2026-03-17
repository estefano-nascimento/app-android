package com.xpinc.soma.inputs;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lcom/xpinc/soma/inputs/SomaTransactionMessageType;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaTransactionMessageType {
    public static final SomaTransactionMessageType ColorUtils;
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    public static final SomaTransactionMessageType FlutterError;
    private static final /* synthetic */ SomaTransactionMessageType[] IsEnabledMessage;
    public static final SomaTransactionMessageType IsEnabledMessageCompanion;

    private SomaTransactionMessageType(String str, int i) {
    }

    static {
        SomaTransactionMessageType somaTransactionMessageType = new SomaTransactionMessageType("ERROR", 0);
        ColorUtils = somaTransactionMessageType;
        SomaTransactionMessageType somaTransactionMessageType2 = new SomaTransactionMessageType("SUCCESS", 1);
        FlutterError = somaTransactionMessageType2;
        SomaTransactionMessageType somaTransactionMessageType3 = new SomaTransactionMessageType("INFO", 2);
        IsEnabledMessageCompanion = somaTransactionMessageType3;
        SomaTransactionMessageType[] somaTransactionMessageTypeArr = {somaTransactionMessageType, somaTransactionMessageType2, somaTransactionMessageType3};
        IsEnabledMessage = somaTransactionMessageTypeArr;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(somaTransactionMessageTypeArr);
    }

    public static SomaTransactionMessageType valueOf(String str) {
        return (SomaTransactionMessageType) Enum.valueOf(SomaTransactionMessageType.class, str);
    }

    public static SomaTransactionMessageType[] values() {
        return (SomaTransactionMessageType[]) IsEnabledMessage.clone();
    }
}
