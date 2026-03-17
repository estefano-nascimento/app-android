package br.com.xpinc.mobile.commons.network.di;

import br.com.xpinc.mobile.commons.network.converter.NullOrEmptyConverter;
import br.com.xpinc.mobile.commons.network.crypto.XPCipher;
import br.com.xpinc.mobile.commons.network.crypto.XPCipherImpl;
import br.com.xpinc.mobile.commons.network.data.NetworkProxyHelperImpl;
import br.com.xpinc.mobile.commons.network.data.NetworkRemoteConfig;
import br.com.xpinc.mobile.commons.network.data.NetworkRemoteConfigImpl;
import br.com.xpinc.mobile.commons.network.di.CommonsNetworkBuilderModule;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsMoshiAdapters;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsRetrofitApiGee;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsRetrofitBrandApiGee;
import br.com.xpinc.mobile.commons.network.extension.NetworkUtilKt;
import br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggle;
import br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapperImpl;
import br.com.xpinc.mobile.commons.networkproxy.NetworkProxyHelper;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000b\u0010\u0013J\u0017\u0010\u0007\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0007\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/di/CommonsNetworkBuilderModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/network/ret/RemoteEndpointToggleImpl;", "p0", "Lbr/com/xpinc/mobile/commons/network/ret/RemoteEndpointToggle;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/network/ret/RemoteEndpointToggleImpl;)Lbr/com/xpinc/mobile/commons/network/ret/RemoteEndpointToggle;", "Lbr/com/xpinc/mobile/commons/network/data/NetworkRemoteConfigImpl;", "Lbr/com/xpinc/mobile/commons/network/data/NetworkRemoteConfig;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/network/data/NetworkRemoteConfigImpl;)Lbr/com/xpinc/mobile/commons/network/data/NetworkRemoteConfig;", "Lbr/com/xpinc/mobile/commons/network/crypto/XPCipherImpl;", "Lbr/com/xpinc/mobile/commons/network/crypto/XPCipher;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/network/crypto/XPCipherImpl;)Lbr/com/xpinc/mobile/commons/network/crypto/XPCipher;", "Lbr/com/xpinc/mobile/commons/network/converter/NullOrEmptyConverter;", "Lretrofit2/Converter$Factory;", "(Lbr/com/xpinc/mobile/commons/network/converter/NullOrEmptyConverter;)Lretrofit2/Converter$Factory;", "Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapperImpl;", "Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;", "(Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapperImpl;)Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;", "Lbr/com/xpinc/mobile/commons/network/data/NetworkProxyHelperImpl;", "Lbr/com/xpinc/mobile/commons/networkproxy/NetworkProxyHelper;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/network/data/NetworkProxyHelperImpl;)Lbr/com/xpinc/mobile/commons/networkproxy/NetworkProxyHelper;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsNetworkBuilderModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Singleton
    @Binds
    public abstract XPCipher ColorUtils(XPCipherImpl p0);

    @Singleton
    @Binds
    public abstract NetworkRemoteConfig ColorUtilsCompanion(NetworkRemoteConfigImpl p0);

    @Singleton
    @Binds
    public abstract Converter.Factory ColorUtilsCompanion(NullOrEmptyConverter p0);

    @Singleton
    @Binds
    public abstract RemoteEndpointToggle IsEnabledMessage(RemoteEndpointToggleImpl p0);

    @Singleton
    @Binds
    public abstract CommonsNetworkWrapper IsEnabledMessage(CommonsNetworkWrapperImpl p0);

    @Singleton
    @Binds
    public abstract NetworkProxyHelper IsEnabledMessageCompanion(NetworkProxyHelperImpl p0);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0013\b\u0001\u0010\u0007\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/di/CommonsNetworkBuilderModule$Companion;", "", "<init>", "()V", "", "Lcom/squareup/moshi/JsonAdapter$Factory;", "Lkotlin/jvm/JvmSuppressWildcards;", "p0", "Lcom/squareup/moshi/Moshi;", "ColorUtils", "(Ljava/util/Set;)Lcom/squareup/moshi/Moshi;", "Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;", "Lretrofit2/Retrofit;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;)Lretrofit2/Retrofit;", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @Singleton
        @JvmStatic
        public final Moshi ColorUtils(@CommonsMoshiAdapters final Set<JsonAdapter.Factory> p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Moshi moshiIsEnabledMessageCompanion = NetworkUtilKt.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.commons.network.di.CommonsNetworkBuilderModule$Companion$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 7;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitIsEnabledMessageCompanion = CommonsNetworkBuilderModule.Companion.IsEnabledMessageCompanion(p0, (Moshi.Builder) obj);
                    int i5 = ColorUtilsCompanion + 87;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return unitIsEnabledMessageCompanion;
                }
            });
            int i2 = IsEnabledMessage + 79;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return moshiIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final Unit ColorUtils(Set set, Moshi.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 113;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(set, "");
                Intrinsics.checkNotNullParameter(builder, "");
                set.iterator();
                throw null;
            }
            Intrinsics.checkNotNullParameter(set, "");
            Intrinsics.checkNotNullParameter(builder, "");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                int i3 = FlutterError + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                builder.add((JsonAdapter.Factory) it.next());
            }
            return Unit.INSTANCE;
        }

        @Provides
        @Singleton
        @JvmStatic
        public final Retrofit ColorUtilsCompanion(CommonsNetworkWrapper p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.ColorUtils();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Retrofit retrofitColorUtils = p0.ColorUtils();
            int i3 = FlutterError + 43;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return retrofitColorUtils;
        }

        @Provides
        @JvmStatic
        @Singleton
        @CommonsRetrofitApiGee
        public final Retrofit IsEnabledMessageCompanion(CommonsNetworkWrapper p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Retrofit retrofitIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
            int i4 = IsEnabledMessage + 121;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return retrofitIsEnabledMessageCompanion;
        }

        @Provides
        @JvmStatic
        @Singleton
        @CommonsRetrofitBrandApiGee
        public final Retrofit FlutterError(CommonsNetworkWrapper p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 55;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Retrofit retrofitFlutterError = p0.FlutterError();
            int i4 = IsEnabledMessage + 45;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return retrofitFlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Unit IsEnabledMessageCompanion(Set set, Moshi.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 51;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Unit unitColorUtils = ColorUtils(set, builder);
            int i4 = FlutterError + 45;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return unitColorUtils;
        }
    }

    @Provides
    @JvmStatic
    @Singleton
    @CommonsRetrofitBrandApiGee
    public static final Retrofit IsEnabledMessageCompanion(CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            INSTANCE.FlutterError(commonsNetworkWrapper);
            throw null;
        }
        Retrofit retrofitFlutterError = INSTANCE.FlutterError(commonsNetworkWrapper);
        int i3 = ColorUtils + 117;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return retrofitFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @Singleton
    @CommonsRetrofitApiGee
    public static final Retrofit ColorUtilsCompanion(CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            INSTANCE.IsEnabledMessageCompanion(commonsNetworkWrapper);
            throw null;
        }
        Retrofit retrofitIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(commonsNetworkWrapper);
        int i3 = IsEnabledMessage + 75;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return retrofitIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final Retrofit IsEnabledMessage(CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(commonsNetworkWrapper);
        int i4 = IsEnabledMessage + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return retrofitColorUtilsCompanion;
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final Moshi FlutterError(@CommonsMoshiAdapters Set<JsonAdapter.Factory> set) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Moshi moshiColorUtils = INSTANCE.ColorUtils(set);
        int i4 = IsEnabledMessage + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return moshiColorUtils;
    }

    static {
        int i = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
