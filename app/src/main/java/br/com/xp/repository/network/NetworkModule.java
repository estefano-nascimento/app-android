package br.com.xp.repository.network;

import android.app.Application;
import android.content.Context;
import br.com.topaz.g0.f;
import br.com.xp.repository.network.NetworkModule;
import br.com.xp.repository.network.interceptors.BearerInterceptor;
import br.com.xp.repository.network.interceptors.DebugResponsesInterceptor;
import br.com.xp.repository.network.interceptors.HCaptchaInterceptor;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsInterceptors;
import br.com.xpinc.mobile.commons.network.interceptor.CommonsBearerTokenInterceptor;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import com.chuckerteam.chucker.api.ChuckerInterceptor;
import com.google.android.gms.wallet.WalletConstants;
import com.squareup.moshi.Moshi;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoSet;
import java.util.List;
import java.util.Objects;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonToStringWriter;
import okhttp3.Call;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/repository/network/NetworkModule;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class NetworkModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = i7 | i;
        int i9 = ~(i8 | i5);
        int i10 = (~i5) | (~((~i) | i6));
        int i11 = (~(i5 | i)) | (~(i7 | i5)) | (~i8);
        int i12 = i6 + i + i2 + ((-953487067) * i3) + ((-1992133889) * i4);
        int i13 = i12 * i12;
        int i14 = (1737059190 * i6) + 1765277696 + (1051104396 * i) + (i9 * (-342977397)) + (342977397 * i10) + ((-342977397) * i11) + (1394081792 * i2) + ((-1703411712) * i3) + (1961361408 * i4) + (907935744 * i13);
        int i15 = ((i6 * 272661978) - 2115615402) + (i * 272662804) + (i9 * WalletConstants.ERROR_CODE_UNKNOWN) + (i10 * (-413)) + (i11 * WalletConstants.ERROR_CODE_UNKNOWN) + (i2 * 272662391) + (i3 * 2077717299) + (i4 * 1957688713) + (i13 * 166854656);
        return i14 + ((i15 * i15) * (-213778432)) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0007\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u001aJ\u0017\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0007\u0010\u001cJ\u0017\u0010\u0010\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u001cJ\u0017\u0010\f\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\u001cJ\u0017\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0017\u0010\u001c"}, d2 = {"Lbr/com/xp/repository/network/NetworkModule$Companion;", "", "<init>", "()V", "Landroid/app/Application;", "p0", "Lokhttp3/Interceptor;", "ColorUtilsCompanion", "(Landroid/app/Application;)Lokhttp3/Interceptor;", "Landroid/content/Context;", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p1", "ColorUtils", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;", "Lretrofit2/Retrofit;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;Lokhttp3/Interceptor;)Lretrofit2/Retrofit;", "IsEnabledMessageCompanion", "()Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)Lokhttp3/Interceptor;", "Lcom/squareup/moshi/Moshi;", "FlutterError", "(Lcom/squareup/moshi/Moshi;)Lcom/squareup/moshi/Moshi;", "Lokhttp3/OkHttpClient;", "(Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;)Lokhttp3/OkHttpClient;", "", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
            int i7 = ~(i3 | i4 | i2);
            int i8 = ~i4;
            int i9 = (~(i8 | i2)) | (~((~i2) | i3));
            int i10 = (~(i2 | (~i3))) | i8;
            int i11 = i3 + i4 + i + ((-2044576983) * i5) + (1743660113 * i6);
            int i12 = i11 * i11;
            int i13 = ((1047202342 * i3) - 713031680) + (164951516 * i4) + (i7 * 441125413) + (441125413 * i9) + ((-441125413) * i10) + (606076928 * i) + (689963008 * i5) + ((-299892736) * i6) + ((-1081737216) * i12);
            int i14 = ((i3 * 2048727874) - 782056376) + (i4 * 2048728756) + (i7 * (-441)) + (i9 * (-441)) + (i10 * 441) + (i * 2048728315) + (i5 * 2142076211) + (i6 * (-1448904853)) + (i12 * 1885470720);
            int i15 = i13 + (i14 * i14 * (-1618345984));
            return i15 != 1 ? i15 != 2 ? ColorUtils(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
        }

        private Companion() {
        }

        @CommonsInterceptors
        @Provides
        @JvmStatic
        @IntoSet
        @Singleton
        public final Interceptor ColorUtilsCompanion(Application p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ChuckerInterceptor chuckerInterceptor = new ChuckerInterceptor(new ChuckerInterceptor.Builder(p0).ColorUtilsCompanion, null, null, null, null, 30, null);
            int i2 = FlutterError + 99;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return chuckerInterceptor;
            }
            throw null;
        }

        @CommonsInterceptors
        @Provides
        @JvmStatic
        @IntoSet
        @Singleton
        public final Interceptor ColorUtils(Context p0, SelectedEnvironment p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            DebugResponsesInterceptor debugResponsesInterceptor = new DebugResponsesInterceptor(p0, p1.IsEnabledMessageCompanion().IsEnabledMessage());
            int i2 = FlutterError + 107;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return debugResponsesInterceptor;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final boolean ColorUtilsCompanion(Interceptor interceptor) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 85;
            FlutterError = i2 % 128;
            boolean z = interceptor instanceof CommonsBearerTokenInterceptor;
            if (i2 % 2 != 0) {
                return z;
            }
            throw null;
        }

        private static final Unit ColorUtilsCompanion(Interceptor interceptor, OkHttpClient.Builder builder) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(interceptor, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.interceptors().add(interceptor);
            List<Interceptor> listInterceptors = builder.interceptors();
            Intrinsics.checkNotNullExpressionValue(listInterceptors, "");
            CollectionsKt.removeAll((List) listInterceptors, new Function1() { // from class: br.com.xp.repository.network.NetworkModule$Companion$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 45;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    boolean z$r8$lambda$JB7VbNRAvAynAB5Ti3r1cnupt_8 = NetworkModule.Companion.$r8$lambda$JB7VbNRAvAynAB5Ti3r1cnupt_8((Interceptor) obj);
                    if (i4 == 0) {
                        Boolean.valueOf(z$r8$lambda$JB7VbNRAvAynAB5Ti3r1cnupt_8);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z$r8$lambda$JB7VbNRAvAynAB5Ti3r1cnupt_8);
                    int i5 = ColorUtilsCompanion + 79;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return boolValueOf;
                }
            });
            Unit unit = Unit.INSTANCE;
            int i2 = FlutterError + 19;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return unit;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final Retrofit IsEnabledMessage(CommonsNetworkWrapper p0, final Interceptor p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            final OkHttpClient okHttpClientIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xp.repository.network.NetworkModule$Companion$$ExternalSyntheticLambda2
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 55;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Interceptor interceptor = p1;
                    OkHttpClient.Builder builder = (OkHttpClient.Builder) obj;
                    if (i4 == 0) {
                        return NetworkModule.Companion.$r8$lambda$L3AcYGnO7PbZUk6rQngDWPHMLrg(interceptor, builder);
                    }
                    NetworkModule.Companion.$r8$lambda$L3AcYGnO7PbZUk6rQngDWPHMLrg(interceptor, builder);
                    throw null;
                }
            });
            Retrofit retrofitIsEnabledMessage = p0.IsEnabledMessage(new Function1() { // from class: br.com.xp.repository.network.NetworkModule$Companion$$ExternalSyntheticLambda3
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 5;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    OkHttpClient okHttpClient = okHttpClientIsEnabledMessageCompanion;
                    Retrofit.Builder builder = (Retrofit.Builder) obj;
                    if (i4 == 0) {
                        return NetworkModule.Companion.$r8$lambda$NzMWmF5a31dzlf6dkAtKw2AslCY(okHttpClient, builder);
                    }
                    NetworkModule.Companion.$r8$lambda$NzMWmF5a31dzlf6dkAtKw2AslCY(okHttpClient, builder);
                    throw null;
                }
            });
            int i2 = FlutterError + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return retrofitIsEnabledMessage;
        }

        private static final Unit ColorUtilsCompanion(OkHttpClient okHttpClient, Retrofit.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(okHttpClient, "");
                Intrinsics.checkNotNullParameter(builder, "");
                builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(okHttpClient, "client == null"), "factory == null");
                return Unit.INSTANCE;
            }
            Intrinsics.checkNotNullParameter(okHttpClient, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(okHttpClient, "client == null"), "factory == null");
            Unit unit = Unit.INSTANCE;
            throw null;
        }

        private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
            int i = 2 % 2;
            HCaptchaInterceptor hCaptchaInterceptor = new HCaptchaInterceptor();
            int i2 = FlutterError + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return hCaptchaInterceptor;
        }

        private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
            ICache iCache = (ICache) objArr[1];
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(iCache, "");
            BearerInterceptor bearerInterceptor = new BearerInterceptor(iCache);
            int i2 = FlutterError + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return bearerInterceptor;
        }

        private static /* synthetic */ Object ColorUtils(Object[] objArr) {
            OkHttpClient.Builder builder = (OkHttpClient.Builder) objArr[0];
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(builder, "");
            Unit unit = Unit.INSTANCE;
            int i4 = FlutterError + 45;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return unit;
            }
            throw null;
        }

        @Provides
        @Singleton
        @JvmStatic
        public final OkHttpClient IsEnabledMessage(CommonsNetworkWrapper p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            OkHttpClient okHttpClientIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xp.repository.network.NetworkModule$Companion$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 45;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitM403$r8$lambda$dx9MDVBahxaunG09Bh5Q1Ku48U = NetworkModule.Companion.m403$r8$lambda$dx9MDVBahxaunG09Bh5Q1Ku48U((OkHttpClient.Builder) obj);
                    int i5 = IsEnabledMessageCompanion + 71;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        return unitM403$r8$lambda$dx9MDVBahxaunG09Bh5Q1Ku48U;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            int i2 = IsEnabledMessageCompanion + 33;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return okHttpClientIsEnabledMessageCompanion;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "BaseUrl")
        public final String ColorUtilsCompanion(SelectedEnvironment p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strIsEnabledMessage = p0.IsEnabledMessageCompanion().IsEnabledMessage();
            int i4 = FlutterError + 51;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return strIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "BaseApigeeUrl")
        public final String IsEnabledMessage(SelectedEnvironment p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strColorUtilsCompanion = p0.IsEnabledMessageCompanion().ColorUtilsCompanion();
            int i4 = FlutterError + 69;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return strColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "FeatureManagerBaseUrl")
        public final String ColorUtils(SelectedEnvironment p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 43;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String str = (String) Environments.ColorUtilsCompanion(427552803, f.ColorUtils(), new Object[]{p0.IsEnabledMessageCompanion()}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -427552802);
            int i4 = IsEnabledMessageCompanion + 5;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "SubscriptionKey")
        public final String FlutterError(SelectedEnvironment p0) {
            String strMessages_gKt;
            int i = 2 % 2;
            int i2 = FlutterError + 75;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                strMessages_gKt = p0.IsEnabledMessageCompanion().Messages_gKt();
                int i3 = 72 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                strMessages_gKt = p0.IsEnabledMessageCompanion().Messages_gKt();
            }
            int i4 = FlutterError + 95;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return strMessages_gKt;
            }
            throw null;
        }

        @Provides
        @Singleton
        @JvmStatic
        public final Moshi FlutterError(Moshi p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            Intrinsics.checkNotNullParameter(p0, "");
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = IsEnabledMessageCompanion + 67;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return p0;
            }
            throw null;
        }

        @CommonsInterceptors
        @Provides
        @JvmStatic
        @IntoSet
        @Singleton
        public final Interceptor IsEnabledMessageCompanion() {
            return (Interceptor) ColorUtilsCompanion(f.ColorUtils(), f.ColorUtils(), 1416170588, -1416170587, new Object[]{this}, f.ColorUtils(), f.ColorUtils());
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "BearerInterceptor")
        public final Interceptor ColorUtilsCompanion(ICache p0) {
            return (Interceptor) ColorUtilsCompanion(f.ColorUtils(), f.ColorUtils(), -1176226409, 1176226411, new Object[]{this, p0}, f.ColorUtils(), f.ColorUtils());
        }

        private static final Unit IsEnabledMessage(OkHttpClient.Builder builder) {
            return (Unit) ColorUtilsCompanion(f.ColorUtils(), f.ColorUtils(), -1824538723, 1824538723, new Object[]{builder}, f.ColorUtils(), f.ColorUtils());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: $r8$lambda$dx9M-DVBahxaunG09Bh5Q1Ku48U, reason: not valid java name */
        public static /* synthetic */ Unit m403$r8$lambda$dx9MDVBahxaunG09Bh5Q1Ku48U(OkHttpClient.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Unit unit = (Unit) ColorUtilsCompanion(f.ColorUtils(), f.ColorUtils(), -1824538723, 1824538723, new Object[]{builder}, f.ColorUtils(), f.ColorUtils());
            int i4 = IsEnabledMessageCompanion + 23;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return unit;
            }
            throw null;
        }

        public static /* synthetic */ Unit $r8$lambda$NzMWmF5a31dzlf6dkAtKw2AslCY(OkHttpClient okHttpClient, Retrofit.Builder builder) {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitColorUtilsCompanion = ColorUtilsCompanion(okHttpClient, builder);
            int i4 = FlutterError + 55;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 42 / 0;
            }
            return unitColorUtilsCompanion;
        }

        public static /* synthetic */ Unit $r8$lambda$L3AcYGnO7PbZUk6rQngDWPHMLrg(Interceptor interceptor, OkHttpClient.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Unit unitColorUtilsCompanion = ColorUtilsCompanion(interceptor, builder);
            if (i3 == 0) {
                int i4 = 2 / 0;
            }
            int i5 = FlutterError + 77;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return unitColorUtilsCompanion;
            }
            throw null;
        }

        public static /* synthetic */ boolean $r8$lambda$JB7VbNRAvAynAB5Ti3r1cnupt_8(Interceptor interceptor) {
            int i = 2 % 2;
            int i2 = FlutterError + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            boolean zColorUtilsCompanion = ColorUtilsCompanion(interceptor);
            int i4 = IsEnabledMessageCompanion + 21;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return zColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CommonsNetworkWrapper commonsNetworkWrapper = (CommonsNetworkWrapper) objArr[0];
        Interceptor interceptor = (Interceptor) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessage = INSTANCE.IsEnabledMessage(commonsNetworkWrapper, interceptor);
        int i4 = ColorUtils + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofitIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Moshi moshi = (Moshi) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.FlutterError(moshi);
            throw null;
        }
        Moshi moshiFlutterError = INSTANCE.FlutterError(moshi);
        int i3 = ColorUtils + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return moshiFlutterError;
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final OkHttpClient IsEnabledMessage(CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessage(commonsNetworkWrapper);
        }
        companion.IsEnabledMessage(commonsNetworkWrapper);
        throw null;
    }

    @Provides
    @JvmStatic
    public static final Retrofit ColorUtils(CommonsNetworkWrapper commonsNetworkWrapper, Interceptor interceptor) {
        return (Retrofit) ColorUtils(-986420726, new Object[]{commonsNetworkWrapper, interceptor}, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), 986420727);
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "SubscriptionKey")
    public static final String IsEnabledMessageCompanion(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.FlutterError(selectedEnvironment);
        }
        companion.FlutterError(selectedEnvironment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final Moshi ColorUtils(Moshi moshi) {
        return (Moshi) ColorUtils(-2074293056, new Object[]{moshi}, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), 2074293056);
    }

    @CommonsInterceptors
    @Provides
    @JvmStatic
    @IntoSet
    @Singleton
    public static final Interceptor IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Interceptor) Companion.ColorUtilsCompanion(f.ColorUtils(), f.ColorUtils(), 1416170588, -1416170587, new Object[]{INSTANCE}, f.ColorUtils(), f.ColorUtils());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "FeatureManagerBaseUrl")
    public static final String ColorUtils(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtils(selectedEnvironment);
            throw null;
        }
        String strColorUtils = INSTANCE.ColorUtils(selectedEnvironment);
        int i3 = ColorUtilsCompanion + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return strColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    @CommonsInterceptors
    @Provides
    @JvmStatic
    @IntoSet
    @Singleton
    public static final Interceptor IsEnabledMessageCompanion(Context context, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorColorUtils = INSTANCE.ColorUtils(context, selectedEnvironment);
        int i4 = ColorUtils + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return interceptorColorUtils;
    }

    @CommonsInterceptors
    @Provides
    @JvmStatic
    @IntoSet
    @Singleton
    public static final Interceptor IsEnabledMessageCompanion(Application application) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtilsCompanion(application);
        }
        companion.ColorUtilsCompanion(application);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "BearerInterceptor")
    public static final Interceptor ColorUtilsCompanion(ICache iCache) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptor = (Interceptor) Companion.ColorUtilsCompanion(f.ColorUtils(), f.ColorUtils(), -1176226409, 1176226411, new Object[]{INSTANCE, iCache}, f.ColorUtils(), f.ColorUtils());
        int i4 = ColorUtils + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return interceptor;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "BaseUrl")
    public static final String ColorUtilsCompanion(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(selectedEnvironment);
        int i4 = ColorUtilsCompanion + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return strColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "BaseApigeeUrl")
    public static final String FlutterError(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = INSTANCE.IsEnabledMessage(selectedEnvironment);
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        return strIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
