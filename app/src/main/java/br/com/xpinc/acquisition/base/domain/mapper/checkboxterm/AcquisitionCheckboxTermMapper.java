package br.com.xpinc.acquisition.base.domain.mapper.checkboxterm;

import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.checkboxterm.model.AcquisitionCheckboxTermVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/checkboxterm/AcquisitionCheckboxTermMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/checkboxterm/model/AcquisitionCheckboxTermVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;)V", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/checkboxterm/model/AcquisitionCheckboxTermVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "FlutterError", "Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionCheckboxTermMapper implements IMapper<AcquisitionComponentResponse, AcquisitionCheckboxTermVO> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final AcquisitionComponentStylesMapper ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AcquisitionActionMapper ColorUtilsCompanion;

    @Inject
    public AcquisitionCheckboxTermMapper(AcquisitionComponentStylesMapper acquisitionComponentStylesMapper, AcquisitionActionMapper acquisitionActionMapper) {
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionActionMapper, "");
        this.ColorUtils = acquisitionComponentStylesMapper;
        this.ColorUtilsCompanion = acquisitionActionMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionCheckboxTermVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionCheckboxTermVO acquisitionCheckboxTermVOColorUtils = ColorUtils(acquisitionComponentResponse);
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
        return acquisitionCheckboxTermVOColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005f A[PHI: r2
      0x005f: PHI (r2v47 br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse) = 
      (r2v46 br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse)
      (r2v49 br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse)
     binds: [B:19:0x005d, B:16:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088 A[PHI: r2
      0x0088: PHI (r2v43 java.lang.Boolean) = (r2v8 java.lang.Boolean), (r2v48 java.lang.Boolean) binds: [B:30:0x0086, B:21:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5 A[PHI: r2
      0x00b5: PHI (r2v40 java.lang.Boolean) = (r2v39 java.lang.Boolean), (r2v42 java.lang.Boolean) binds: [B:43:0x00b3, B:40:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.checkboxterm.model.AcquisitionCheckboxTermVO ColorUtils(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r15) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.checkboxterm.AcquisitionCheckboxTermMapper.ColorUtils(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.checkboxterm.model.AcquisitionCheckboxTermVO");
    }
}
