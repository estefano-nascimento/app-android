package br.com.xpinc.antifraud.data;

import br.com.xpinc.antifraud.data.models.AntifraudAnalysisData;
import br.com.xpinc.antifraud.data.models.AntifraudObservabilityData;
import br.com.xpinc.antifraud.data.models.AntifraudPreAnalysisData;
import br.com.xpinc.antifraud.data.models.DeviceInfoData;
import br.com.xpinc.antifraud.data.models.SSEData;
import com.appsflyer.AppsFlyerProperties;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tH&J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\tH&J \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\tH&J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0012H&J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0014H&J\b\u0010\u0019\u001a\u00020\u001aH&J\b\u0010\u001b\u001a\u00020\u0017H&J\b\u0010\u001c\u001a\u00020\u0017H&J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u001eH&J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u001eH&J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020!H&J\u0010\u0010\"\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020!H&J(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\b\b\u0002\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u0006H&¨\u0006%"}, d2 = {"Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "", "listen", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/SSEData;", AppsFlyerProperties.CHANNEL, "", "productId", "isLogged", "", "analyze", "Lio/reactivex/Completable;", "data", "Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;", "isLoggedIn", "analyzeV2", "Lio/reactivex/Single;", "preTransactionAnalysis", "Lbr/com/xpinc/antifraud/data/models/AntifraudPreAnalysisData;", "getLatestShownTimestampMFASignUpScreen", "", "()Ljava/lang/Long;", "setLatestShownTimestampMFASignUpScreen", "", Constants.TIMESTAMP, "getTimesShownMFASignUpScreen", "", "clearTimesShownMFASignUpScreen", "incrementTimesShownMFASignUpScreen", "sendObservabilityData", "Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;", "sendObservabilityDataNotLogged", "sendDeviceInfoData", "Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;", "sendDeviceInfoDataNotLogged", "shouldRunWithoutSSE", "productAggregateId", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AntifraudRepository {
    Completable ColorUtils(AntifraudAnalysisData antifraudAnalysisData, boolean z);

    Completable ColorUtils(AntifraudPreAnalysisData antifraudPreAnalysisData);

    Flowable<SSEData> ColorUtils(String str, String str2, boolean z);

    Completable ColorUtilsCompanion(AntifraudObservabilityData antifraudObservabilityData);

    void ColorUtilsCompanion();

    void ColorUtilsCompanion(long j);

    Completable FlutterError(DeviceInfoData deviceInfoData);

    Single<SSEData> FlutterError(AntifraudAnalysisData antifraudAnalysisData, boolean z);

    void FlutterError();

    int IsEnabledMessage();

    Completable IsEnabledMessage(DeviceInfoData deviceInfoData);

    Completable IsEnabledMessageCompanion(AntifraudObservabilityData antifraudObservabilityData);

    Long IsEnabledMessageCompanion();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        public static /* synthetic */ Flowable ColorUtilsCompanion(AntifraudRepository antifraudRepository, String str, String str2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return antifraudRepository.ColorUtils(str, str2, true);
        }

        public static /* synthetic */ Completable FlutterError(AntifraudRepository antifraudRepository, AntifraudAnalysisData antifraudAnalysisData) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            ColorUtils = i2 % 128;
            Completable completableColorUtils = antifraudRepository.ColorUtils(antifraudAnalysisData, i2 % 2 == 0);
            int i3 = IsEnabledMessage + 75;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return completableColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
