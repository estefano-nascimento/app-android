package br.com.xpinc.acquisition.base.domain.mapper.bottomsheet;

import br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse;
import br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse;
import br.com.xpinc.acquisition.base.model.button.AcquisitionLinkTextButtonDataResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionVO;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/bottomsheet/AcquisitionBottomSheetMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionTitleDescriptionResponse;", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;", "p0", "Lbr/com/xpinc/acquisition/base/model/button/AcquisitionLinkTextButtonDataResponse;", "Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;)Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionBottomSheetMapper implements IMapper<AcquisitionBottomSheetResponse, AcquisitionBottomSheetVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionLinkTextButtonDataResponse, AcquisitionButtonVO> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IMapper<AcquisitionTitleDescriptionResponse, AcquisitionTitleDescriptionVO> ColorUtils;

    @Inject
    public AcquisitionBottomSheetMapper(IMapper<AcquisitionTitleDescriptionResponse, AcquisitionTitleDescriptionVO> iMapper, IMapper<AcquisitionLinkTextButtonDataResponse, AcquisitionButtonVO> iMapper2) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.ColorUtils = iMapper;
        this.IsEnabledMessage = iMapper2;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionBottomSheetVO map(AcquisitionBottomSheetResponse acquisitionBottomSheetResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionBottomSheetVO acquisitionBottomSheetVOColorUtilsCompanion = ColorUtilsCompanion(acquisitionBottomSheetResponse);
        int i4 = IsEnabledMessageCompanion + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return acquisitionBottomSheetVOColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO ColorUtilsCompanion(br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            if (r9 == 0) goto Lb
            java.lang.String r2 = r9.getTitle()
            goto Lc
        Lb:
            r2 = r1
        Lc:
            java.lang.String r3 = ""
            if (r2 != 0) goto L1a
            int r2 = br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.AcquisitionBottomSheetMapper.IsEnabledMessageCompanion
            int r2 = r2 + 67
            int r4 = r2 % 128
            br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.AcquisitionBottomSheetMapper.FlutterError = r4
            int r2 = r2 % r0
            r2 = r3
        L1a:
            if (r9 == 0) goto L2a
            java.lang.String r4 = r9.getButtonTitle()
            int r5 = br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.AcquisitionBottomSheetMapper.IsEnabledMessageCompanion
            int r5 = r5 + 89
            int r6 = r5 % 128
            br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.AcquisitionBottomSheetMapper.FlutterError = r6
            int r5 = r5 % r0
            goto L2b
        L2a:
            r4 = r1
        L2b:
            if (r4 == 0) goto L2e
            r3 = r4
        L2e:
            if (r9 == 0) goto L6f
            int r4 = br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.AcquisitionBottomSheetMapper.FlutterError
            int r4 = r4 + 39
            int r5 = r4 % 128
            br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.AcquisitionBottomSheetMapper.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            java.util.List r4 = r9.getBody()
            if (r4 == 0) goto L6f
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r6)
            r5.<init>(r6)
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.Iterator r4 = r4.iterator()
        L52:
            boolean r6 = r4.hasNext()
            r7 = 1
            r6 = r6 ^ r7
            if (r6 == r7) goto L6c
            java.lang.Object r6 = r4.next()
            br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse r6 = (br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse) r6
            br.com.xpinc.acquisition.commons.mapper.IMapper<br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse, br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionVO> r7 = r8.ColorUtils
            java.lang.Object r6 = r7.map(r6)
            br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionVO r6 = (br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionVO) r6
            r5.add(r6)
            goto L52
        L6c:
            java.util.List r5 = (java.util.List) r5
            goto L70
        L6f:
            r5 = r1
        L70:
            if (r5 != 0) goto L7f
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            int r4 = br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.AcquisitionBottomSheetMapper.FlutterError
            int r4 = r4 + 27
            int r6 = r4 % 128
            br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.AcquisitionBottomSheetMapper.IsEnabledMessageCompanion = r6
            int r4 = r4 % r0
        L7f:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r5)
            br.com.xpinc.acquisition.commons.mapper.IMapper<br.com.xpinc.acquisition.base.model.button.AcquisitionLinkTextButtonDataResponse, br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO> r4 = r8.IsEnabledMessage
            if (r9 == 0) goto L8d
            br.com.xpinc.acquisition.base.model.button.AcquisitionLinkTextButtonDataResponse r1 = r9.getLinkButton()
        L8d:
            java.lang.Object r9 = r4.map(r1)
            br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO r9 = (br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO) r9
            br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO r1 = new br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO
            r1.<init>(r2, r3, r0, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.bottomsheet.AcquisitionBottomSheetMapper.ColorUtilsCompanion(br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse):br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO");
    }
}
