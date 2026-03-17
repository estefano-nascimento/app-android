package br.com.xpinc.global.quickaccess.data;

import br.com.xpinc.global.quickaccess.data.service.QuickAccessService;
import br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO;
import br.com.xpinc.global.quickaccess.domain.QuickAccessException;
import br.com.xpinc.global.quickaccess.domain.QuickAccessExceptionNotAuthorizedException;
import br.com.xpinc.global.quickaccess.domain.QuickAccessRequestSeverException;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepositoryImpl;", "Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepository;", "Lbr/com/xpinc/global/quickaccess/data/service/QuickAccessService;", "p0", "<init>", "(Lbr/com/xpinc/global/quickaccess/data/service/QuickAccessService;)V", "", "", "p1", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;II)Lio/reactivex/Single;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/global/quickaccess/data/service/QuickAccessService;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessRepositoryImpl implements QuickAccessRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final QuickAccessService ColorUtils;

    @Inject
    public QuickAccessRepositoryImpl(QuickAccessService quickAccessService) {
        Intrinsics.checkNotNullParameter(quickAccessService, "");
        this.ColorUtils = quickAccessService;
    }

    private static final QuickAccessVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        QuickAccessVO quickAccessVO = (QuickAccessVO) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessVO;
    }

    @Override // br.com.xpinc.global.quickaccess.data.QuickAccessRepository
    public final Single<QuickAccessVO> IsEnabledMessageCompanion(final String p0, int p1, int p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<QuickAccessVO>> singleIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(p0, p1, p2);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws QuickAccessExceptionNotAuthorizedException, QuickAccessException, QuickAccessRequestSeverException {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 83;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                QuickAccessRepositoryImpl quickAccessRepositoryImpl = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return QuickAccessRepositoryImpl.FlutterError(quickAccessRepositoryImpl, p0, (Response) obj);
                }
                QuickAccessRepositoryImpl.FlutterError(quickAccessRepositoryImpl, p0, (Response) obj);
                throw null;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 45;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    QuickAccessRepositoryImpl.ColorUtilsCompanion(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                QuickAccessVO quickAccessVOColorUtilsCompanion = QuickAccessRepositoryImpl.ColorUtilsCompanion(function1, obj);
                int i4 = ColorUtils + 117;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return quickAccessVOColorUtilsCompanion;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (r3 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        r4 = br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.IsEnabledMessageCompanion + 85;
        br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.FlutterError = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        throw new br.com.xpinc.global.quickaccess.domain.QuickAccessException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        r3 = FlutterError(r4, r5.rawResponse.message());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
    
        if (r5.rawResponse.code() != 401) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        r5 = new br.com.xpinc.global.quickaccess.domain.QuickAccessExceptionNotAuthorizedException(r3, r5.rawResponse.code());
        r3 = br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.IsEnabledMessageCompanion + 103;
        br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.FlutterError = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0086, code lost:
    
        throw new br.com.xpinc.global.quickaccess.domain.QuickAccessRequestSeverException(r3, r5.rawResponse.code());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0023, code lost:
    
        if (r5.rawResponse.isSuccessful() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
    
        if (r5.rawResponse.isSuccessful() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        r3 = (br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO) r5.body;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO IsEnabledMessage(br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl r3, java.lang.String r4, retrofit2.Response r5) throws br.com.xpinc.global.quickaccess.domain.QuickAccessExceptionNotAuthorizedException, br.com.xpinc.global.quickaccess.domain.QuickAccessException, br.com.xpinc.global.quickaccess.domain.QuickAccessRequestSeverException {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.FlutterError
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            okhttp3.Response r3 = r5.rawResponse
            boolean r3 = r3.isSuccessful()
            r1 = 23
            int r1 = r1 / 0
            if (r3 == 0) goto L4d
            goto L37
        L26:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            okhttp3.Response r3 = r5.rawResponse
            boolean r3 = r3.isSuccessful()
            if (r3 == 0) goto L4d
        L37:
            T r3 = r5.body
            br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO r3 = (br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO) r3
            if (r3 == 0) goto L47
            int r4 = br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.IsEnabledMessageCompanion
            int r4 = r4 + 85
            int r5 = r4 % 128
            br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.FlutterError = r5
            int r4 = r4 % r0
            return r3
        L47:
            br.com.xpinc.global.quickaccess.domain.QuickAccessException r3 = new br.com.xpinc.global.quickaccess.domain.QuickAccessException
            r3.<init>()
            throw r3
        L4d:
            okhttp3.Response r3 = r5.rawResponse
            java.lang.String r3 = r3.message()
            java.lang.String r3 = FlutterError(r4, r3)
            okhttp3.Response r4 = r5.rawResponse
            int r4 = r4.code()
            r1 = 401(0x191, float:5.62E-43)
            if (r4 != r1) goto L78
            okhttp3.Response r4 = r5.rawResponse
            int r4 = r4.code()
            br.com.xpinc.global.quickaccess.domain.QuickAccessExceptionNotAuthorizedException r5 = new br.com.xpinc.global.quickaccess.domain.QuickAccessExceptionNotAuthorizedException
            r5.<init>(r3, r4)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            int r3 = br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.IsEnabledMessageCompanion
            int r3 = r3 + 103
            int r4 = r3 % 128
            br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.FlutterError = r4
            int r3 = r3 % r0
            goto L86
        L78:
            br.com.xpinc.global.quickaccess.domain.QuickAccessRequestSeverException r4 = new br.com.xpinc.global.quickaccess.domain.QuickAccessRequestSeverException
            okhttp3.Response r5 = r5.rawResponse
            int r5 = r5.code()
            r4.<init>(r3, r5)
            r5 = r4
            java.lang.Throwable r5 = (java.lang.Throwable) r5
        L86:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.IsEnabledMessage(br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl, java.lang.String, retrofit2.Response):br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String FlutterError(java.lang.String r5, java.lang.String r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.IsEnabledMessageCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ".\n"
            if (r1 != 0) goto L1c
            r1 = r5
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            r1 = r1 ^ 1
            if (r1 == 0) goto L41
            goto L27
        L1c:
            r1 = r5
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            r1 = r1 ^ 1
            if (r1 == 0) goto L41
        L27:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Request: "
            r1.<init>(r3)
            r1.append(r5)
            r1.append(r2)
            java.lang.String r5 = r1.toString()
            int r1 = br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.IsEnabledMessageCompanion
            int r1 = r1 + 113
            int r3 = r1 % 128
            br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.FlutterError = r3
            int r1 = r1 % r0
        L41:
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L6c
            int r3 = br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.FlutterError
            int r3 = r3 + 51
            int r4 = r3 % 128
            br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L67
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L6c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            r0.append(r2)
            java.lang.String r6 = r0.toString()
            goto L6e
        L67:
            kotlin.text.StringsKt.isBlank(r1)
            r5 = 0
            throw r5
        L6c:
            java.lang.String r6 = ""
        L6e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r6)
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl.FlutterError(java.lang.String, java.lang.String):java.lang.String");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 93;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ QuickAccessVO ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(function1, obj);
        }
        ColorUtils(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ QuickAccessVO FlutterError(QuickAccessRepositoryImpl quickAccessRepositoryImpl, String str, Response response) throws QuickAccessExceptionNotAuthorizedException, QuickAccessException, QuickAccessRequestSeverException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessVO quickAccessVOIsEnabledMessage = IsEnabledMessage(quickAccessRepositoryImpl, str, response);
        int i4 = IsEnabledMessageCompanion + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessVOIsEnabledMessage;
    }
}
