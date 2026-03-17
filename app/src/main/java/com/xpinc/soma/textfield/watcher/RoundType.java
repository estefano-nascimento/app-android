package com.xpinc.soma.textfield.watcher;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/RoundType;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RoundType {
    private static final /* synthetic */ RoundType[] ColorUtilsCompanion;
    public static final RoundType FlutterError;
    public static final RoundType IsEnabledMessage;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;

    private RoundType(String str, int i) {
    }

    static {
        RoundType roundType = new RoundType("ROUND_MULTIPLE", 0);
        IsEnabledMessage = roundType;
        RoundType roundType2 = new RoundType("ROUND_UNIT", 1);
        FlutterError = roundType2;
        RoundType[] roundTypeArr = {roundType, roundType2};
        ColorUtilsCompanion = roundTypeArr;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(roundTypeArr);
    }

    public static RoundType valueOf(String str) {
        return (RoundType) Enum.valueOf(RoundType.class, str);
    }

    public static RoundType[] values() {
        return (RoundType[]) ColorUtilsCompanion.clone();
    }
}
