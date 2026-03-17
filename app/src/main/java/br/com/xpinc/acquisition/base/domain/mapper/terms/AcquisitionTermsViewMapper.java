package br.com.xpinc.acquisition.base.domain.mapper.terms;

import br.com.xpinc.acquisition.base.model.terms.TermsDataResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/terms/AcquisitionTermsViewMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/terms/TermsDataResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO;", "<init>", "()V", "p0", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/model/terms/TermsDataResponse;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionTermsViewMapper implements IMapper<TermsDataResponse, AcquisitionTermsVO> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Inject
    public AcquisitionTermsViewMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionTermsVO map(TermsDataResponse termsDataResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        TermsDataResponse termsDataResponse2 = termsDataResponse;
        if (i2 % 2 == 0) {
            ColorUtils(termsDataResponse2);
            throw null;
        }
        AcquisitionTermsVO acquisitionTermsVOColorUtils = ColorUtils(termsDataResponse2);
        int i3 = FlutterError + 41;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return acquisitionTermsVOColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045 A[PHI: r1
      0x0045: PHI (r1v13 int) = (r1v12 int), (r1v20 int) binds: [B:14:0x0043, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO ColorUtils(br.com.xpinc.acquisition.base.model.terms.TermsDataResponse r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.terms.AcquisitionTermsViewMapper.FlutterError
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.terms.AcquisitionTermsViewMapper.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r4 == 0) goto L8a
            java.lang.String r1 = r4.getContent()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L83
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 != 0) goto L83
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.terms.AcquisitionTermsViewMapper.FlutterError
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.terms.AcquisitionTermsViewMapper.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 != 0) goto L37
            br.com.xpinc.acquisition.base.model.terms.TermsDataResponse$TermsType r1 = r4.getTermType()
            int[] r3 = br.com.xpinc.acquisition.base.domain.mapper.terms.AcquisitionTermsViewMapper.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L77
            goto L45
        L37:
            br.com.xpinc.acquisition.base.model.terms.TermsDataResponse$TermsType r1 = r4.getTermType()
            int[] r3 = br.com.xpinc.acquisition.base.domain.mapper.terms.AcquisitionTermsViewMapper.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L77
        L45:
            if (r1 == r0) goto L60
            r0 = 3
            if (r1 == r0) goto L54
            r4 = 4
            if (r1 != r4) goto L4e
            goto L83
        L4e:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L54:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO$Pdf r0 = new br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO$Pdf
            java.lang.String r4 = r4.getContent()
            r0.<init>(r4)
            br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO r0 = (br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO) r0
            goto L88
        L60:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO$Text r1 = new br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO$Text
            java.lang.String r4 = r4.getContent()
            r1.<init>(r4)
            r4 = r1
            br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO r4 = (br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO) r4
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.terms.AcquisitionTermsViewMapper.ColorUtilsCompanion
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.terms.AcquisitionTermsViewMapper.FlutterError = r2
            int r1 = r1 % r0
            r0 = r4
            goto L88
        L77:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO$Html r0 = new br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO$Html
            java.lang.String r4 = r4.getContent()
            r0.<init>(r4)
            br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO r0 = (br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO) r0
            goto L88
        L83:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO$Empty r4 = br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO.Empty.INSTANCE
            r0 = r4
            br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO r0 = (br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO) r0
        L88:
            if (r0 != 0) goto L8f
        L8a:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO$Empty r4 = br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO.Empty.INSTANCE
            r0 = r4
            br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO r0 = (br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO) r0
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.terms.AcquisitionTermsViewMapper.ColorUtils(br.com.xpinc.acquisition.base.model.terms.TermsDataResponse):br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[TermsDataResponse.TermsType.values().length];
            try {
                iArr[TermsDataResponse.TermsType.HTML.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TermsDataResponse.TermsType.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TermsDataResponse.TermsType.PDF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TermsDataResponse.TermsType.UNKNOWN.ordinal()] = 4;
                int i = ColorUtils + 111;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 91;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 34 / 0;
            }
        }
    }
}
