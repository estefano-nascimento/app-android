package br.com.xpinc.treasury.main.domain;

import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.commons.mapper.ThrowableErrorMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/ThrowableErrorMapper;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "", "Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryErrorMapper implements ThrowableErrorMapper<AcquisitionScreenVO> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionConfigResponse, AcquisitionErrorVO> FlutterError;

    @Inject
    public TreasuryErrorMapper(IMapper<AcquisitionConfigResponse, AcquisitionErrorVO> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.FlutterError = iMapper;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r6 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        r6 = r6.errorBody;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r6 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        r6 = r6.string();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (r6 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        r3 = br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt.FlutterError().adapter(br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse.class).lenient().fromJson(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        if (r3 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        r6 = br.com.xpinc.treasury.main.domain.TreasuryErrorMapper.ColorUtils + 111;
        br.com.xpinc.treasury.main.domain.TreasuryErrorMapper.IsEnabledMessageCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if ((r6 % 2) == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        r3 = (br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        r6 = 12 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r3 = (br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        r3 = new java.lang.StringBuilder("Could not parse json data: ");
        r3.append(r6);
        r3.append(".\nTo object: ");
        r3.append(br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        throw new java.io.IOException(r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0097, code lost:
    
        r6 = io.reactivex.Single.error(new br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable(br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO.INSTANCE.getDEFAULT()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ab, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if ((r6 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r6 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        r6 = ((com.jakewharton.retrofit2.adapter.rxjava2.HttpException) r6).ColorUtilsCompanion;
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO> IsEnabledMessageCompanion(java.lang.Throwable r6) throws java.lang.Exception {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.treasury.main.domain.TreasuryErrorMapper.IsEnabledMessageCompanion
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.treasury.main.domain.TreasuryErrorMapper.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            boolean r1 = r6 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException
            r3 = 15
            int r3 = r3 / 0
            if (r1 == 0) goto L97
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            boolean r1 = r6 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException
            if (r1 == 0) goto L97
        L23:
            com.jakewharton.retrofit2.adapter.rxjava2.HttpException r6 = (com.jakewharton.retrofit2.adapter.rxjava2.HttpException) r6
            retrofit2.Response<?> r6 = r6.ColorUtilsCompanion
            r1 = 0
            if (r6 == 0) goto L33
            okhttp3.ResponseBody r6 = r6.errorBody
            if (r6 == 0) goto L33
            java.lang.String r6 = r6.string()
            goto L34
        L33:
            r6 = r1
        L34:
            if (r6 == 0) goto L80
            com.squareup.moshi.Moshi r3 = br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt.FlutterError()     // Catch: java.lang.Exception -> L80
            java.lang.Class<br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse> r4 = br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse.class
            com.squareup.moshi.JsonAdapter r3 = r3.adapter(r4)     // Catch: java.lang.Exception -> L80
            com.squareup.moshi.JsonAdapter r3 = r3.lenient()     // Catch: java.lang.Exception -> L80
            java.lang.Object r3 = r3.fromJson(r6)     // Catch: java.lang.Exception -> L80
            if (r3 == 0) goto L62
            int r6 = br.com.xpinc.treasury.main.domain.TreasuryErrorMapper.ColorUtils
            int r6 = r6 + 111
            int r4 = r6 % 128
            br.com.xpinc.treasury.main.domain.TreasuryErrorMapper.IsEnabledMessageCompanion = r4
            int r6 = r6 % r0
            if (r6 == 0) goto L5e
            br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse r3 = (br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse) r3     // Catch: java.lang.Exception -> L80
            r6 = 12
            int r6 = r6 / 0
            goto L60
        L5c:
            r6 = move-exception
            throw r6
        L5e:
            br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse r3 = (br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse) r3     // Catch: java.lang.Exception -> L80
        L60:
            r1 = r3
            goto L80
        L62:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Exception -> L80
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L80
            java.lang.String r4 = "Could not parse json data: "
            r3.<init>(r4)     // Catch: java.lang.Exception -> L80
            r3.append(r6)     // Catch: java.lang.Exception -> L80
            java.lang.String r6 = ".\nTo object: "
            r3.append(r6)     // Catch: java.lang.Exception -> L80
            java.lang.Class<br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse> r6 = br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse.class
            r3.append(r6)     // Catch: java.lang.Exception -> L80
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Exception -> L80
            r0.<init>(r6)     // Catch: java.lang.Exception -> L80
            throw r0     // Catch: java.lang.Exception -> L80
        L80:
            br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable r6 = new br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable
            br.com.xpinc.acquisition.commons.mapper.IMapper<br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse, br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO> r0 = r5.FlutterError
            java.lang.Object r0 = r0.map(r1)
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r0 = (br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO) r0
            r6.<init>(r0)
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            io.reactivex.Single r6 = io.reactivex.Single.error(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
            return r6
        L97:
            br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable r6 = new br.com.xpinc.acquisition.base.error.exception.AcquisitionThrowable
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO$Companion r0 = br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO.INSTANCE
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r0 = r0.getDEFAULT()
            r6.<init>(r0)
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            io.reactivex.Single r6 = io.reactivex.Single.error(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.main.domain.TreasuryErrorMapper.IsEnabledMessageCompanion(java.lang.Throwable):io.reactivex.Single");
    }
}
