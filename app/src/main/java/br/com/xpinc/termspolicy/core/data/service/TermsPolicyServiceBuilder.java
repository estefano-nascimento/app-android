package br.com.xpinc.termspolicy.core.data.service;

import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import br.com.xpinc.termspolicy.core.TermsPolicy;
import br.com.xpinc.termspolicy.core.data.service.converter.NullOrEmptyConverterFactory;
import br.com.xpinc.termspolicy.core.data.service.interceptor.TermsPolicyEmptyContentInterceptor;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0006*\u00020\u00060\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0006*\u00020\t0\t¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0006*\u00020\f0\f¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0006*\u00020\t0\t¢\u0006\u0004\b\u000f\u0010\u000bJ\u0011\u0010\u0010\u001a\u0006*\u00020\t0\t¢\u0006\u0004\b\u0010\u0010\u000bJ\u0011\u0010\u0011\u001a\u0006*\u00020\t0\t¢\u0006\u0004\b\u0011\u0010\u000bJ\u0011\u0010\u0013\u001a\u0006*\u00020\u00120\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u001f\u0010\u0010\u001a\u0006*\u00020\u001f0\u001f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\""}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyServiceBuilder;", "", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;", "p0", "<init>", "(Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;)V", "Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyRemoteService;", "WakelockPlusApi", "()Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyRemoteService;", "Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyXpRemoteService;", "Messages_gKt", "()Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyXpRemoteService;", "Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyRicoRemoteServiceLegacy;", "ColorUtilsCompanion", "()Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyRicoRemoteServiceLegacy;", "FlutterError", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyCustomRemoteService;", "ColorUtils", "()Lbr/com/xpinc/termspolicy/core/data/service/TermsPolicyCustomRemoteService;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;", "Lretrofit2/Retrofit;", "Lkotlin/Lazy;", "ToggleMessageCompanion", "()Lretrofit2/Retrofit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermsPolicyServiceBuilder {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TermsPolicy.Settings ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = i3 | i7 | i8;
        int i10 = (~(i7 | i)) | (~(i8 | i3));
        int i11 = (~(i | i3)) | (~(i7 | (~i3) | i8));
        int i12 = i3 + i2 + i5 + ((-160716491) * i4) + (1883135422 * i6);
        int i13 = i12 * i12;
        int i14 = (((-1835184368) * i3) - 666828800) + ((-962678542) * i2) + ((-1711230735) * i9) + (i10 * 1711230735) + (1711230735 * i11) + (748552192 * i5) + ((-1967783936) * i4) + ((-2092695552) * i6) + ((-870252544) * i13);
        int i15 = (i3 * 1975847376) + 750996803 + (i2 * 1975845642) + (i9 * (-867)) + (i10 * 867) + (i11 * 867) + (i5 * 1975846509) + (i4 * (-526956143)) + (i6 * 972447206) + (i13 * (-1341325312));
        return i14 + ((i15 * i15) * 1929838592) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public TermsPolicyServiceBuilder(TermsPolicy.Settings settings) {
        Intrinsics.checkNotNullParameter(settings, "");
        this.ColorUtilsCompanion = settings;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.termspolicy.core.data.service.TermsPolicyServiceBuilder$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 83;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    TermsPolicyServiceBuilder.IsEnabledMessageCompanion(this.IsEnabledMessage);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Retrofit retrofitIsEnabledMessageCompanion = TermsPolicyServiceBuilder.IsEnabledMessageCompanion(this.IsEnabledMessage);
                int i3 = ColorUtils + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return retrofitIsEnabledMessageCompanion;
            }
        });
    }

    private final Retrofit ToggleMessageCompanion() {
        Retrofit retrofit;
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            retrofit = (Retrofit) this.IsEnabledMessage.getValue();
            int i3 = 49 / 0;
        } else {
            retrofit = (Retrofit) this.IsEnabledMessage.getValue();
        }
        int i4 = ColorUtils + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return retrofit;
    }

    private static final Retrofit ColorUtilsCompanion(TermsPolicyServiceBuilder termsPolicyServiceBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyServiceBuilder, "");
        Retrofit.Builder builder = new Retrofit.Builder();
        String strColorUtils = termsPolicyServiceBuilder.ColorUtilsCompanion.IsEnabledMessageCompanion().ColorUtils();
        Objects.requireNonNull(strColorUtils, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strColorUtils));
        builderIsEnabledMessage.IsEnabledMessageCompanion.add(new NullOrEmptyConverterFactory());
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build()), "factory == null"));
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(termsPolicyServiceBuilder.ColorUtilsCompanion.IsEnabledMessage());
        Iterator<T> it = termsPolicyServiceBuilder.ColorUtilsCompanion.ColorUtils().iterator();
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = FlutterError + 123;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                builderAddInterceptor.addInterceptor((Interceptor) it.next());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            builderAddInterceptor.addInterceptor((Interceptor) it.next());
        }
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.NONE);
        Unit unit = Unit.INSTANCE;
        builderIsEnabledMessage.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(builderAddInterceptor.addInterceptor(httpLoggingInterceptor).addInterceptor(new TermsPolicyEmptyContentInterceptor()).connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).build(), "client == null"), "factory == null");
        return builderIsEnabledMessage.ColorUtilsCompanion();
    }

    public final TermsPolicyRemoteService WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitToggleMessageCompanion = ToggleMessageCompanion();
        if (i3 == 0) {
            return (TermsPolicyRemoteService) retrofitToggleMessageCompanion.IsEnabledMessage(TermsPolicyRemoteService.class);
        }
        int i4 = 67 / 0;
        return (TermsPolicyRemoteService) retrofitToggleMessageCompanion.IsEnabledMessage(TermsPolicyRemoteService.class);
    }

    public final TermsPolicyXpRemoteService Messages_gKt() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyXpRemoteService termsPolicyXpRemoteService = (TermsPolicyXpRemoteService) ToggleMessageCompanion().IsEnabledMessage(TermsPolicyXpRemoteService.class);
        int i4 = ColorUtils + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return termsPolicyXpRemoteService;
    }

    public final TermsPolicyRicoRemoteServiceLegacy ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TermsPolicyRicoRemoteServiceLegacy termsPolicyRicoRemoteServiceLegacy = (TermsPolicyRicoRemoteServiceLegacy) ToggleMessageCompanion().IsEnabledMessage(TermsPolicyRicoRemoteServiceLegacy.class);
        int i3 = FlutterError + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return termsPolicyRicoRemoteServiceLegacy;
    }

    public final TermsPolicyXpRemoteService FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyXpRemoteService termsPolicyXpRemoteService = (TermsPolicyXpRemoteService) ToggleMessageCompanion().IsEnabledMessage(TermsPolicyXpRemoteService.class);
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return termsPolicyXpRemoteService;
        }
        throw null;
    }

    public final TermsPolicyXpRemoteService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitToggleMessageCompanion = ToggleMessageCompanion();
        if (i3 == 0) {
            return (TermsPolicyXpRemoteService) retrofitToggleMessageCompanion.IsEnabledMessage(TermsPolicyXpRemoteService.class);
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TermsPolicyXpRemoteService termsPolicyXpRemoteService;
        TermsPolicyServiceBuilder termsPolicyServiceBuilder = (TermsPolicyServiceBuilder) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitToggleMessageCompanion = termsPolicyServiceBuilder.ToggleMessageCompanion();
        if (i3 != 0) {
            termsPolicyXpRemoteService = (TermsPolicyXpRemoteService) retrofitToggleMessageCompanion.IsEnabledMessage(TermsPolicyXpRemoteService.class);
            int i4 = 80 / 0;
        } else {
            termsPolicyXpRemoteService = (TermsPolicyXpRemoteService) retrofitToggleMessageCompanion.IsEnabledMessage(TermsPolicyXpRemoteService.class);
        }
        int i5 = ColorUtils + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return termsPolicyXpRemoteService;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TermsPolicyServiceBuilder termsPolicyServiceBuilder = (TermsPolicyServiceBuilder) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyCustomRemoteService termsPolicyCustomRemoteService = (TermsPolicyCustomRemoteService) termsPolicyServiceBuilder.ToggleMessageCompanion().IsEnabledMessage(TermsPolicyCustomRemoteService.class);
        int i4 = ColorUtils + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return termsPolicyCustomRemoteService;
    }

    public final String toString() {
        int i = 2 % 2;
        TermsPolicy.Settings settings = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("TermsPolicyServiceBuilder(ColorUtilsCompanion=");
        sb.append(settings);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.hashCode();
            throw null;
        }
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int i3 = FlutterError + 81;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == p0) {
            int i5 = i2 + 5;
            FlutterError = i5 % 128;
            return i5 % 2 == 0;
        }
        if (p0 instanceof TermsPolicyServiceBuilder) {
            if (!(!Intrinsics.areEqual(this.ColorUtilsCompanion, ((TermsPolicyServiceBuilder) p0).ColorUtilsCompanion))) {
                return true;
            }
            int i6 = FlutterError + 3;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 95 / 0;
            }
        }
        return false;
    }

    public final TermsPolicyCustomRemoteService ColorUtils() {
        return (TermsPolicyCustomRemoteService) ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1058468107, 1058468108, new Object[]{this}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
    }

    public final TermsPolicyXpRemoteService IsEnabledMessageCompanion() {
        return (TermsPolicyXpRemoteService) ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -403121624, 403121624, new Object[]{this}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
    }

    public static /* synthetic */ Retrofit IsEnabledMessageCompanion(TermsPolicyServiceBuilder termsPolicyServiceBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(termsPolicyServiceBuilder);
        }
        ColorUtilsCompanion(termsPolicyServiceBuilder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
