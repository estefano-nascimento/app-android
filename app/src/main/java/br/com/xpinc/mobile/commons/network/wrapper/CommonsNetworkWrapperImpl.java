package br.com.xpinc.mobile.commons.network.wrapper;

import br.com.topaz.g0.f;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.network.data.NetworkRemoteConfig;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsInterceptors;
import br.com.xpinc.mobile.commons.network.extension.NetworkUtilKt;
import br.com.xpinc.mobile.commons.network.ssl.CommonsSslPinning;
import com.jakewharton.retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.squareup.moshi.Moshi;
import io.reactivex.internal.operators.observable.ObservableMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.CallAdapter;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001BF\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0013\b\u0001\u0010\u0007\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J(\u0010\u0015\u001a\u00020\u001b2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0002\b\u001aH\u0016¢\u0006\u0004\b\u0015\u0010\u001cJ(\u0010\u001e\u001a\u00020\u00122\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0002\b\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010\u0016\u001a\u00020\u00122\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0002\b\u001aH\u0016¢\u0006\u0004\b\u0016\u0010\u001fJ\r\u0010 \u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00020\u0019¢\u0006\u0004\b#\u0010!J\r\u0010$\u001a\u00020\u0019¢\u0006\u0004\b$\u0010!J\u000f\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010!J\u000f\u0010%\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010!J\u000f\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010!R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010'R\u001f\u0010\u001e\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\"\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010.R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010/R\"\u0010%\u001a\u00020\u001b8\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u00100\u001a\u0004\b*\u00101\"\u0004\b\u0015\u00102R\"\u0010(\u001a\u00020\u00128\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u00103\u001a\u0004\b,\u0010\u0014\"\u0004\b\u0013\u00104R\"\u0010*\u001a\u00020\u00128\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u00103\u001a\u0004\b(\u0010\u0014\"\u0004\b\u001e\u00104R\"\u0010,\u001a\u00020\u00128\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\"\u00103\u001a\u0004\b5\u0010\u0014\"\u0004\b\u0015\u00104"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapperImpl;", "Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;", "Lbr/com/xpinc/mobile/commons/network/data/NetworkRemoteConfig;", "p0", "", "Lokhttp3/Interceptor;", "Lkotlin/jvm/JvmSuppressWildcards;", "p1", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p2", "Lcom/squareup/moshi/Moshi;", "p3", "Lretrofit2/Converter$Factory;", "p4", "Lbr/com/xpinc/mobile/commons/network/ssl/CommonsSslPinning;", "p5", "<init>", "(Lbr/com/xpinc/mobile/commons/network/data/NetworkRemoteConfig;Ljava/util/Set;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lcom/squareup/moshi/Moshi;Lretrofit2/Converter$Factory;Lbr/com/xpinc/mobile/commons/network/ssl/CommonsSslPinning;)V", "Lretrofit2/Retrofit;", "ColorUtils", "()Lretrofit2/Retrofit;", "IsEnabledMessageCompanion", "FlutterError", "Lkotlin/Function1;", "Lokhttp3/OkHttpClient$Builder;", "", "Lkotlin/ExtensionFunctionType;", "Lokhttp3/OkHttpClient;", "(Lkotlin/jvm/functions/Function1;)Lokhttp3/OkHttpClient;", "Lretrofit2/Retrofit$Builder;", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)Lretrofit2/Retrofit;", "ArtificialStackFrames", "()V", "ColorUtilsCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/network/data/NetworkRemoteConfig;", "Messages_gKt", "Ljava/util/Set;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "ToggleMessage", "Lcom/squareup/moshi/Moshi;", "Lretrofit2/Converter$Factory;", "Lbr/com/xpinc/mobile/commons/network/ssl/CommonsSslPinning;", "Lokhttp3/OkHttpClient;", "()Lokhttp3/OkHttpClient;", "(Lokhttp3/OkHttpClient;)V", "Lretrofit2/Retrofit;", "(Lretrofit2/Retrofit;)V", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsNetworkWrapperImpl implements CommonsNetworkWrapper {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public Retrofit WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Retrofit ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public OkHttpClient ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CommonsSslPinning WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Retrofit Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Set<Interceptor> IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Moshi ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final NetworkRemoteConfig IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SelectedEnvironment ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Converter.Factory FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~((~i) | i7 | i6);
        int i9 = (~(i7 | (~i6))) | (~(i6 | i));
        int i10 = (~(i | i3)) | i6;
        int i11 = i6 + i3 + i5 + ((-407681510) * i2) + ((-298114539) * i4);
        int i12 = i11 * i11;
        int i13 = ((-1498977624) * i6) + 672923648 + (2103481690 * i3) + (i8 * 346253991) + (346253991 * i9) + ((-346253991) * i10) + ((-1845231616) * i5) + ((-328728576) * i2) + ((-2108424192) * i4) + ((-1296629760) * i12);
        int i14 = ((i6 * 57881544) - 1472685786) + (i3 * 57881954) + (i8 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i9 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i10 * 205) + (i5 * 57881749) + (i2 * 289608994) + (i4 * 969284153) + (i12 * 813891584);
        int i15 = i13 + (i14 * i14 * 454098944);
        if (i15 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i15 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i15 != 3) {
            return i15 != 4 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
        }
        final CommonsNetworkWrapperImpl commonsNetworkWrapperImpl = (CommonsNetworkWrapperImpl) objArr[0];
        int i16 = 2 % 2;
        commonsNetworkWrapperImpl.ArtificialStackFrames();
        commonsNetworkWrapperImpl.IsEnabledMessage(NetworkUtilKt.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapperImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i17 = 2 % 2;
                int i18 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i18 % 128;
                if (i18 % 2 != 0) {
                    CommonsNetworkWrapperImpl.IsEnabledMessageCompanion(this.FlutterError, (Retrofit.Builder) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = CommonsNetworkWrapperImpl.IsEnabledMessageCompanion(this.FlutterError, (Retrofit.Builder) obj);
                int i19 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i19 % 128;
                if (i19 % 2 != 0) {
                    int i20 = 0 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        }));
        int i17 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i17 % 128;
        int i18 = i17 % 2;
        return null;
    }

    @Inject
    public CommonsNetworkWrapperImpl(NetworkRemoteConfig networkRemoteConfig, @CommonsInterceptors Set<Interceptor> set, SelectedEnvironment selectedEnvironment, Moshi moshi, Converter.Factory factory, CommonsSslPinning commonsSslPinning) {
        Intrinsics.checkNotNullParameter(networkRemoteConfig, "");
        Intrinsics.checkNotNullParameter(set, "");
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(factory, "");
        Intrinsics.checkNotNullParameter(commonsSslPinning, "");
        this.IsEnabledMessageCompanion = networkRemoteConfig;
        this.IsEnabledMessage = set;
        this.ColorUtilsCompanion = selectedEnvironment;
        this.ColorUtils = moshi;
        this.FlutterError = factory;
        this.WakelockPlusApiCompanion = commonsSslPinning;
    }

    private OkHttpClient WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 113;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        OkHttpClient okHttpClient = this.ToggleMessageCompanion;
        if (okHttpClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 99;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i3 + 95;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        int i8 = i7 % 2;
        return okHttpClient;
    }

    private Retrofit ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 107;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        Retrofit retrofit = this.Messages_gKt;
        Object obj = null;
        if (retrofit == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 89;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return retrofit;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if ((r1 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r0 = 25 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 3;
        br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapperImpl.WakelockPlusApiCompanioncodec2 = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private retrofit2.Retrofit Messages_gKt() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapperImpl.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r2 = r1 + 47
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapperImpl.WakelockPlusApiCompanioncodec2 = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L17
            retrofit2.Retrofit r2 = r4.WakelockPlusApi
            r3 = 97
            int r3 = r3 / 0
            if (r2 == 0) goto L29
            goto L1b
        L17:
            retrofit2.Retrofit r2 = r4.WakelockPlusApi
            if (r2 == 0) goto L29
        L1b:
            int r1 = r1 + 3
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapperImpl.WakelockPlusApiCompanioncodec2 = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L28
            r0 = 25
            int r0 = r0 / 0
        L28:
            return r2
        L29:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapperImpl.Messages_gKt():retrofit2.Retrofit");
    }

    private Retrofit WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        Retrofit retrofit = this.ToggleMessage;
        if (retrofit == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            return retrofit;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper
    public final Retrofit ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage();
        Retrofit retrofitToggleMessage = ToggleMessage();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofitToggleMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper
    public final Retrofit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1801425199, new Object[]{this}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1801425202);
            return Messages_gKt();
        }
        ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1801425199, new Object[]{this}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1801425202);
        Messages_gKt();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper
    public final Retrofit FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion();
        Retrofit retrofitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return retrofitWakelockPlusApiCompanioncodec2;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CommonsNetworkWrapperImpl commonsNetworkWrapperImpl = (CommonsNetworkWrapperImpl) objArr[0];
        Function1 function1 = (Function1) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            commonsNetworkWrapperImpl.ArtificialStackFrames();
            OkHttpClient.Builder builderNewBuilder = commonsNetworkWrapperImpl.WakelockPlusApi().newBuilder();
            function1.invoke(builderNewBuilder);
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder.build(), "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        commonsNetworkWrapperImpl.ArtificialStackFrames();
        OkHttpClient.Builder builderNewBuilder2 = commonsNetworkWrapperImpl.WakelockPlusApi().newBuilder();
        function1.invoke(builderNewBuilder2);
        OkHttpClient okHttpClientBuild = builderNewBuilder2.build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "");
        int i3 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return okHttpClientBuild;
    }

    @Override // br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper
    public final Retrofit IsEnabledMessage(Function1<? super Retrofit.Builder, Unit> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        Retrofit.Builder builder = new Retrofit.Builder(ToggleMessage());
        p0.invoke(builder);
        Retrofit retrofitColorUtilsCompanion = builder.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return retrofitColorUtilsCompanion;
    }

    @Override // br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper
    public final Retrofit FlutterError(Function1<? super Retrofit.Builder, Unit> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        Retrofit.Builder builder = new Retrofit.Builder(Messages_gKt());
        p0.invoke(builder);
        Retrofit retrofitColorUtilsCompanion = builder.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return retrofitColorUtilsCompanion;
    }

    private void ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        if (this.ToggleMessageCompanion == null) {
            ColorUtilsCompanion();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        IsEnabledMessageCompanion(NetworkUtilKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapperImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = CommonsNetworkWrapperImpl.ColorUtilsCompanion(this.FlutterError, (OkHttpClient.Builder) obj);
                int i5 = IsEnabledMessageCompanion + 103;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 43 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 1 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CommonsNetworkWrapperImpl commonsNetworkWrapperImpl = (CommonsNetworkWrapperImpl) objArr[0];
        OkHttpClient.Builder builder = (OkHttpClient.Builder) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(commonsNetworkWrapperImpl, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.readTimeout(commonsNetworkWrapperImpl.IsEnabledMessageCompanion.FlutterError(), TimeUnit.SECONDS);
        builder.connectTimeout(commonsNetworkWrapperImpl.IsEnabledMessageCompanion.FlutterError(), TimeUnit.SECONDS);
        if (commonsNetworkWrapperImpl.WakelockPlusApiCompanion.FlutterError()) {
            int i2 = WakelockPlusApiCompanioncodec2 + 9;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            builder.certificatePinner(commonsNetworkWrapperImpl.WakelockPlusApiCompanion.ColorUtilsCompanion());
        }
        Iterator<T> it = commonsNetworkWrapperImpl.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            int i4 = WakelockPlusApiCompanioncodec2 + 63;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            builder.addInterceptor((Interceptor) it.next());
        }
        return Unit.INSTANCE;
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        if (this.Messages_gKt == null) {
            int i5 = i3 + 35;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            IsEnabledMessage();
            if (i6 == 0) {
                int i7 = 6 / 0;
            }
        }
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 35;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        if (this.WakelockPlusApi == null) {
            int i5 = i2 + 27;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1801425199, new Object[]{this}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1801425202);
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 3 / 2;
            }
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        ArtificialStackFrames();
        ColorUtils(NetworkUtilKt.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapperImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 65;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) CommonsNetworkWrapperImpl.ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 834469111, new Object[]{this.FlutterError, (Retrofit.Builder) obj}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -834469110);
                int i4 = ColorUtils + 39;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unit;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(CommonsNetworkWrapperImpl commonsNetworkWrapperImpl, Retrofit.Builder builder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(commonsNetworkWrapperImpl, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(commonsNetworkWrapperImpl.WakelockPlusApi(), "client == null"), "factory == null");
        String strIsEnabledMessage = commonsNetworkWrapperImpl.ColorUtilsCompanion.IsEnabledMessageCompanion().IsEnabledMessage();
        Objects.requireNonNull(strIsEnabledMessage, "baseUrl == null");
        builder.IsEnabledMessage(HttpUrl.get(strIsEnabledMessage));
        builder.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(commonsNetworkWrapperImpl.FlutterError, "factory == null"));
        builder.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(commonsNetworkWrapperImpl.ColorUtils), "factory == null"));
        builder.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(CommonsNetworkWrapperImpl commonsNetworkWrapperImpl, Retrofit.Builder builder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(commonsNetworkWrapperImpl, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(commonsNetworkWrapperImpl.WakelockPlusApi(), "client == null"), "factory == null");
        String strColorUtilsCompanion = commonsNetworkWrapperImpl.ColorUtilsCompanion.IsEnabledMessageCompanion().ColorUtilsCompanion();
        Objects.requireNonNull(strColorUtilsCompanion, "baseUrl == null");
        builder.IsEnabledMessage(HttpUrl.get(strColorUtilsCompanion));
        builder.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(commonsNetworkWrapperImpl.FlutterError, "factory == null"));
        builder.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(commonsNetworkWrapperImpl.ColorUtils), "factory == null"));
        builder.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ArtificialStackFrames();
        ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1491198309, new Object[]{this, NetworkUtilKt.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapperImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = CommonsNetworkWrapperImpl.ColorUtilsCompanion(this.FlutterError, (Retrofit.Builder) obj);
                int i5 = ColorUtilsCompanion + 101;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        })}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1491198309);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApi(CommonsNetworkWrapperImpl commonsNetworkWrapperImpl, Retrofit.Builder builder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(commonsNetworkWrapperImpl, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(commonsNetworkWrapperImpl.WakelockPlusApi(), "client == null"), "factory == null");
        String str = (String) Environments.ColorUtilsCompanion(96135778, f.ColorUtils(), new Object[]{commonsNetworkWrapperImpl.ColorUtilsCompanion.IsEnabledMessageCompanion()}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -96135778);
        Objects.requireNonNull(str, "baseUrl == null");
        builder.IsEnabledMessage(HttpUrl.get(str));
        builder.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(commonsNetworkWrapperImpl.FlutterError, "factory == null"));
        builder.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(commonsNetworkWrapperImpl.ColorUtils), "factory == null"));
        builder.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        CommonsNetworkWrapperImpl commonsNetworkWrapperImpl = (CommonsNetworkWrapperImpl) objArr[0];
        Retrofit.Builder builder = (Retrofit.Builder) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(commonsNetworkWrapperImpl, builder);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        CommonsNetworkWrapperImpl commonsNetworkWrapperImpl = (CommonsNetworkWrapperImpl) objArr[0];
        Retrofit retrofit = (Retrofit) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(retrofit, "");
        commonsNetworkWrapperImpl.ToggleMessage = retrofit;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
        return null;
    }

    private void IsEnabledMessageCompanion(Retrofit retrofit) {
        ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1491198309, new Object[]{this, retrofit}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1491198309);
    }

    private void IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(retrofit, "");
        this.WakelockPlusApi = retrofit;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private void ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(retrofit, "");
        this.Messages_gKt = retrofit;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
    }

    private void IsEnabledMessageCompanion(OkHttpClient okHttpClient) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(okHttpClient, "");
        this.ToggleMessageCompanion = okHttpClient;
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper
    public final OkHttpClient IsEnabledMessageCompanion(Function1<? super OkHttpClient.Builder, Unit> p0) {
        return (OkHttpClient) ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1521559070, new Object[]{this, p0}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1521559074);
    }

    private final void ToggleMessageCompanion() {
        ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1801425199, new Object[]{this}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1801425202);
    }

    private static final Unit IsEnabledMessageCompanion(CommonsNetworkWrapperImpl commonsNetworkWrapperImpl, OkHttpClient.Builder builder) {
        return (Unit) ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 106070405, new Object[]{commonsNetworkWrapperImpl, builder}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -106070403);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(CommonsNetworkWrapperImpl commonsNetworkWrapperImpl, Retrofit.Builder builder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(commonsNetworkWrapperImpl, builder);
        int i4 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ Unit FlutterError(CommonsNetworkWrapperImpl commonsNetworkWrapperImpl, Retrofit.Builder builder) {
        return (Unit) ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 834469111, new Object[]{commonsNetworkWrapperImpl, builder}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -834469110);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(CommonsNetworkWrapperImpl commonsNetworkWrapperImpl, OkHttpClient.Builder builder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 106070405, new Object[]{commonsNetworkWrapperImpl, builder}, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -106070403);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(CommonsNetworkWrapperImpl commonsNetworkWrapperImpl, Retrofit.Builder builder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(commonsNetworkWrapperImpl, builder);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }
}
