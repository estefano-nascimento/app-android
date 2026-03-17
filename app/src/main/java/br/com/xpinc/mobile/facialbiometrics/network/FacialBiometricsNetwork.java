package br.com.xpinc.mobile.facialbiometrics.network;

import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda6;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsConfig;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsEnvironment;
import br.com.xpinc.mobile.facialbiometrics.configuration.FingerPrintSessionProvider;
import br.com.xpinc.mobile.facialbiometrics.configuration.OtpTokenProvider;
import br.com.xpinc.mobile.facialbiometrics.network.interceptors.AuthenticationInterceptor;
import br.com.xpinc.mobile.facialbiometrics.network.interceptors.DefaultHeadersInterceptor;
import com.google.android.material.transition.FadeModeEvaluators;
import com.jakewharton.retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.CallAdapter;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u000bJ\u0015\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\t\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\t\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0015R\u001b\u0010\u0007\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001a\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u001f\u0010\u0011\u001a\u0006*\u00020!0!8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\"\u0010#R\u001a\u0010\"\u001a\u0006*\u00020$0$8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u001a\u0010(\u001a\u0006*\u00020&0&8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010'"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/network/FacialBiometricsNetwork;", "", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsConfig;)V", "", "FlutterError", "()Z", "IsEnabledMessage", "", "(Z)V", "", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsEnvironment;", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsEnvironment;)V", "ToggleMessageCompanion", "()V", "WakelockPlusApi", "Lkotlin/Lazy;", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsEnvironment;", "Lbr/com/xpinc/mobile/facialbiometrics/network/interceptors/AuthenticationInterceptor;", "ColorUtils", "Lbr/com/xpinc/mobile/facialbiometrics/network/interceptors/AuthenticationInterceptor;", "Lbr/com/xpinc/mobile/facialbiometrics/network/interceptors/DefaultHeadersInterceptor;", "Lbr/com/xpinc/mobile/facialbiometrics/network/interceptors/DefaultHeadersInterceptor;", "", "Lokhttp3/Interceptor;", "Ljava/util/List;", "Lcom/squareup/moshi/Moshi;", "ToggleMessage", "()Lcom/squareup/moshi/Moshi;", "Lokhttp3/OkHttpClient;", "Lokhttp3/OkHttpClient;", "Lretrofit2/Retrofit;", "Lretrofit2/Retrofit;", "Messages_gKt", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsNetwork {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private AuthenticationInterceptor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DefaultHeadersInterceptor ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private List<? extends Interceptor> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy FlutterError;
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Retrofit Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private OkHttpClient ToggleMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = i5 | i7;
        int i9 = ~i4;
        int i10 = ~((~i5) | i7);
        int i11 = i2 + i4 + i6 + (1977613057 * i) + (454551927 * i3);
        int i12 = i11 * i11;
        int i13 = (1378041352 * i2) + 473956352 + (953991674 * i4) + (212024839 * i8) + (i9 * (-212024839)) + ((-212024839) * i10) + (1166016512 * i6) + ((-981467136) * i) + ((-830472192) * i3) + ((-499122176) * i12);
        int i14 = (i2 * (-1131120504)) + 246467939 + (i4 * (-1131119078)) + (i8 * (-713)) + (i9 * 713) + (i10 * 713) + (i6 * (-1131119791)) + (i * (-1039407535)) + (i3 * 1820920743) + (i12 * 1447034880);
        int i15 = i13 + (i14 * i14 * 1170210816);
        return i15 != 1 ? i15 != 2 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    public FacialBiometricsNetwork(final FacialBiometricsConfig facialBiometricsConfig) {
        Intrinsics.checkNotNullParameter(facialBiometricsConfig, "");
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.network.FacialBiometricsNetwork$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 47;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                FacialBiometricsEnvironment facialBiometricsEnvironmentFlutterError = FacialBiometricsNetwork.FlutterError(facialBiometricsConfig);
                int i4 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return facialBiometricsEnvironmentFlutterError;
                }
                throw null;
            }
        });
        this.ColorUtilsCompanion = new AuthenticationInterceptor(((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).IsEnabledMessageCompanion(), (String) FacialBiometricsEnvironment.IsEnabledMessageCompanion(-1043803930, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{(FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1043803933), ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).WakelockPlusApiCompanion(), ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).FlutterError(), ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).ToggleMessageCompanion(), (String) FacialBiometricsEnvironment.IsEnabledMessageCompanion(-1407220573, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{(FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1407220575), ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).WakelockPlusApiCodec(), ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).Messages_gKt());
        DefaultHeadersInterceptor defaultHeadersInterceptor = new DefaultHeadersInterceptor();
        this.ColorUtils = defaultHeadersInterceptor;
        this.IsEnabledMessage = CollectionsKt.emptyList();
        this.IsEnabledMessage = facialBiometricsConfig.ColorUtilsCompanion().ToggleMessage();
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.network.FacialBiometricsNetwork$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 97;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Moshi moshiColorUtils = FacialBiometricsNetwork.ColorUtils();
                int i4 = ColorUtils + 97;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 60 / 0;
                }
                return moshiColorUtils;
            }
        });
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().connectTimeout(60L, TimeUnit.SECONDS).writeTimeout(60L, TimeUnit.SECONDS).readTimeout(60L, TimeUnit.SECONDS).addNetworkInterceptor(defaultHeadersInterceptor).addInterceptor(this.ColorUtilsCompanion);
        Iterator<T> it = this.IsEnabledMessage.iterator();
        while (!(!it.hasNext())) {
            int i = Messages_gKt + 11;
            WakelockPlusApiCompanion = i % 128;
            if (i % 2 == 0) {
                builderAddInterceptor.addInterceptor((Interceptor) it.next());
                int i2 = 91 / 0;
            } else {
                builderAddInterceptor.addInterceptor((Interceptor) it.next());
            }
            int i3 = 2 % 2;
        }
        this.ToggleMessage = builderAddInterceptor.build();
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(this.ToggleMessage, "client == null"), "factory == null");
        String strColorUtilsCompanion = facialBiometricsConfig.ColorUtilsCompanion().ColorUtilsCompanion();
        Objects.requireNonNull(strColorUtilsCompanion, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strColorUtilsCompanion));
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(ToggleMessage()), "factory == null"));
        builderIsEnabledMessage.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
        this.Messages_gKt = builderIsEnabledMessage.ColorUtilsCompanion();
        int i4 = Messages_gKt + 63;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ Retrofit FlutterError(FacialBiometricsNetwork facialBiometricsNetwork) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        Retrofit retrofit = facialBiometricsNetwork.Messages_gKt;
        int i5 = i3 + 77;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return retrofit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FacialBiometricsNetwork facialBiometricsNetwork = (FacialBiometricsNetwork) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (FacialBiometricsEnvironment) facialBiometricsNetwork.FlutterError.getValue();
        }
        int i3 = 89 / 0;
        return (FacialBiometricsEnvironment) facialBiometricsNetwork.FlutterError.getValue();
    }

    private static final FacialBiometricsEnvironment ColorUtils(FacialBiometricsConfig facialBiometricsConfig) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsConfig, "");
        FacialBiometricsEnvironment facialBiometricsEnvironmentColorUtilsCompanion = facialBiometricsConfig.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 81;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsEnvironmentColorUtilsCompanion;
    }

    private final Moshi ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (Moshi) this.IsEnabledMessageCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Moshi WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Moshi moshiBuild = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
        int i2 = Messages_gKt + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return moshiBuild;
    }

    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApiCompanionExternalSyntheticLambda1 = ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i4 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return zWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {(FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())};
        boolean zIsBlank = StringsKt.isBlank((String) FacialBiometricsEnvironment.IsEnabledMessageCompanion(-1407220573, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), objArr, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1407220575));
        int i4 = Messages_gKt + 119;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zIsBlank;
    }

    public final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).IsEnabledMessage(p0);
        int i4 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FacialBiometricsNetwork facialBiometricsNetwork = (FacialBiometricsNetwork) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{facialBiometricsNetwork}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).IsEnabledMessage(str);
        int i4 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FacialBiometricsNetwork facialBiometricsNetwork = (FacialBiometricsNetwork) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        OtpTokenProvider otpTokenProviderWakelockPlusApi = ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{facialBiometricsNetwork}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).WakelockPlusApi();
        int i4 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return otpTokenProviderWakelockPlusApi;
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object[] objArr = {(FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion()), p0};
            FacialBiometricsEnvironment.IsEnabledMessageCompanion(879553754, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), objArr, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -879553754);
            int i3 = 97 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Object[] objArr2 = {(FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion()), p0};
            FacialBiometricsEnvironment.IsEnabledMessageCompanion(879553754, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), objArr2, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -879553754);
        }
        int i4 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object[] objArr = {(FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())};
            StringsKt.isBlank((String) FacialBiometricsEnvironment.IsEnabledMessageCompanion(-1407220573, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), objArr, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1407220575));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object[] objArr2 = {(FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())};
        if (StringsKt.isBlank((String) FacialBiometricsEnvironment.IsEnabledMessageCompanion(-1407220573, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), objArr2, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1407220575))) {
            int i3 = WakelockPlusApiCompanion + 67;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).IsEnabledMessageCompanion(p0);
            IsEnabledMessage((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion()));
            int i5 = Messages_gKt + 49;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private final void IsEnabledMessage(FacialBiometricsEnvironment p0) {
        int i = 2 % 2;
        String strIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
        int iFlutterError = NavigationUseCase$$ExternalSyntheticLambda6.FlutterError();
        int iFlutterError2 = NavigationUseCase$$ExternalSyntheticLambda6.FlutterError();
        String str = (String) FacialBiometricsEnvironment.IsEnabledMessageCompanion(-1043803930, iFlutterError, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{p0}, iFlutterError2, 1043803933);
        String strWakelockPlusApiCompanion = p0.WakelockPlusApiCompanion();
        BearerProviderSession bearerProviderSessionFlutterError = p0.FlutterError();
        FingerPrintSessionProvider fingerPrintSessionProviderToggleMessageCompanion = p0.ToggleMessageCompanion();
        int iFlutterError3 = NavigationUseCase$$ExternalSyntheticLambda6.FlutterError();
        int iFlutterError4 = NavigationUseCase$$ExternalSyntheticLambda6.FlutterError();
        this.ColorUtilsCompanion = new AuthenticationInterceptor(strIsEnabledMessageCompanion, str, strWakelockPlusApiCompanion, bearerProviderSessionFlutterError, fingerPrintSessionProviderToggleMessageCompanion, (String) FacialBiometricsEnvironment.IsEnabledMessageCompanion(-1407220573, iFlutterError3, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{p0}, iFlutterError4, 1407220575), p0.WakelockPlusApiCodec(), p0.Messages_gKt());
        ToggleMessageCompanion();
        WakelockPlusApi();
        int i2 = Messages_gKt + 121;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 99 / 0;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().connectTimeout(60L, TimeUnit.SECONDS).writeTimeout(60L, TimeUnit.SECONDS).readTimeout(60L, TimeUnit.SECONDS).addNetworkInterceptor(this.ColorUtils).addInterceptor(this.ColorUtilsCompanion);
        Iterator<T> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            int i2 = WakelockPlusApiCompanion + 53;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            builderAddInterceptor.addInterceptor((Interceptor) it.next());
            int i4 = Messages_gKt + 115;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        this.ToggleMessage = builderAddInterceptor.build();
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(this.ToggleMessage, "client == null"), "factory == null");
        String strColorUtilsCompanion = ((FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion())).ColorUtilsCompanion();
        Objects.requireNonNull(strColorUtilsCompanion, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strColorUtilsCompanion));
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(ToggleMessage()), "factory == null"));
        builderIsEnabledMessage.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
        this.Messages_gKt = builderIsEnabledMessage.ColorUtilsCompanion();
        int i2 = Messages_gKt + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/network/FacialBiometricsNetwork$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void FlutterError(String p0) {
        ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -1033803738, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this, p0}, 1033803739, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    public final OtpTokenProvider ColorUtilsCompanion() {
        return (OtpTokenProvider) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -1193490672, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, 1193490674, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    private final FacialBiometricsEnvironment IsEnabledMessageCompanion() {
        return (FacialBiometricsEnvironment) ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{this}, -1058202617, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    static {
        int i = ToggleMessage + 25;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Moshi ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Moshi moshiWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int i4 = WakelockPlusApiCompanion + 43;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return moshiWakelockPlusApiCompanion;
    }

    public static /* synthetic */ FacialBiometricsEnvironment FlutterError(FacialBiometricsConfig facialBiometricsConfig) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsEnvironment facialBiometricsEnvironmentColorUtils = ColorUtils(facialBiometricsConfig);
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        int i5 = Messages_gKt + 33;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return facialBiometricsEnvironmentColorUtils;
    }
}
