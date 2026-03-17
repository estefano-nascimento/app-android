package br.com.xpinc.acquisition.base.domain.mapper.radiobutton.di;

import br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonButtonsMapper;
import br.com.xpinc.acquisition.base.model.radiobutton.AcquisitionRadioButtonButtonsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonButtonsVO;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/di/AcquisitionRadioButtonButtonsMapperDependencies;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonButtonsMapper;", "p0", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonButtonsResponse;", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonButtonsVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonButtonsMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AcquisitionRadioButtonButtonsMapperDependencies {
    @Binds
    public abstract IMapper<AcquisitionRadioButtonButtonsResponse, AcquisitionRadioButtonButtonsVO> IsEnabledMessageCompanion(AcquisitionRadioButtonButtonsMapper p0);
}
