package br.com.xpinc.acquisition.base.domain.mapper.welcomeinfo;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.welcomeinfo.model.AcquisitionWelcomeInfoVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/welcomeinfo/AcquisitionWelcomeInfoMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionWelcomeInfoMapper implements IMapper<AcquisitionComponentResponse, AcquisitionWelcomeInfoVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Inject
    public AcquisitionWelcomeInfoMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionWelcomeInfoVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        AcquisitionComponentResponse acquisitionComponentResponse2 = acquisitionComponentResponse;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(acquisitionComponentResponse2);
        }
        IsEnabledMessageCompanion(acquisitionComponentResponse2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[PHI: r1
      0x0029: PHI (r1v26 java.lang.String) = (r1v4 java.lang.String), (r1v27 java.lang.String) binds: [B:8:0x0025, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[PHI: r1
      0x004d: PHI (r1v23 br.com.xpinc.acquisition.base.model.welcomeinfo.AcquisitionWelcomeInfoResponse) = 
      (r1v22 br.com.xpinc.acquisition.base.model.welcomeinfo.AcquisitionWelcomeInfoResponse)
      (r1v25 br.com.xpinc.acquisition.base.model.welcomeinfo.AcquisitionWelcomeInfoResponse)
     binds: [B:19:0x004b, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.acquisition.components.welcomeinfo.model.AcquisitionWelcomeInfoVO IsEnabledMessageCompanion(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r9) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.welcomeinfo.AcquisitionWelcomeInfoMapper.IsEnabledMessageCompanion(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.welcomeinfo.model.AcquisitionWelcomeInfoVO");
    }
}
