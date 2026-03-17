package br.com.xpinc.treasury.confirmation.domain;

import br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode;
import br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.commons.mapper.ThrowableErrorMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import io.reactivex.Single;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/treasury/confirmation/domain/TreasuryOrderErrorMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/ThrowableErrorMapper;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "Lio/reactivex/Single;", "ColorUtils", "(Ljava/lang/Throwable;)Lio/reactivex/Single;", "", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryOrderErrorMapper implements ThrowableErrorMapper<AcquisitionOrderResultVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<AcquisitionConfigResponse, AcquisitionErrorVO> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    @Inject
    public TreasuryOrderErrorMapper(IMapper<AcquisitionConfigResponse, AcquisitionErrorVO> iMapper, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.IsEnabledMessage = iMapper;
        this.IsEnabledMessageCompanion = iReporter;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO> ColorUtils(java.lang.Throwable r6) throws java.lang.Exception {
        /*
            r5 = this;
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.FlutterError
            int r2 = r2 + 17
            int r3 = r2 % 128
            br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.IsEnabledMessageCompanion = r3
            int r2 = r2 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r2 = r6 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException
            if (r2 == 0) goto L9c
            br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode$Companion r2 = br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode.INSTANCE
            com.jakewharton.retrofit2.adapter.rxjava2.HttpException r6 = (com.jakewharton.retrofit2.adapter.rxjava2.HttpException) r6
            int r2 = r6.ColorUtils
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode r2 = br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode.Companion.IsEnabledMessage(r2)
            retrofit2.Response<?> r6 = r6.ColorUtilsCompanion
            if (r6 == 0) goto L4d
            int r3 = br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.IsEnabledMessageCompanion
            int r3 = r3 + 93
            int r4 = r3 % 128
            br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.FlutterError = r4
            int r3 = r3 % r1
            okhttp3.ResponseBody r6 = r6.errorBody
            if (r6 == 0) goto L4d
            int r3 = br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.FlutterError
            int r3 = r3 + 81
            int r4 = r3 % 128
            br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.IsEnabledMessageCompanion = r4
            int r3 = r3 % r1
            if (r3 == 0) goto L48
            java.lang.String r6 = r6.string()
            r3 = 34
            int r3 = r3 / 0
            goto L4e
        L48:
            java.lang.String r6 = r6.string()
            goto L4e
        L4d:
            r6 = 0
        L4e:
            int[] r3 = br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L8e
            int r6 = br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.IsEnabledMessageCompanion
            int r6 = r6 + 13
            int r3 = r6 % 128
            br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.FlutterError = r3
            int r6 = r6 % r1
            if (r6 != 0) goto L68
            r6 = 3
            if (r2 == r6) goto L7f
            goto L6a
        L68:
            if (r2 == r1) goto L7f
        L6a:
            br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable r6 = new br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO$Companion r1 = br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO.INSTANCE
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r1 = r1.getDEFAULT()
            r6.<init>(r1)
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            io.reactivex.Single r6 = io.reactivex.Single.error(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            goto L9b
        L7f:
            br.com.xpinc.acquisition.base.error.exception.AcquisitionUnauthorizedThrowable r6 = new br.com.xpinc.acquisition.base.error.exception.AcquisitionUnauthorizedThrowable
            r6.<init>()
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            io.reactivex.Single r6 = io.reactivex.Single.error(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            goto L9b
        L8e:
            io.reactivex.Single r6 = r5.FlutterError(r6)
            int r0 = br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.FlutterError
            int r0 = r0 + 125
            int r2 = r0 % 128
            br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.IsEnabledMessageCompanion = r2
            int r0 = r0 % r1
        L9b:
            return r6
        L9c:
            br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable r6 = new br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO$Companion r1 = br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO.INSTANCE
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r1 = r1.getDEFAULT()
            r6.<init>(r1)
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            io.reactivex.Single r6 = io.reactivex.Single.error(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper.ColorUtils(java.lang.Throwable):io.reactivex.Single");
    }

    private final Single<AcquisitionOrderResultVO> FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionConfigResponse acquisitionConfigResponse = null;
        if (p0 != null) {
            int i5 = i2 + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            try {
                Object objFromJson = MoshiUtilsKt.FlutterError().adapter(AcquisitionConfigResponse.class).lenient().fromJson(p0);
                if (objFromJson == null) {
                    StringBuilder sb = new StringBuilder("Could not parse json data: ");
                    sb.append(p0);
                    sb.append(".\nTo object: ");
                    sb.append(AcquisitionConfigResponse.class);
                    throw new IOException(sb.toString());
                }
                acquisitionConfigResponse = (AcquisitionConfigResponse) objFromJson;
            } catch (Exception e) {
                this.IsEnabledMessageCompanion.FlutterError(e);
            }
        }
        Single<AcquisitionOrderResultVO> singleError = Single.error(new AcquisitionThrowable(this.IsEnabledMessage.map(acquisitionConfigResponse)));
        Intrinsics.checkNotNullExpressionValue(singleError, "");
        return singleError;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[AcquisitionHttpCode.values().length];
            try {
                iArr[AcquisitionHttpCode.CUSTOM_ERROR.ordinal()] = 1;
                int i = FlutterError + 117;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionHttpCode.UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 103;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
