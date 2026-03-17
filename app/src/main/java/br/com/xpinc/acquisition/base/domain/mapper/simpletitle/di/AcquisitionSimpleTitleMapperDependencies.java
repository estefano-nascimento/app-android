package br.com.xpinc.acquisition.base.domain.mapper.simpletitle.di;

import br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleVO;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/simpletitle/di/AcquisitionSimpleTitleMapperDependencies;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/domain/mapper/simpletitle/AcquisitionSimpleTitleMapper;", "p0", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/domain/mapper/simpletitle/AcquisitionSimpleTitleMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AcquisitionSimpleTitleMapperDependencies {
    @Binds
    public abstract IMapper<AcquisitionComponentResponse, AcquisitionSimpleTitleVO> ColorUtils(AcquisitionSimpleTitleMapper p0);
}
