package br.com.xpinc.login.tokenlegacy.visualization.domain;

import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import io.reactivex.Single;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tH&J,\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "", "retrieveOtp", "Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;", "account", "", "seed", "data", "Ljava/util/Date;", "retrieveLoginOtp", "retrieveTimedOtp", "date", "retrieveOtpIndefinitely", "Lio/reactivex/Observable;", "unsubscribeOtpPublisher", "", "token-legacy_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface OtpGenerator {
    Single<CustomerOtp> ColorUtils(String str, String str2, Date date);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ Single ColorUtils(OtpGenerator otpGenerator, String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Single<CustomerOtp> singleColorUtils = otpGenerator.ColorUtils(str, "", null);
            int i4 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return singleColorUtils;
        }
    }
}
