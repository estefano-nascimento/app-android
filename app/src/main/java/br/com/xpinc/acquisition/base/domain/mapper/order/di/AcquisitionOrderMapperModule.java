package br.com.xpinc.acquisition.base.domain.mapper.order.di;

import br.com.xpinc.acquisition.base.domain.mapper.order.AcquisitionOrderMultiItemResultMapper;
import br.com.xpinc.acquisition.base.domain.mapper.order.AcquisitionOrderResultActionMapper;
import br.com.xpinc.acquisition.base.domain.mapper.order.AcquisitionOrderResultMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderMultiProductResultResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultActionResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderMultiItemsResultVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0005\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/order/di/AcquisitionOrderMapperModule;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/domain/mapper/order/AcquisitionOrderResultMapper;", "p0", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/domain/mapper/order/AcquisitionOrderResultMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/order/AcquisitionOrderResultActionMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/domain/mapper/order/AcquisitionOrderResultActionMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/order/AcquisitionOrderMultiItemResultMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderMultiProductResultResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderMultiItemsResultVO;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/domain/mapper/order/AcquisitionOrderMultiItemResultMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AcquisitionOrderMapperModule {
    @Binds
    public abstract IMapper<AcquisitionOrderResultResponse, AcquisitionOrderResultVO> ColorUtils(AcquisitionOrderResultMapper p0);

    @Binds
    public abstract IMapper<AcquisitionOrderResultActionResponse, AcquisitionOrderResultActionVO> ColorUtilsCompanion(AcquisitionOrderResultActionMapper p0);

    @Binds
    public abstract IMapper<AcquisitionOrderMultiProductResultResponse, AcquisitionOrderMultiItemsResultVO> IsEnabledMessage(AcquisitionOrderMultiItemResultMapper p0);
}
