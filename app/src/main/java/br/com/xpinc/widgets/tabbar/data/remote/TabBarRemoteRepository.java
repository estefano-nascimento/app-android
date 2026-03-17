package br.com.xpinc.widgets.tabbar.data.remote;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.widgets.tabbar.data.TabBarRepository;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.SinglesKt;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/remote/TabBarRemoteRepository;", "Lbr/com/xpinc/widgets/tabbar/data/TabBarRepository;", "Lbr/com/xpinc/widgets/tabbar/data/remote/TabBarService;", "p0", "Lio/reactivex/Scheduler;", "p1", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p2", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p3", "<init>", "(Lbr/com/xpinc/widgets/tabbar/data/remote/TabBarService;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "FlutterError", "()Lio/reactivex/Flowable;", "ColorUtilsCompanion", "Lbr/com/xpinc/widgets/tabbar/data/remote/TabBarService;", "IsEnabledMessageCompanion", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabBarRemoteRepository implements TabBarRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;
    private final CustomerCache ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TabBarService IsEnabledMessageCompanion;
    private final RemoteConfig FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    @Inject
    public TabBarRemoteRepository(TabBarService tabBarService, Scheduler scheduler, RemoteConfig remoteConfig, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(tabBarService, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.IsEnabledMessageCompanion = tabBarService;
        this.IsEnabledMessage = scheduler;
        this.FlutterError = remoteConfig;
        this.ColorUtils = customerCache;
    }

    private static final Pair ColorUtils(Throwable th) {
        Pair pair;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            pair = TuplesKt.to(Boolean.TRUE, Boolean.FALSE);
            int i3 = 9 / 0;
        } else {
            Intrinsics.checkNotNullParameter(th, "");
            pair = TuplesKt.to(Boolean.TRUE, Boolean.FALSE);
        }
        int i4 = IsEnabledMessage + 101;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
        return pair;
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = WakelockPlusApi + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.widgets.tabbar.data.TabBarRepository
    public final Flowable<TabBarList> FlutterError() {
        int i = 2 % 2;
        final RemoteConfig remoteConfig = this.FlutterError;
        final String str = "is_tab_products_enabled";
        final String str2 = "Could not possible get remote config is_tab_products_enabled";
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.widgets.tabbar.data.remote.TabBarRemoteRepository$loadItems$$inlined$getSingle$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Boolean call() throws Exception {
                Boolean boolFromJson;
                int i2 = 2 % 2;
                try {
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        boolFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean(str));
                    } else {
                        Object obj = null;
                        if (!(!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE)))) {
                            int i3 = IsEnabledMessage + 33;
                            IsEnabledMessageCompanion = i3 % 128;
                            if (i3 % 2 != 0) {
                                remoteConfig.IsEnabledMessageCompanion().getLong(str);
                                obj.hashCode();
                                throw null;
                            }
                            remoteConfig.IsEnabledMessageCompanion().getLong(str);
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                            int i4 = IsEnabledMessage + 117;
                            IsEnabledMessageCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            remoteConfig.IsEnabledMessageCompanion().getDouble(str);
                            int i6 = IsEnabledMessage + 111;
                            IsEnabledMessageCompanion = i6 % 128;
                            int i7 = i6 % 2;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                            remoteConfig.IsEnabledMessageCompanion().getString(str);
                        } else {
                            String string = remoteConfig.IsEnabledMessageCompanion().getString(str);
                            Intrinsics.checkNotNullExpressionValue(string, "");
                            try {
                                boolFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                            } catch (Exception unused) {
                                boolFromJson = 0;
                            }
                        }
                        boolFromJson = 0;
                    }
                    if (boolFromJson != 0) {
                        return boolFromJson;
                    }
                    throw new Exception(str2);
                } catch (Exception unused2) {
                    throw new Exception(str2);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        final RemoteConfig remoteConfig2 = this.FlutterError;
        final String str3 = "is_wl_tab_bar_enabled";
        final String str4 = "Could not possible get remote config is_wl_tab_bar_enabled";
        Single singleFromCallable2 = Single.fromCallable(new Callable() { // from class: br.com.xpinc.widgets.tabbar.data.remote.TabBarRemoteRepository$loadItems$$inlined$getSingle$2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0 */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Boolean] */
            /* JADX WARN: Type inference failed for: r3v5 */
            /* JADX WARN: Type inference failed for: r3v6 */
            /* JADX WARN: Type inference failed for: r3v7 */
            /* JADX WARN: Type inference failed for: r3v8 */
            @Override // java.util.concurrent.Callable
            public final Boolean call() throws Exception {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                try {
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
                    Boolean boolFromJson = 0;
                    boolFromJson = 0;
                    boolFromJson = 0;
                    boolFromJson = 0;
                    boolFromJson = 0;
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        int i5 = IsEnabledMessage + 51;
                        ColorUtilsCompanion = i5 % 128;
                        if (i5 % 2 != 0) {
                            Boolean.valueOf(remoteConfig2.IsEnabledMessageCompanion().getBoolean(str3));
                            throw null;
                        }
                        boolFromJson = Boolean.valueOf(remoteConfig2.IsEnabledMessageCompanion().getBoolean(str3));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        int i6 = IsEnabledMessage + 47;
                        ColorUtilsCompanion = i6 % 128;
                        if (i6 % 2 != 0) {
                            remoteConfig2.IsEnabledMessageCompanion().getLong(str3);
                            int i7 = 19 / 0;
                        } else {
                            remoteConfig2.IsEnabledMessageCompanion().getLong(str3);
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        remoteConfig2.IsEnabledMessageCompanion().getDouble(str3);
                    } else if (!(!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class)))) {
                        remoteConfig2.IsEnabledMessageCompanion().getString(str3);
                    } else {
                        String string = remoteConfig2.IsEnabledMessageCompanion().getString(str3);
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        try {
                            boolFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                        } catch (Exception unused) {
                        }
                    }
                    if (boolFromJson != 0) {
                        return boolFromJson;
                    }
                    throw new Exception(str4);
                } catch (Exception unused2) {
                    throw new Exception(str4);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable2, "");
        Single singleOnErrorReturn = SinglesKt.zipWith(singleFromCallable, singleFromCallable2).onErrorReturn(new Function() { // from class: br.com.xpinc.widgets.tabbar.data.remote.TabBarRemoteRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Pair pairColorUtilsCompanion = TabBarRemoteRepository.ColorUtilsCompanion((Throwable) obj);
                int i5 = ColorUtils + 79;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return pairColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.widgets.tabbar.data.remote.TabBarRemoteRepository$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = TabBarRemoteRepository.IsEnabledMessage(this.ColorUtilsCompanion, (Pair) obj);
                int i5 = ColorUtils + 89;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable<TabBarList> flowable = singleOnErrorReturn.flatMap(new Function() { // from class: br.com.xpinc.widgets.tabbar.data.remote.TabBarRemoteRepository$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    TabBarRemoteRepository.IsEnabledMessageCompanion(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessageCompanion = TabBarRemoteRepository.IsEnabledMessageCompanion(function1, obj);
                int i4 = ColorUtilsCompanion + 69;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        }).subscribeOn(this.IsEnabledMessage).toFlowable();
        Intrinsics.checkNotNullExpressionValue(flowable, "");
        int i2 = IsEnabledMessage + 61;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return flowable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(TabBarRemoteRepository tabBarRemoteRepository, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarRemoteRepository, "");
        Intrinsics.checkNotNullParameter(pair, "");
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        Boolean bool = (Boolean) pair.component2();
        TabBarService tabBarService = tabBarRemoteRepository.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue2 = bool.booleanValue();
        Customer customerColorUtils = tabBarRemoteRepository.ColorUtils.ColorUtils();
        boolean z = false;
        if (customerColorUtils != null) {
            int i4 = WakelockPlusApi + 119;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0 ? !customerColorUtils.isCoOwner() : !customerColorUtils.isCoOwner()) {
                int i5 = IsEnabledMessage + 111;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                z = true;
            }
        }
        return tabBarService.ColorUtilsCompanion(zBooleanValue, zBooleanValue2, z);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/remote/TabBarRemoteRepository$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessage + 67;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(TabBarRemoteRepository tabBarRemoteRepository, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(tabBarRemoteRepository, pair);
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(tabBarRemoteRepository, pair);
        int i3 = WakelockPlusApi + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSourceColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(th);
            throw null;
        }
        Pair pairColorUtils = ColorUtils(th);
        int i3 = IsEnabledMessage + 27;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return pairColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i3 = IsEnabledMessage + 95;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtilsCompanion;
    }
}
