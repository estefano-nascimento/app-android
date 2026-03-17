package br.com.xpinc.acquisition.base.domain.mapper.radiobutton;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonRulesVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonRulesMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonRulesVO;", "<init>", "()V", "p0", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonRulesVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRadioButtonRulesMapper implements IMapper<AcquisitionComponentResponse, AcquisitionRadioButtonRulesVO> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Inject
    public AcquisitionRadioButtonRulesMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionRadioButtonRulesVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRadioButtonRulesVO acquisitionRadioButtonRulesVOColorUtils = ColorUtils(acquisitionComponentResponse);
        int i4 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionRadioButtonRulesVOColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonRulesVO ColorUtils(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            br.com.xpinc.acquisition.base.model.AcquisitionDataResponse r4 = r4.getData()
            r1 = 0
            if (r4 == 0) goto L32
            int r2 = br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonRulesMapper.ColorUtilsCompanion
            int r2 = r2 + 33
            int r3 = r2 % 128
            br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonRulesMapper.IsEnabledMessage = r3
            int r2 = r2 % r0
            br.com.xpinc.acquisition.base.model.radiobutton.AcquisitionRadioButtonResponse r4 = r4.getRadioButton()
            if (r4 == 0) goto L32
            br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse r4 = r4.getRules()
            if (r4 == 0) goto L32
            int r2 = br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonRulesMapper.IsEnabledMessage
            int r2 = r2 + 5
            int r3 = r2 % 128
            br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonRulesMapper.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            java.lang.Boolean r4 = r4.isChecked()
            goto L33
        L32:
            r4 = r1
        L33:
            br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonRulesVO r2 = new br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonRulesVO
            r2.<init>(r4)
            int r4 = br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonRulesMapper.ColorUtilsCompanion
            int r4 = r4 + 73
            int r3 = r4 % 128
            br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonRulesMapper.IsEnabledMessage = r3
            int r4 = r4 % r0
            if (r4 != 0) goto L44
            return r2
        L44:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonRulesMapper.ColorUtils(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonRulesVO");
    }
}
