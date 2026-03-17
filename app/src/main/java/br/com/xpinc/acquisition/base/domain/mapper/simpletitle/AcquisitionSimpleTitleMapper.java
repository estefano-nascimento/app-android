package br.com.xpinc.acquisition.base.domain.mapper.simpletitle;

import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/simpletitle/AcquisitionSimpleTitleMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "p0", "Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;", "FlutterError", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionSimpleTitleMapper implements IMapper<AcquisitionComponentResponse, AcquisitionSimpleTitleVO> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionBottomSheetResponse, AcquisitionBottomSheetVO> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<AcquisitionActionResponse, AcquisitionActionVO> IsEnabledMessageCompanion;

    @Inject
    public AcquisitionSimpleTitleMapper(IMapper<AcquisitionActionResponse, AcquisitionActionVO> iMapper, IMapper<AcquisitionBottomSheetResponse, AcquisitionBottomSheetVO> iMapper2) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.IsEnabledMessageCompanion = iMapper;
        this.FlutterError = iMapper2;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionSimpleTitleVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionSimpleTitleVO acquisitionSimpleTitleVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionComponentResponse);
        int i4 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionSimpleTitleVOIsEnabledMessageCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045 A[PHI: r2
      0x0045: PHI (r2v24 br.com.xpinc.acquisition.base.model.simpletitle.AcquisitionSimpleTitleDataResponse) = 
      (r2v23 br.com.xpinc.acquisition.base.model.simpletitle.AcquisitionSimpleTitleDataResponse)
      (r2v26 br.com.xpinc.acquisition.base.model.simpletitle.AcquisitionSimpleTitleDataResponse)
     binds: [B:18:0x0043, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleVO IsEnabledMessageCompanion(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r11) {
        /*
            r10 = this;
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r2 = r11.getUniqueId()
            if (r2 != 0) goto L10
            r4 = r0
            goto L11
        L10:
            r4 = r2
        L11:
            br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleStyleVO$Companion r2 = br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleStyleVO.INSTANCE
            br.com.xpinc.acquisition.base.model.AcquisitionComponentStyleResponse r2 = r11.getStyle()
            r3 = 0
            if (r2 == 0) goto L1f
            java.lang.String r2 = r2.getTheme()
            goto L20
        L1f:
            r2 = r3
        L20:
            br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleStyleVO r5 = br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleStyleVO.Companion.IsEnabledMessageCompanion(r2)
            br.com.xpinc.acquisition.base.model.AcquisitionDataResponse r2 = r11.getData()
            if (r2 == 0) goto L4a
            int r6 = br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper.IsEnabledMessage
            int r6 = r6 + 13
            int r7 = r6 % 128
            br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper.IsEnabledMessageCompanion = r7
            int r6 = r6 % r1
            if (r6 == 0) goto L3f
            br.com.xpinc.acquisition.base.model.simpletitle.AcquisitionSimpleTitleDataResponse r2 = r2.getSimpleTitle()
            r6 = 4
            int r6 = r6 / 0
            if (r2 == 0) goto L4a
            goto L45
        L3f:
            br.com.xpinc.acquisition.base.model.simpletitle.AcquisitionSimpleTitleDataResponse r2 = r2.getSimpleTitle()
            if (r2 == 0) goto L4a
        L45:
            java.lang.String r2 = r2.getLabel()
            goto L4b
        L4a:
            r2 = r3
        L4b:
            if (r2 != 0) goto L4f
            r6 = r0
            goto L50
        L4f:
            r6 = r2
        L50:
            br.com.xpinc.acquisition.base.model.AcquisitionDataResponse r2 = r11.getData()
            if (r2 == 0) goto L67
            br.com.xpinc.acquisition.base.model.simpletitle.AcquisitionSimpleTitleDataResponse r2 = r2.getSimpleTitle()
            if (r2 == 0) goto L67
            br.com.xpinc.acquisition.base.model.AcquisitionTooltipResponse r2 = r2.getTooltip()
            if (r2 == 0) goto L67
            java.lang.String r2 = r2.getIcon()
            goto L68
        L67:
            r2 = r3
        L68:
            if (r2 != 0) goto L6c
            r7 = r0
            goto L6d
        L6c:
            r7 = r2
        L6d:
            br.com.xpinc.acquisition.commons.mapper.IMapper<br.com.xpinc.acquisition.base.model.AcquisitionActionResponse, br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO> r0 = r10.IsEnabledMessageCompanion
            br.com.xpinc.acquisition.base.model.AcquisitionActionResponse r2 = r11.getAndroidAction()
            java.lang.Object r0 = r0.map(r2)
            r8 = r0
            br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO r8 = (br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO) r8
            br.com.xpinc.acquisition.commons.mapper.IMapper<br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse, br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO> r0 = r10.FlutterError
            br.com.xpinc.acquisition.base.model.AcquisitionDataResponse r11 = r11.getData()
            if (r11 == 0) goto Lba
            int r2 = br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper.IsEnabledMessageCompanion
            int r2 = r2 + 81
            int r9 = r2 % 128
            br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper.IsEnabledMessage = r9
            int r2 = r2 % r1
            if (r2 == 0) goto Lb6
            br.com.xpinc.acquisition.base.model.simpletitle.AcquisitionSimpleTitleDataResponse r11 = r11.getSimpleTitle()
            if (r11 == 0) goto Lba
            int r2 = br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper.IsEnabledMessage
            int r2 = r2 + 31
            int r9 = r2 % 128
            br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper.IsEnabledMessageCompanion = r9
            int r2 = r2 % r1
            if (r2 != 0) goto Lb2
            br.com.xpinc.acquisition.base.model.AcquisitionTooltipResponse r11 = r11.getTooltip()
            if (r11 == 0) goto Lba
            br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse r3 = r11.getBottomSheet()
            int r11 = br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper.IsEnabledMessage
            int r11 = r11 + 83
            int r2 = r11 % 128
            br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper.IsEnabledMessageCompanion = r2
            int r11 = r11 % r1
            goto Lba
        Lb2:
            r11.getTooltip()
            throw r3
        Lb6:
            r11.getSimpleTitle()
            throw r3
        Lba:
            java.lang.Object r11 = r0.map(r3)
            r9 = r11
            br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO r9 = (br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO) r9
            br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleVO r11 = new br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleVO
            r3 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.simpletitle.AcquisitionSimpleTitleMapper.IsEnabledMessageCompanion(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleVO");
    }
}
