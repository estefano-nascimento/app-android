package br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.di;

import br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.AcquisitionBottomSheetMapper;
import br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/bottomsheet/di/AcquisitionBottomSheetMapperDependencies;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/domain/mapper/bottomsheet/AcquisitionBottomSheetMapper;", "p0", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/domain/mapper/bottomsheet/AcquisitionBottomSheetMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AcquisitionBottomSheetMapperDependencies {
    @Binds
    public abstract IMapper<AcquisitionBottomSheetResponse, AcquisitionBottomSheetVO> ColorUtilsCompanion(AcquisitionBottomSheetMapper p0);
}
