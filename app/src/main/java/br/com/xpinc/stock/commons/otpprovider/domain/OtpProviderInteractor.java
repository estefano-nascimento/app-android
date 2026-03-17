package br.com.xpinc.stock.commons.otpprovider.domain;

import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractor;", "", "retrieveOtp", "Lio/reactivex/Single;", "", "expirationTime", "", "commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface OtpProviderInteractor {
    Single<String> FlutterError(long j);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ Single ColorUtilsCompanion(OtpProviderInteractor otpProviderInteractor) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Single<String> singleFlutterError = otpProviderInteractor.FlutterError(0L);
            int i4 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return singleFlutterError;
            }
            throw null;
        }
    }
}
