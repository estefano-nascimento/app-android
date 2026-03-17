package com.xpinc.soma.analytics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lcom/xpinc/soma/analytics/SomaAnalyticsAction;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAnalyticsAction {
    private static final /* synthetic */ EnumEntries ColorUtils;
    private static final /* synthetic */ SomaAnalyticsAction[] ColorUtilsCompanion;
    public static final SomaAnalyticsAction FlutterError;
    public static final SomaAnalyticsAction IsEnabledMessageCompanion;

    private SomaAnalyticsAction(String str, int i) {
    }

    static {
        SomaAnalyticsAction somaAnalyticsAction = new SomaAnalyticsAction("VIEW", 0);
        FlutterError = somaAnalyticsAction;
        SomaAnalyticsAction somaAnalyticsAction2 = new SomaAnalyticsAction("CLICK", 1);
        IsEnabledMessageCompanion = somaAnalyticsAction2;
        SomaAnalyticsAction[] somaAnalyticsActionArr = {somaAnalyticsAction, somaAnalyticsAction2};
        ColorUtilsCompanion = somaAnalyticsActionArr;
        ColorUtils = EnumEntriesKt.enumEntries(somaAnalyticsActionArr);
    }

    public static SomaAnalyticsAction valueOf(String str) {
        return (SomaAnalyticsAction) Enum.valueOf(SomaAnalyticsAction.class, str);
    }

    public static SomaAnalyticsAction[] values() {
        return (SomaAnalyticsAction[]) ColorUtilsCompanion.clone();
    }
}
