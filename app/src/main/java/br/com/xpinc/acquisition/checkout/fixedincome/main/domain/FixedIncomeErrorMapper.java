package br.com.xpinc.acquisition.checkout.fixedincome.main.domain;

import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode;
import br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable;
import br.com.xpinc.acquisition.base.error.exception.AcquisitionUnauthorizedThrowable;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.commons.mapper.ThrowableErrorMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import com.jakewharton.retrofit2.adapter.rxjava2.HttpException;
import io.reactivex.Single;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011R\"\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/ThrowableErrorMapper;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;)V", "", "Lio/reactivex/Single;", "IsEnabledMessage", "(Ljava/lang/Throwable;)Lio/reactivex/Single;", "", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeErrorMapper implements ThrowableErrorMapper<AcquisitionScreenVO> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionActionMapper IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IMapper<AcquisitionConfigResponse, AcquisitionErrorVO> FlutterError;

    @Inject
    public FixedIncomeErrorMapper(IMapper<AcquisitionConfigResponse, AcquisitionErrorVO> iMapper, AcquisitionActionMapper acquisitionActionMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionActionMapper, "");
        this.FlutterError = iMapper;
        this.IsEnabledMessage = acquisitionActionMapper;
    }

    public final Single<AcquisitionScreenVO> IsEnabledMessage(Throwable p0) {
        Single<AcquisitionScreenVO> singleColorUtils;
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(p0 instanceof HttpException)) {
            Single<AcquisitionScreenVO> singleError = Single.error(new AcquisitionThrowable(AcquisitionErrorVO.INSTANCE.getDEFAULT()));
            Intrinsics.checkNotNull(singleError);
            return singleError;
        }
        AcquisitionHttpCode.Companion companion = AcquisitionHttpCode.INSTANCE;
        HttpException httpException = (HttpException) p0;
        AcquisitionHttpCode acquisitionHttpCodeIsEnabledMessage = AcquisitionHttpCode.Companion.IsEnabledMessage(Integer.valueOf(httpException.ColorUtils));
        Response<?> response = httpException.ColorUtilsCompanion;
        String strString = null;
        if (response != null) {
            int i3 = ColorUtils + 11;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                ResponseBody responseBody = response.errorBody;
                throw null;
            }
            ResponseBody responseBody2 = response.errorBody;
            if (responseBody2 != null) {
                strString = responseBody2.string();
            }
        }
        int i4 = WhenMappings.$EnumSwitchMapping$0[acquisitionHttpCodeIsEnabledMessage.ordinal()];
        if (i4 == 1) {
            singleColorUtils = ColorUtils(strString);
            i = ColorUtils + 75;
            IsEnabledMessageCompanion = i % 128;
        } else {
            if (i4 == 2) {
                return FlutterError(strString);
            }
            if (i4 != 3) {
                int i5 = IsEnabledMessageCompanion + 117;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                if (i4 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                Single<AcquisitionScreenVO> singleError2 = Single.error(new AcquisitionThrowable(AcquisitionErrorVO.INSTANCE.getDEFAULT()));
                Intrinsics.checkNotNullExpressionValue(singleError2, "");
                return singleError2;
            }
            singleColorUtils = Single.error(new AcquisitionUnauthorizedThrowable());
            Intrinsics.checkNotNullExpressionValue(singleColorUtils, "");
            i = IsEnabledMessageCompanion + 89;
            ColorUtils = i % 128;
        }
        int i7 = i % 2;
        return singleColorUtils;
    }

    private final Single<AcquisitionScreenVO> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionConfigResponse acquisitionConfigResponse = null;
        if (p0 != null) {
            int i5 = i2 + 59;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            try {
                Object objFromJson = MoshiUtilsKt.FlutterError().adapter(AcquisitionConfigResponse.class).lenient().fromJson(p0);
                if (objFromJson != null) {
                    int i7 = ColorUtils + 97;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    acquisitionConfigResponse = (AcquisitionConfigResponse) objFromJson;
                } else {
                    StringBuilder sb = new StringBuilder("Could not parse json data: ");
                    sb.append(p0);
                    sb.append(".\nTo object: ");
                    sb.append(AcquisitionConfigResponse.class);
                    throw new IOException(sb.toString());
                }
            } catch (Exception unused) {
            }
        }
        Single<AcquisitionScreenVO> singleError = Single.error(new AcquisitionThrowable(this.FlutterError.map(acquisitionConfigResponse)));
        Intrinsics.checkNotNullExpressionValue(singleError, "");
        return singleError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        if (r2 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        r2 = (br.com.xpinc.acquisition.base.model.AcquisitionNavigationResponse) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        r5 = br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper.IsEnabledMessageCompanion + 47;
        br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper.ColorUtils = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        r2 = new java.lang.StringBuilder("Could not parse json data: ");
        r2.append(r5);
        r2.append(".\nTo object: ");
        r2.append(br.com.xpinc.acquisition.base.model.AcquisitionNavigationResponse.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
    
        throw new java.io.IOException(r2.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r2 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final io.reactivex.Single<br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO> FlutterError(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            if (r5 == 0) goto L68
            int r2 = br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper.ColorUtils
            int r2 = r2 + 107
            int r3 = r2 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L2a
            com.squareup.moshi.Moshi r2 = br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt.FlutterError()     // Catch: java.lang.Exception -> L68
            java.lang.Class<br.com.xpinc.acquisition.base.model.AcquisitionNavigationResponse> r3 = br.com.xpinc.acquisition.base.model.AcquisitionNavigationResponse.class
            com.squareup.moshi.JsonAdapter r2 = r2.adapter(r3)     // Catch: java.lang.Exception -> L68
            com.squareup.moshi.JsonAdapter r2 = r2.lenient()     // Catch: java.lang.Exception -> L68
            java.lang.Object r2 = r2.fromJson(r5)     // Catch: java.lang.Exception -> L68
            r3 = 27
            int r3 = r3 / 0
            if (r2 == 0) goto L4a
            goto L3e
        L2a:
            com.squareup.moshi.Moshi r2 = br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt.FlutterError()     // Catch: java.lang.Exception -> L68
            java.lang.Class<br.com.xpinc.acquisition.base.model.AcquisitionNavigationResponse> r3 = br.com.xpinc.acquisition.base.model.AcquisitionNavigationResponse.class
            com.squareup.moshi.JsonAdapter r2 = r2.adapter(r3)     // Catch: java.lang.Exception -> L68
            com.squareup.moshi.JsonAdapter r2 = r2.lenient()     // Catch: java.lang.Exception -> L68
            java.lang.Object r2 = r2.fromJson(r5)     // Catch: java.lang.Exception -> L68
            if (r2 == 0) goto L4a
        L3e:
            br.com.xpinc.acquisition.base.model.AcquisitionNavigationResponse r2 = (br.com.xpinc.acquisition.base.model.AcquisitionNavigationResponse) r2     // Catch: java.lang.Exception -> L68
            int r5 = br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper.IsEnabledMessageCompanion
            int r5 = r5 + 47
            int r3 = r5 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper.ColorUtils = r3
            int r5 = r5 % r0
            goto L69
        L4a:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Exception -> L68
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L68
            java.lang.String r3 = "Could not parse json data: "
            r2.<init>(r3)     // Catch: java.lang.Exception -> L68
            r2.append(r5)     // Catch: java.lang.Exception -> L68
            java.lang.String r5 = ".\nTo object: "
            r2.append(r5)     // Catch: java.lang.Exception -> L68
            java.lang.Class<br.com.xpinc.acquisition.base.model.AcquisitionNavigationResponse> r5 = br.com.xpinc.acquisition.base.model.AcquisitionNavigationResponse.class
            r2.append(r5)     // Catch: java.lang.Exception -> L68
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Exception -> L68
            r0.<init>(r5)     // Catch: java.lang.Exception -> L68
            throw r0     // Catch: java.lang.Exception -> L68
        L68:
            r2 = r1
        L69:
            br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper r5 = r4.IsEnabledMessage
            if (r2 == 0) goto L77
            br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse r0 = r2.getActions()
            if (r0 == 0) goto L77
            br.com.xpinc.acquisition.base.model.AcquisitionActionResponse r1 = r0.getAndroidAction()
        L77:
            br.com.xpinc.acquisition.base.error.exception.AcquisitionActionThrowable r0 = new br.com.xpinc.acquisition.base.error.exception.AcquisitionActionThrowable
            br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO r5 = r5.IsEnabledMessage(r1)
            r0.<init>(r5)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            io.reactivex.Single r5 = io.reactivex.Single.error(r0)
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper.FlutterError(java.lang.String):io.reactivex.Single");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[AcquisitionHttpCode.values().length];
            try {
                iArr[AcquisitionHttpCode.CUSTOM_ERROR.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionHttpCode.REDIRECT_ACTION.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 25;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AcquisitionHttpCode.UNAUTHORIZED.ordinal()] = 3;
                int i4 = FlutterError + 45;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AcquisitionHttpCode.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
