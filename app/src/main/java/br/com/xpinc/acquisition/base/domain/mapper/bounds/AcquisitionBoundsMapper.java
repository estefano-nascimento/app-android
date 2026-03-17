package br.com.xpinc.acquisition.base.domain.mapper.bounds;

import br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/bounds/AcquisitionBoundsMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/bounds/BoundsDataResponse;", "Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/model/bounds/BoundsDataResponse;)Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionBoundsMapper implements IMapper<BoundsDataResponse, AcquisitionBoundsVO> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public AcquisitionBoundsMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionBoundsVO map(BoundsDataResponse boundsDataResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        BoundsDataResponse boundsDataResponse2 = boundsDataResponse;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(boundsDataResponse2);
            obj.hashCode();
            throw null;
        }
        AcquisitionBoundsVO acquisitionBoundsVOColorUtilsCompanion = ColorUtilsCompanion(boundsDataResponse2);
        int i3 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return acquisitionBoundsVOColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f A[PHI: r7
      0x007f: PHI (r7v7 br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO) = 
      (r7v6 br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO)
      (r7v8 br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO)
     binds: [B:30:0x007d, B:27:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO ColorUtilsCompanion(br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            if (r7 == 0) goto L92
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessageCompanion
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.Integer r1 = r7.getTop()
            r2 = 0
            if (r1 == 0) goto L22
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO$Companion r3 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO.INSTANCE
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO r1 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO.Companion.ColorUtilsCompanion(r1)
            if (r1 == 0) goto L22
            int r1 = r1.getSize()
            goto L23
        L22:
            r1 = r2
        L23:
            java.lang.Integer r3 = r7.getStart()
            if (r3 == 0) goto L3f
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO$Companion r4 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO.INSTANCE
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO r3 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO.Companion.ColorUtilsCompanion(r3)
            if (r3 == 0) goto L3f
            int r4 = br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessageCompanion
            int r4 = r4 + 27
            int r5 = r4 % 128
            br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessage = r5
            int r4 = r4 % r0
            int r3 = r3.getSize()
            goto L40
        L3f:
            r3 = r2
        L40:
            java.lang.Integer r4 = r7.getBottom()
            if (r4 == 0) goto L5c
            int r5 = br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessageCompanion
            int r5 = r5 + 59
            int r6 = r5 % 128
            br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessage = r6
            int r5 = r5 % r0
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO$Companion r5 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO.INSTANCE
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO r4 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO.Companion.ColorUtilsCompanion(r4)
            if (r4 == 0) goto L5c
            int r4 = r4.getSize()
            goto L5d
        L5c:
            r4 = r2
        L5d:
            java.lang.Integer r7 = r7.getEnd()
            if (r7 == 0) goto L83
            int r5 = br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessageCompanion
            int r5 = r5 + 17
            int r6 = r5 % 128
            br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessage = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L77
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO$Companion r5 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO.INSTANCE
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO r7 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO.Companion.ColorUtilsCompanion(r7)
            if (r7 == 0) goto L83
            goto L7f
        L77:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO$Companion r5 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO.INSTANCE
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO r7 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDPVO.Companion.ColorUtilsCompanion(r7)
            if (r7 == 0) goto L83
        L7f:
            int r2 = r7.getSize()
        L83:
            br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO r7 = new br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO
            r7.<init>(r1, r3, r4, r2)
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessage
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessageCompanion = r2
        L90:
            int r1 = r1 % r0
            goto La1
        L92:
            br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO$Companion r7 = br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO.INSTANCE
            br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO r7 = r7.getDEFAULT()
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessageCompanion
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.IsEnabledMessage = r2
            goto L90
        La1:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.bounds.AcquisitionBoundsMapper.ColorUtilsCompanion(br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse):br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO");
    }
}
