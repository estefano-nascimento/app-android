package br.com.xpinc.acquisition.base.domain.mapper.input_feedback.di;

import br.com.xpinc.acquisition.base.domain.mapper.input_feedback.AcquisitionInputFeedbackMapper;
import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionInformativeNotificationResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputFeedbackVO;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/input_feedback/di/AcquisitionInputFeedbackMapperModule;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/domain/mapper/input_feedback/AcquisitionInputFeedbackMapper;", "p0", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/domain/mapper/input_feedback/AcquisitionInputFeedbackMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AcquisitionInputFeedbackMapperModule {
    @Binds
    public abstract IMapper<AcquisitionInformativeNotificationResponse, AcquisitionInputFeedbackVO> IsEnabledMessage(AcquisitionInputFeedbackMapper p0);
}
