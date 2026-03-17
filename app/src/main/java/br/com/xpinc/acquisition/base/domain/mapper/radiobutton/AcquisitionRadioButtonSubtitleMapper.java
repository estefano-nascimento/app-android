package br.com.xpinc.acquisition.base.domain.mapper.radiobutton;

import br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper;
import br.com.xpinc.acquisition.base.model.radiobutton.AcquisitionRadioButtonSubtitleValueResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/radiobutton/AcquisitionRadioButtonSubtitleMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonSubtitleValueResponse;", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonSubtitleVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/value/AcquisitionValueMapper;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/value/AcquisitionValueMapper;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonSubtitleValueResponse;)Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonSubtitleVO;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/value/AcquisitionValueMapper;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRadioButtonSubtitleMapper implements IMapper<AcquisitionRadioButtonSubtitleValueResponse, AcquisitionRadioButtonSubtitleVO> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionValueMapper IsEnabledMessage;

    @Inject
    public AcquisitionRadioButtonSubtitleMapper(AcquisitionValueMapper acquisitionValueMapper) {
        Intrinsics.checkNotNullParameter(acquisitionValueMapper, "");
        this.IsEnabledMessage = acquisitionValueMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionRadioButtonSubtitleVO map(AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse2 = acquisitionRadioButtonSubtitleValueResponse;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(acquisitionRadioButtonSubtitleValueResponse2);
        }
        IsEnabledMessageCompanion(acquisitionRadioButtonSubtitleValueResponse2);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        r3 = r7.IsEnabledMessage;
        r4 = r8.getValue();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r4 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r4 = r4.getType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r4 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        r4 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        r8 = r8.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r8 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r5 = r8.getValue();
        r8 = br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessageCompanion + 25;
        br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessage = r8 % 128;
        r8 = r8 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r5 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        r8 = br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO.INSTANCE.getDEFAULT();
        r1 = br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessageCompanion + 97;
        br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return new br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO(r1, r3.ColorUtilsCompanion(kotlin.TuplesKt.to(r4, r2)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r8 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r8 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r1 = r8.getLabel();
        r2 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r1 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO IsEnabledMessageCompanion(br.com.xpinc.acquisition.base.model.radiobutton.AcquisitionRadioButtonSubtitleValueResponse r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessageCompanion
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 12
            int r1 = r1 / 0
            if (r8 == 0) goto L57
            goto L17
        L15:
            if (r8 == 0) goto L57
        L17:
            java.lang.String r1 = r8.getLabel()
            java.lang.String r2 = ""
            if (r1 != 0) goto L20
            r1 = r2
        L20:
            br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper r3 = r7.IsEnabledMessage
            br.com.xpinc.acquisition.base.model.AcquisitionValueResponse r4 = r8.getValue()
            r5 = 0
            if (r4 == 0) goto L2e
            java.lang.String r4 = r4.getType()
            goto L2f
        L2e:
            r4 = r5
        L2f:
            if (r4 != 0) goto L32
            r4 = r2
        L32:
            br.com.xpinc.acquisition.base.model.AcquisitionValueResponse r8 = r8.getValue()
            if (r8 == 0) goto L45
            java.lang.String r5 = r8.getValue()
            int r8 = br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessageCompanion
            int r8 = r8 + 25
            int r6 = r8 % 128
            br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessage = r6
            int r8 = r8 % r0
        L45:
            if (r5 != 0) goto L48
            goto L49
        L48:
            r2 = r5
        L49:
            kotlin.Pair r8 = kotlin.TuplesKt.to(r4, r2)
            java.lang.String r8 = r3.ColorUtilsCompanion(r8)
            br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO r0 = new br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO
            r0.<init>(r1, r8)
            goto L67
        L57:
            br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO$Companion r8 = br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO.INSTANCE
            br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO r8 = r8.getDEFAULT()
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessageCompanion
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessage = r2
            int r1 = r1 % r0
            r0 = r8
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.radiobutton.AcquisitionRadioButtonSubtitleMapper.IsEnabledMessageCompanion(br.com.xpinc.acquisition.base.model.radiobutton.AcquisitionRadioButtonSubtitleValueResponse):br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonSubtitleVO");
    }
}
