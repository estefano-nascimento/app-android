package br.com.xpinc.pdfviewer.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/PDFViewerFinishFlowType;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PDFViewerFinishFlowType {
    private static final /* synthetic */ PDFViewerFinishFlowType[] ColorUtils;
    private static int FlutterError = 0;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;
    public static final PDFViewerFinishFlowType IsEnabledMessageCompanion = new PDFViewerFinishFlowType("FINISH", 0);
    public static final PDFViewerFinishFlowType ColorUtilsCompanion = new PDFViewerFinishFlowType("FINISH_AFFINITY", 1);

    private PDFViewerFinishFlowType(String str, int i) {
    }

    static {
        PDFViewerFinishFlowType[] pDFViewerFinishFlowTypeArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ColorUtils = pDFViewerFinishFlowTypeArrIsEnabledMessageCompanion;
        IsEnabledMessage = EnumEntriesKt.enumEntries(pDFViewerFinishFlowTypeArrIsEnabledMessageCompanion);
        int i = ToggleMessageCompanion + 75;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static PDFViewerFinishFlowType valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerFinishFlowType pDFViewerFinishFlowType = (PDFViewerFinishFlowType) Enum.valueOf(PDFViewerFinishFlowType.class, str);
        int i4 = WakelockPlusApiCompanion + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pDFViewerFinishFlowType;
    }

    public static PDFViewerFinishFlowType[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return (PDFViewerFinishFlowType[]) ColorUtils.clone();
        }
        int i3 = 14 / 0;
        return (PDFViewerFinishFlowType[]) ColorUtils.clone();
    }

    private static final /* synthetic */ PDFViewerFinishFlowType[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PDFViewerFinishFlowType[] pDFViewerFinishFlowTypeArr = {IsEnabledMessageCompanion, ColorUtilsCompanion};
        int i5 = i3 + 7;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pDFViewerFinishFlowTypeArr;
    }
}
