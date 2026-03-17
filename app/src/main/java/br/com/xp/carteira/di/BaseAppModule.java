package br.com.xp.carteira.di;

import android.content.Context;
import br.com.xp.selectionfilter.SelectionView;
import br.com.xp.shared.environment.IEnvironmentConfig;
import br.com.xp.shared.repositories.model.LoginConfig;
import br.com.xp.shared.repositories.model.WhitelabelClientId;
import br.com.xp.shared.repositories.model.WhitelabelConfig;
import br.com.xpinc.credit.commons.CreditConfig;
import br.com.xpinc.login.tokenlegacy.core.di.ProvideSharedPreferences;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsInterceptors;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.config.initializer.ClientConfigInitializer;
import br.com.xpinc.riskgenius.geniusenable.BuildConfig;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfigKt;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment;
import com.squareup.moshi.Moshi;
import dagger.Module;
import dagger.Provides;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Set;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ4\u0010\b\u001a\u00020\u00122\u0013\b\u0001\u0010\r\u001a\r\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b\f0\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\b\u0010\u0013J'\u0010\u0005\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0005\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001a\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001a\u0010\u001dJ\u0017\u0010\u001a\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001a\u0010 J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\r\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$"}, d2 = {"Lbr/com/xp/carteira/di/BaseAppModule;", "", "<init>", "()V", "Lbr/com/xp/selectionfilter/SelectionView;", "FlutterError", "()Lbr/com/xp/selectionfilter/SelectionView;", "Lio/reactivex/disposables/CompositeDisposable;", "IsEnabledMessage", "()Lio/reactivex/disposables/CompositeDisposable;", "", "Lokhttp3/Interceptor;", "Lkotlin/jvm/JvmSuppressWildcards;", "p0", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "(Ljava/util/Set;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lcom/squareup/moshi/Moshi;)Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;", "(Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Lbr/com/xpinc/credit/commons/CreditConfig;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)Lbr/com/xpinc/credit/commons/CreditConfig;", "Lbr/com/xp/shared/repositories/model/WhitelabelConfig;", "()Lbr/com/xp/shared/repositories/model/WhitelabelConfig;", "Landroid/content/Context;", "Lbr/com/xpinc/login/tokenlegacy/core/di/ProvideSharedPreferences;", "(Landroid/content/Context;)Lbr/com/xpinc/login/tokenlegacy/core/di/ProvideSharedPreferences;", "Lbr/com/xp/shared/environment/IEnvironmentConfig;", "Lbr/com/xp/shared/repositories/model/LoginConfig;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xp/shared/environment/IEnvironmentConfig;)Lbr/com/xp/shared/repositories/model/LoginConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class BaseAppModule {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i4;
        int i9 = (~(i7 | i8)) | (~(i8 | i));
        int i10 = ~((~i) | i2 | i4);
        int i11 = i9 | i10;
        int i12 = (~(i | i8 | i2)) | i10;
        int i13 = i2 | i4;
        int i14 = i2 + i4 + i3 + ((-1865910757) * i6) + ((-1665280692) * i5);
        int i15 = i14 * i14;
        int i16 = ((i2 * (-906343980)) - 215482368) + ((-906343980) * i4) + (i11 * (-2063747539)) + (2063747539 * i12) + ((-2063747539) * i13) + (1324875776 * i3) + ((-1540882432) * i6) + ((-912261120) * i5) + (1566179328 * i15);
        int i17 = (i2 * (-52584228)) + 761582770 + (i4 * (-52584228)) + (i11 * 415) + (i12 * (-415)) + (i13 * 415) + (i3 * (-52583813)) + (i6 * (-195242759)) + (i5 * 1657508740) + (i15 * (-834797568));
        return i16 + ((i17 * i17) * 1251344384) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Provides
    @Named(IsEnabledMessage = "SelectionView")
    public final SelectionView FlutterError() {
        int i = 2 % 2;
        SelectionView selectionView = new SelectionView();
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 85 / 0;
        }
        return selectionView;
    }

    @Provides
    public final CompositeDisposable IsEnabledMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return compositeDisposable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @Singleton
    public final XpRiskGeniusConfig IsEnabledMessage(@CommonsInterceptors final Set<Interceptor> p0, SelectedEnvironment p1, final Moshi p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        final XpRiskGeniusEnvironment.Prod prod = new XpRiskGeniusEnvironment.Prod(p1.IsEnabledMessageCompanion().IsEnabledMessage());
        XpRiskGeniusConfig xpRiskGeniusConfigFlutterError = XpRiskGeniusConfigKt.FlutterError(new Function1() { // from class: br.com.xp.carteira.di.BaseAppModule$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$ZRbFCNonknwJe9o92UL0tsugh4s = BaseAppModule.$r8$lambda$ZRbFCNonknwJe9o92UL0tsugh4s(p2, p0, prod, (XpRiskGeniusConfig.Builder) obj);
                int i5 = ColorUtilsCompanion + 107;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$ZRbFCNonknwJe9o92UL0tsugh4s;
            }
        });
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return xpRiskGeniusConfigFlutterError;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Moshi moshi = (Moshi) objArr[0];
        Set set = (Set) objArr[1];
        XpRiskGeniusEnvironment xpRiskGeniusEnvironment = (XpRiskGeniusEnvironment) objArr[2];
        XpRiskGeniusConfig.XpRiskGeniusNetworkConfig.Builder builder = (XpRiskGeniusConfig.XpRiskGeniusNetworkConfig.Builder) objArr[3];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(set, "");
        Intrinsics.checkNotNullParameter(xpRiskGeniusEnvironment, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.ColorUtils(moshi);
        builder.IsEnabledMessage().addAll(set);
        builder.ColorUtilsCompanion(xpRiskGeniusEnvironment);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final Moshi moshi = (Moshi) objArr[0];
        final Set set = (Set) objArr[1];
        final XpRiskGeniusEnvironment xpRiskGeniusEnvironment = (XpRiskGeniusEnvironment) objArr[2];
        XpRiskGeniusConfig.Builder builder = (XpRiskGeniusConfig.Builder) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(set, "");
        Intrinsics.checkNotNullParameter(xpRiskGeniusEnvironment, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.ColorUtils();
        builder.IsEnabledMessageCompanion(XpRiskGeniusConfigKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xp.carteira.di.BaseAppModule$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$zpSx2pRCxzE0OWc65mAeteuKOxU = BaseAppModule.$r8$lambda$zpSx2pRCxzE0OWc65mAeteuKOxU(moshi, set, xpRiskGeniusEnvironment, (XpRiskGeniusConfig.XpRiskGeniusNetworkConfig.Builder) obj);
                int i5 = IsEnabledMessage + 17;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$zpSx2pRCxzE0OWc65mAeteuKOxU;
            }
        }));
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    @Provides
    @Singleton
    public final RiskGeniusModulesInitializer FlutterError(XpRiskGeniusConfig p0, IReporter p1, IAnalytics p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        ClientConfigInitializer clientConfigInitializer = new ClientConfigInitializer(p0, p1, p2);
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return clientConfigInitializer;
    }

    @Provides
    @Singleton
    public final CreditConfig ColorUtils(SelectedFlavor p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CreditConfig.Builder builder = new CreditConfig.Builder();
        builder.ColorUtils(p0.IsEnabledMessage().name());
        CreditConfig creditConfigColorUtils = builder.ColorUtils();
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return creditConfigColorUtils;
        }
        throw null;
    }

    @Provides
    public final WhitelabelConfig ColorUtils() {
        int i = 2 % 2;
        WhitelabelConfig whitelabelConfig = new WhitelabelConfig("1", false, true, new WhitelabelClientId("4Y2bIZs3HLSllyhE8IXUbycTKqaWG4MM", "aCH68MRZJn1LTAAcPS1JGC0pfOWwG6XR", "WrolsbkqC0pq5AadvL8cy1FV789SorU0"), new WhitelabelClientId("uomvhpvw4zCIBs4s7GQOKKxLCg9E1ymA", "f8IIPm47Sk1eE5kvhHOWVY8YagooTY6q", "QtM4QegNNJcwzwfB27PBtPSyt6Ij6y30"));
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
        return whitelabelConfig;
    }

    @Provides
    public final ProvideSharedPreferences ColorUtils(Context p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ProvideSharedPreferences provideSharedPreferences = new ProvideSharedPreferences(p0);
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return provideSharedPreferences;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    public final LoginConfig ColorUtilsCompanion(SelectedFlavor p0, IEnvironmentConfig p1) {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            p1.IsEnabledMessage();
            p0.IsEnabledMessage();
            Flavor flavor = Flavor.WakelockPlusApi;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        String strIsEnabledMessage = p1.IsEnabledMessage();
        String strColorUtils = p0.IsEnabledMessage() == Flavor.WakelockPlusApi ? "XP" : p0.IsEnabledMessage().ColorUtils();
        if (p0.IsEnabledMessage() == Flavor.WakelockPlusApi) {
            int i4 = ColorUtilsCompanion + 71;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            i = 1;
        } else {
            i = 0;
        }
        return new LoginConfig(strIsEnabledMessage, strColorUtils, i, p0.IsEnabledMessage() == Flavor.WakelockPlusApi);
    }

    private static final Unit ColorUtils(Moshi moshi, Set set, XpRiskGeniusEnvironment xpRiskGeniusEnvironment, XpRiskGeniusConfig.XpRiskGeniusNetworkConfig.Builder builder) {
        return (Unit) IsEnabledMessageCompanion(BuildConfig.IsEnabledMessage(), 1799366147, new Object[]{moshi, set, xpRiskGeniusEnvironment, builder}, BuildConfig.IsEnabledMessage(), -1799366147, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage());
    }

    private static final Unit IsEnabledMessage(Moshi moshi, Set set, XpRiskGeniusEnvironment xpRiskGeniusEnvironment, XpRiskGeniusConfig.Builder builder) {
        return (Unit) IsEnabledMessageCompanion(BuildConfig.IsEnabledMessage(), -1306517723, new Object[]{moshi, set, xpRiskGeniusEnvironment, builder}, BuildConfig.IsEnabledMessage(), 1306517724, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage());
    }

    public static /* synthetic */ Unit $r8$lambda$zpSx2pRCxzE0OWc65mAeteuKOxU(Moshi moshi, Set set, XpRiskGeniusEnvironment xpRiskGeniusEnvironment, XpRiskGeniusConfig.XpRiskGeniusNetworkConfig.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(BuildConfig.IsEnabledMessage(), 1799366147, new Object[]{moshi, set, xpRiskGeniusEnvironment, builder}, BuildConfig.IsEnabledMessage(), -1799366147, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage());
        int i4 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$ZRbFCNonknwJe9o92UL0tsugh4s(Moshi moshi, Set set, XpRiskGeniusEnvironment xpRiskGeniusEnvironment, XpRiskGeniusConfig.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(BuildConfig.IsEnabledMessage(), -1306517723, new Object[]{moshi, set, xpRiskGeniusEnvironment, builder}, BuildConfig.IsEnabledMessage(), 1306517724, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage());
        int i4 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
