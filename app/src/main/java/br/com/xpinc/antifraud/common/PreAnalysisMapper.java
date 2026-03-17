package br.com.xpinc.antifraud.common;

import br.com.xpinc.antifraud.controller.model.AntifraudPreTransactionAnalysisInputData;
import br.com.xpinc.antifraud.data.models.AntifraudPreAnalysisData;
import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lbr/com/xpinc/antifraud/common/PreAnalysisMapper;", "", "<init>", "()V", "toMotorData", "Lbr/com/xpinc/antifraud/data/models/AntifraudPreAnalysisData;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudPreTransactionAnalysisInputData;", AppsFlyerProperties.CHANNEL, "", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreAnalysisMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    public static final PreAnalysisMapper FlutterError = new PreAnalysisMapper();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    private PreAnalysisMapper() {
    }

    public static /* synthetic */ AntifraudPreAnalysisData ColorUtilsCompanion(AntifraudPreTransactionAnalysisInputData antifraudPreTransactionAnalysisInputData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudPreAnalysisData antifraudPreAnalysisDataFlutterError = FlutterError(antifraudPreTransactionAnalysisInputData, 1);
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudPreAnalysisDataFlutterError;
        }
        throw null;
    }

    private static AntifraudPreAnalysisData FlutterError(AntifraudPreTransactionAnalysisInputData antifraudPreTransactionAnalysisInputData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudPreTransactionAnalysisInputData, "");
        AntifraudPreAnalysisData antifraudPreAnalysisData = new AntifraudPreAnalysisData(1, antifraudPreTransactionAnalysisInputData.getFingerprintSessionId());
        int i3 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return antifraudPreAnalysisData;
    }

    static {
        int i = ColorUtils + 51;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
