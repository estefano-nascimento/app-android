package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain;

import br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode;
import br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.commons.mapper.ThrowableErrorMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import io.reactivex.Single;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/FixedIncomeOrderErrorMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/ThrowableErrorMapper;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "", "Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)Lio/reactivex/Single;", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeOrderErrorMapper implements ThrowableErrorMapper<AcquisitionOrderResultVO> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionConfigResponse, AcquisitionErrorVO> ColorUtilsCompanion;

    @Inject
    public FixedIncomeOrderErrorMapper(IMapper<AcquisitionConfigResponse, AcquisitionErrorVO> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.ColorUtilsCompanion = iMapper;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r5 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        r5 = r5.errorBody;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0037, code lost:
    
        if (r5 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        r5 = r5.string();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        r1 = br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper.WhenMappings.$EnumSwitchMapping$0[r1.ordinal()];
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r1 == 1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        r5 = br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper.ColorUtilsCompanion + 29;
        br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper.IsEnabledMessage = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r1 == 2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        r5 = io.reactivex.Single.error(new br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable(br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO.INSTANCE.getDEFAULT()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        r5 = io.reactivex.Single.error(new br.com.xpinc.acquisition.base.error.exception.AcquisitionUnauthorizedThrowable());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007d, code lost:
    
        return ColorUtilsCompanion(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        r5 = io.reactivex.Single.error(new br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable(br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO.INSTANCE.getDEFAULT()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0092, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if ((r5 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r5 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        r1 = br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode.INSTANCE;
        r5 = (com.jakewharton.retrofit2.adapter.rxjava2.HttpException) r5;
        r1 = br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode.Companion.IsEnabledMessage(java.lang.Integer.valueOf(r5.ColorUtils));
        r5 = r5.ColorUtilsCompanion;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO> IsEnabledMessageCompanion(java.lang.Throwable r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper.IsEnabledMessage
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            boolean r1 = r5 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException
            r3 = 69
            int r3 = r3 / 0
            if (r1 == 0) goto L7e
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            boolean r1 = r5 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException
            if (r1 == 0) goto L7e
        L23:
            br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode$Companion r1 = br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode.INSTANCE
            com.jakewharton.retrofit2.adapter.rxjava2.HttpException r5 = (com.jakewharton.retrofit2.adapter.rxjava2.HttpException) r5
            int r1 = r5.ColorUtils
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode r1 = br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode.Companion.IsEnabledMessage(r1)
            retrofit2.Response<?> r5 = r5.ColorUtilsCompanion
            if (r5 == 0) goto L3e
            okhttp3.ResponseBody r5 = r5.errorBody
            if (r5 == 0) goto L3e
            java.lang.String r5 = r5.string()
            goto L3f
        L3e:
            r5 = 0
        L3f:
            int[] r3 = br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 == r3) goto L79
            int r5 = br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper.ColorUtilsCompanion
            int r5 = r5 + 29
            int r3 = r5 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper.IsEnabledMessage = r3
            int r5 = r5 % r0
            if (r1 == r0) goto L6a
            br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable r5 = new br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO$Companion r0 = br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO.INSTANCE
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r0 = r0.getDEFAULT()
            r5.<init>(r0)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            io.reactivex.Single r5 = io.reactivex.Single.error(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            goto L7d
        L6a:
            br.com.xpinc.acquisition.base.error.exception.AcquisitionUnauthorizedThrowable r5 = new br.com.xpinc.acquisition.base.error.exception.AcquisitionUnauthorizedThrowable
            r5.<init>()
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            io.reactivex.Single r5 = io.reactivex.Single.error(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            goto L7d
        L79:
            io.reactivex.Single r5 = r4.ColorUtilsCompanion(r5)
        L7d:
            return r5
        L7e:
            br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable r5 = new br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO$Companion r0 = br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO.INSTANCE
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r0 = r0.getDEFAULT()
            r5.<init>(r0)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            io.reactivex.Single r5 = io.reactivex.Single.error(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper.IsEnabledMessageCompanion(java.lang.Throwable):io.reactivex.Single");
    }

    private final Single<AcquisitionOrderResultVO> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionConfigResponse acquisitionConfigResponse = null;
        if (p0 != null) {
            int i5 = i3 + 101;
            IsEnabledMessage = i5 % 128;
            try {
                if (i5 % 2 != 0) {
                    Object objFromJson = MoshiUtilsKt.FlutterError().adapter(AcquisitionConfigResponse.class).lenient().fromJson(p0);
                    if (objFromJson == null) {
                        StringBuilder sb = new StringBuilder("Could not parse json data: ");
                        sb.append(p0);
                        sb.append(".\nTo object: ");
                        sb.append(AcquisitionConfigResponse.class);
                        throw new IOException(sb.toString());
                    }
                    acquisitionConfigResponse = (AcquisitionConfigResponse) objFromJson;
                } else {
                    MoshiUtilsKt.FlutterError().adapter(AcquisitionConfigResponse.class).lenient().fromJson(p0);
                    acquisitionConfigResponse.hashCode();
                    throw null;
                }
            } catch (Exception unused) {
            }
        }
        Single<AcquisitionOrderResultVO> singleError = Single.error(new AcquisitionThrowable(this.ColorUtilsCompanion.map(acquisitionConfigResponse)));
        Intrinsics.checkNotNullExpressionValue(singleError, "");
        return singleError;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[AcquisitionHttpCode.values().length];
            try {
                iArr[AcquisitionHttpCode.CUSTOM_ERROR.ordinal()] = 1;
                int i = IsEnabledMessage + 15;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionHttpCode.UNAUTHORIZED.ordinal()] = 2;
                int i3 = FlutterError + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
