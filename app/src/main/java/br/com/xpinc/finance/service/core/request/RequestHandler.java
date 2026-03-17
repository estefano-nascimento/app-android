package br.com.xpinc.finance.service.core.request;

import com.google.android.gms.measurement.internal.zzga;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u001dB!\b\u0002\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\u0010\u0005\u001a\u00020\b\"\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\u0010\u0005\u001a\u00020\b\"\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ#\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r¢\u0006\u0004\b\n\u0010\u000fJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0013\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0018\u0010\n\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R \u0010\u0018\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\f\u001a\u00020\u001a8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RequestHandler;", "T", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "p0", "<init>", "(Lio/reactivex/Single;)V", "", "", "FlutterError", "([I)Lbr/com/xpinc/finance/service/core/request/RequestHandler;", "IsEnabledMessage", "Lkotlin/reflect/KClass;", "", "(Lkotlin/reflect/KClass;)Lbr/com/xpinc/finance/service/core/request/RequestHandler;", "()Lio/reactivex/Single;", "", "Lio/reactivex/Completable;", "ColorUtils", "()Lio/reactivex/Completable;", "Lio/reactivex/Single;", "[I", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lkotlin/reflect/KClass;", "Lbr/com/xpinc/finance/service/core/request/RestfulRequestUnwrapper;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/service/core/request/RestfulRequestUnwrapper;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RequestHandler<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int[] IsEnabledMessageCompanion;
    private KClass<? extends Throwable> ColorUtilsCompanion;
    private int[] FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Single<Response<T>> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    private RequestHandler(Single<Response<T>> single) {
        this.ColorUtils = single;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.service.core.request.RequestHandler$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 75;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    RequestHandler.FlutterError();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                RestfulRequestUnwrapper restfulRequestUnwrapperFlutterError = RequestHandler.FlutterError();
                int i3 = ColorUtils + 23;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return restfulRequestUnwrapperFlutterError;
            }
        });
    }

    private final RestfulRequestUnwrapper ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RestfulRequestUnwrapper restfulRequestUnwrapper = (RestfulRequestUnwrapper) this.IsEnabledMessage.getValue();
        int i4 = WakelockPlusApi + 73;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return restfulRequestUnwrapper;
        }
        throw null;
    }

    private static final RestfulRequestUnwrapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RestfulRequestUnwrapper restfulRequestUnwrapper = new RestfulRequestUnwrapper();
        int i2 = ToggleMessage + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return restfulRequestUnwrapper;
    }

    public final Single<T> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this.ColorUtilsCompanion != null) {
            return ColorUtilsCompanion().IsEnabledMessageCompanion(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        }
        Single<T> singleIsEnabledMessage = RestfulRequestUnwrapper.IsEnabledMessage(ColorUtilsCompanion(), this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
        int i3 = ToggleMessage + 67;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return singleIsEnabledMessage;
    }

    public final Completable ColorUtils() {
        Completable completableColorUtils;
        int i = 2 % 2;
        if (this.ColorUtilsCompanion == null) {
            completableColorUtils = RestfulRequestUnwrapper.ColorUtils(ColorUtilsCompanion(), this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
            int i2 = ToggleMessage + 25;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 5;
            }
        } else {
            completableColorUtils = (Completable) RestfulRequestUnwrapper.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 1827430860, -1827430859, new Object[]{ColorUtilsCompanion(), this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion}, zzga.ColorUtils(), zzga.ColorUtils());
        }
        int i4 = WakelockPlusApi + 21;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return completableColorUtils;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0001\u0010\u00042\u0014\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RequestHandler$Companion;", "", "<init>", "()V", "T", "Lio/reactivex/Single;", "Lretrofit2/Response;", "p0", "Lbr/com/xpinc/finance/service/core/request/RequestHandler;", "IsEnabledMessage", "(Lio/reactivex/Single;)Lbr/com/xpinc/finance/service/core/request/RequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @JvmStatic
        public static <T> RequestHandler<T> IsEnabledMessage(Single<Response<T>> p0) {
            int i = 2 % 2;
            RequestHandler<T> requestHandler = new RequestHandler<>(p0, null);
            int i2 = FlutterError + 121;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 42 / 0;
            }
            return requestHandler;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final RequestHandler<T> FlutterError(int... p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 105;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final RequestHandler<T> IsEnabledMessage(int... p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        return this;
    }

    public final RequestHandler<T> FlutterError(KClass<? extends Throwable> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = p0;
        if (i3 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ RequestHandler(Single single, DefaultConstructorMarker defaultConstructorMarker) {
        this(single);
    }

    static {
        int i = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ RestfulRequestUnwrapper FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RestfulRequestUnwrapper restfulRequestUnwrapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessage + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return restfulRequestUnwrapperIsEnabledMessageCompanion;
    }
}
