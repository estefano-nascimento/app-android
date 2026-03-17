package br.com.xpinc.treasury.main.di;

import br.com.xpinc.acquisition.commons.mapper.ThrowableErrorMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.treasury.main.domain.TreasuryErrorMapper;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/treasury/main/di/ThrowableMapperModule;", "", "<init>", "()V", "Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;", "p0", "Lbr/com/xpinc/acquisition/commons/mapper/ThrowableErrorMapper;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;)Lbr/com/xpinc/acquisition/commons/mapper/ThrowableErrorMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ThrowableMapperModule {
    @Binds
    public abstract ThrowableErrorMapper<AcquisitionScreenVO> IsEnabledMessageCompanion(TreasuryErrorMapper p0);
}
