package br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/IFixedIncomeCheckoutInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "p1", "", "ColorUtils", "(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IFixedIncomeCheckoutInteractor {
    void ColorUtils(double p0, AcquisitionRiskGeniusBottomSheetVO p1);

    Single<AcquisitionScreenVO> FlutterError(String p0);
}
