package br.com.xpinc.acquisition.base.domain.mapper.analytics.di;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.base.domain.mapper.actioncell.AcquisitionCompAnalyticsMapper;
import br.com.xpinc.acquisition.base.domain.mapper.analytics.AcquisitionAnalyticsEcommerceMapper;
import br.com.xpinc.acquisition.base.domain.mapper.analytics.AcquisitionAnalyticsEventMapper;
import br.com.xpinc.acquisition.base.domain.mapper.analytics.AcquisitionScreenAnalyticsMapper;
import br.com.xpinc.acquisition.base.domain.mapper.analytics.BilletComboAnalyticsMapper;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEventResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionComponentAnalyticsResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0005\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\t\u0010\u0012J#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u0005\u001a\u00020\u0013H'¢\u0006\u0004\b\u000e\u0010\u0016J%\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00180\u00062\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/di/AcquisitionAnalyticsMapperModule;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionScreenAnalyticsMapper;", "p0", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionScreenAnalyticsMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEventMapper;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEventResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEventMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/BilletComboAnalyticsMapper;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;", "(Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/BilletComboAnalyticsMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/actioncell/AcquisitionCompAnalyticsMapper;", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionComponentAnalyticsResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "(Lbr/com/xpinc/acquisition/base/domain/mapper/actioncell/AcquisitionCompAnalyticsMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEcommerceMapper;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEcommerceMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AcquisitionAnalyticsMapperModule {
    @Binds
    public abstract IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO> ColorUtils(AcquisitionScreenAnalyticsMapper p0);

    @Binds
    public abstract IMapper<AcquisitionAnalyticsEcommerceResponse, AcquisitionAnalyticsEventVO> ColorUtils(BilletComboAnalyticsMapper p0);

    @Binds
    public abstract IMapper<AcquisitionComponentAnalyticsResponse, AcquisitionComponentAnalyticsVO> IsEnabledMessage(AcquisitionCompAnalyticsMapper p0);

    @Binds
    public abstract IMapper<AcquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventVO> IsEnabledMessage(AcquisitionAnalyticsEventMapper p0);

    @Binds
    public abstract IMapper<AcquisitionAnalyticsEcommerceResponse, AcquisitionAnalyticsEcommerceEventVO> IsEnabledMessageCompanion(AcquisitionAnalyticsEcommerceMapper p0);
}
