package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain;

import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderRequest;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\u0006\u0010\u0003\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u0006\u0010\fJ%\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/IFixedIncomeBuyConfirmationInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "", "p1", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;Ljava/lang/Boolean;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IFixedIncomeBuyConfirmationInteractor {
    Single<AcquisitionOrderResultVO> ColorUtils(AcquisitionOrderRequest p0, Boolean p1);

    Single<AcquisitionScreenVO> ColorUtils(String p0);

    Boolean IsEnabledMessageCompanion(Boolean p0, Boolean p1);
}
