package br.com.xpinc.acquisition.base.domain.mapper.iconvalue;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/iconvalue/AcquisitionIconValueMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;", "<init>", "()V", "p0", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionIconValueMapper implements IMapper<AcquisitionComponentResponse, AcquisitionIconValueVO> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Inject
    public AcquisitionIconValueMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionIconValueVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionIconValueVO acquisitionIconValueVOIsEnabledMessage = IsEnabledMessage(acquisitionComponentResponse);
        int i4 = FlutterError + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionIconValueVOIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[PHI: r1
      0x0029: PHI (r1v25 java.lang.String) = (r1v4 java.lang.String), (r1v26 java.lang.String) binds: [B:8:0x0025, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e A[PHI: r9
      0x009e: PHI (r9v4 br.com.xpinc.acquisition.base.model.iconvalue.AcquisitionIconValueResponse) = 
      (r9v3 br.com.xpinc.acquisition.base.model.iconvalue.AcquisitionIconValueResponse)
      (r9v5 br.com.xpinc.acquisition.base.model.iconvalue.AcquisitionIconValueResponse)
     binds: [B:38:0x009c, B:35:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueVO IsEnabledMessage(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.iconvalue.AcquisitionIconValueMapper.FlutterError
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.iconvalue.AcquisitionIconValueMapper.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r2)
            java.lang.String r1 = r9.getUniqueId()
            r3 = 98
            int r3 = r3 / 0
            if (r1 != 0) goto L29
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r2)
            java.lang.String r1 = r9.getUniqueId()
            if (r1 != 0) goto L29
        L27:
            r4 = r2
            goto L2a
        L29:
            r4 = r1
        L2a:
            java.util.List r1 = r9.getDependencies()
            if (r1 != 0) goto L34
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L34:
            r5 = r1
            br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueStyleVO$Companion r1 = br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueStyleVO.INSTANCE
            br.com.xpinc.acquisition.base.model.AcquisitionComponentStyleResponse r1 = r9.getStyle()
            r3 = 0
            if (r1 == 0) goto L57
            int r6 = br.com.xpinc.acquisition.base.domain.mapper.iconvalue.AcquisitionIconValueMapper.ColorUtilsCompanion
            int r6 = r6 + 13
            int r7 = r6 % 128
            br.com.xpinc.acquisition.base.domain.mapper.iconvalue.AcquisitionIconValueMapper.FlutterError = r7
            int r6 = r6 % r0
            if (r6 == 0) goto L52
            java.lang.String r1 = r1.getTheme()
            r6 = 32
            int r6 = r6 / 0
            goto L58
        L52:
            java.lang.String r1 = r1.getTheme()
            goto L58
        L57:
            r1 = r3
        L58:
            br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueStyleVO r6 = br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueStyleVO.Companion.ColorUtilsCompanion(r1)
            br.com.xpinc.acquisition.base.model.AcquisitionDataResponse r1 = r9.getData()
            if (r1 == 0) goto L6d
            br.com.xpinc.acquisition.base.model.iconvalue.AcquisitionIconValueResponse r1 = r1.getIconValue()
            if (r1 == 0) goto L6d
            java.lang.String r1 = r1.getLabel()
            goto L6e
        L6d:
            r1 = r3
        L6e:
            if (r1 != 0) goto L7b
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.iconvalue.AcquisitionIconValueMapper.FlutterError
            int r1 = r1 + 63
            int r7 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.iconvalue.AcquisitionIconValueMapper.ColorUtilsCompanion = r7
            int r1 = r1 % r0
            r7 = r2
            goto L7c
        L7b:
            r7 = r1
        L7c:
            br.com.xpinc.acquisition.base.model.AcquisitionDataResponse r9 = r9.getData()
            if (r9 == 0) goto La2
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.iconvalue.AcquisitionIconValueMapper.FlutterError
            int r1 = r1 + 37
            int r8 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.iconvalue.AcquisitionIconValueMapper.ColorUtilsCompanion = r8
            int r1 = r1 % r0
            if (r1 != 0) goto L98
            br.com.xpinc.acquisition.base.model.iconvalue.AcquisitionIconValueResponse r9 = r9.getIconValue()
            r0 = 62
            int r0 = r0 / 0
            if (r9 == 0) goto La2
            goto L9e
        L98:
            br.com.xpinc.acquisition.base.model.iconvalue.AcquisitionIconValueResponse r9 = r9.getIconValue()
            if (r9 == 0) goto La2
        L9e:
            java.lang.String r3 = r9.getIcon()
        La2:
            if (r3 != 0) goto La6
            r8 = r2
            goto La7
        La6:
            r8 = r3
        La7:
            br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueVO r9 = new br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueVO
            r3 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.iconvalue.AcquisitionIconValueMapper.IsEnabledMessage(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueVO");
    }
}
