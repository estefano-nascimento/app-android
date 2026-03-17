package br.com.xpinc.financecomponenents.otp;

import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "", "Lio/reactivex/Single;", "", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface OtpProvider {
    Single<String> ColorUtils();

    Single<CustomerOtp> IsEnabledMessageCompanion();
}
