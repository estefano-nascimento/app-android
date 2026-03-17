package br.com.xpinc.widgets.tabbar.domain;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.widgets.tabbar.data.model.ModalPendency;
import br.com.xpinc.widgets.tabbar.data.model.TabBarItem;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.data.personaldata.PersonalDataRepository;
import br.com.xpinc.widgets.tabbar.decorator.TabBarDecorator;
import br.com.xpinc.widgets.tabbar.domain.model.TabBar;
import br.com.xpinc.widgets.tabbar.domain.model.TabBarNavigation;
import com.qualtrics.digital.SamplingUtil;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\f\u0012\b\u0012\u0006*\u00020\u00070\u00070\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0003\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u001bJ\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0014\u0010$\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/domain/TabBarInteractorImpl;", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarInteractor;", "Lbr/com/xpinc/widgets/tabbar/decorator/TabBarDecorator;", "p0", "", "Lbr/com/xpinc/widgets/tabbar/domain/model/TabBarNavigation;", "p1", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "p2", "Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataRepository;", "p3", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p4", "<init>", "(Lbr/com/xpinc/widgets/tabbar/decorator/TabBarDecorator;Ljava/util/List;Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataRepository;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "Lio/reactivex/Flowable;", "IsEnabledMessage", "()Lio/reactivex/Flowable;", "", "Lio/reactivex/Single;", "", "FlutterError", "(I)Lio/reactivex/Single;", "Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;", "ColorUtilsCompanion", "(Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;)Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "Messages_gKt", "Lbr/com/xpinc/widgets/tabbar/decorator/TabBarDecorator;", "ColorUtils", "Ljava/util/List;", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataRepository;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabBarInteractorImpl implements TabBarInteractor {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TabBarList IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PersonalDataRepository FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<TabBarNavigation> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RemoteConfig ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ModalPendency WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final TabBarDecorator ColorUtils;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = (~(i7 | i5)) | i;
        int i9 = ~i;
        int i10 = ~(i7 | i9);
        int i11 = ~i5;
        int i12 = i10 | (~(i9 | i11));
        int i13 = (~(i5 | i9)) | (~(i7 | i11));
        int i14 = i3 + i + i6 + (417615942 * i2) + (566850886 * i4);
        int i15 = i14 * i14;
        int i16 = ((-370608051) * i3) + 147849216 + ((-2147356519) * i) + (i8 * 1776748468) + (i12 * 1776748468) + (1776748468 * i13) + (1406140416 * i6) + ((-354418688) * i2) + ((-85983232) * i4) + ((-608960512) * i15);
        int i17 = (i3 * (-1357469509)) + 140661806 + (i * (-1357469617)) + (i8 * 108) + (i12 * 108) + (i13 * 108) + (i6 * (-1357469401)) + (i2 * 1137340586) + (i4 * 304092074) + (i15 * 1282146304);
        int i18 = i16 + (i17 * i17 * 1158414336);
        return i18 != 1 ? i18 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public TabBarInteractorImpl(TabBarDecorator tabBarDecorator, List<TabBarNavigation> list, TabBarList tabBarList, PersonalDataRepository personalDataRepository, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(tabBarDecorator, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(tabBarList, "");
        Intrinsics.checkNotNullParameter(personalDataRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.ColorUtils = tabBarDecorator;
        this.IsEnabledMessage = list;
        this.IsEnabledMessageCompanion = tabBarList;
        this.FlutterError = personalDataRepository;
        this.ColorUtilsCompanion = remoteConfig;
        this.WakelockPlusApiCompanion = new ModalPendency("Fechar", "Seu cadastro está incompleto", "Para continuar investindo, precisamos de algumas informações cadastrais adicionais. Clique aqui e em menos de 2 min o processo será concluído.", "Concluir cadastro", "appxpinvestimentos://personal-info");
    }

    private static final TabBarList IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        TabBarList tabBarList = (TabBarList) function1.invoke(obj);
        int i3 = ToggleMessage + 49;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return tabBarList;
        }
        obj2.hashCode();
        throw null;
    }

    private static final TabBarList FlutterError(TabBarInteractorImpl tabBarInteractorImpl, TabBarList tabBarList) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarInteractorImpl, "");
        Intrinsics.checkNotNullParameter(tabBarList, "");
        TabBarList tabBarListFlutterError = FlutterError(tabBarList);
        int i4 = ToggleMessage + 45;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
        return tabBarListFlutterError;
    }

    private static final TabBarList FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (TabBarList) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final TabBarList ColorUtilsCompanion(TabBarInteractorImpl tabBarInteractorImpl, TabBarList tabBarList) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(tabBarInteractorImpl, "");
            Intrinsics.checkNotNullParameter(tabBarList, "");
            tabBarInteractorImpl.ColorUtilsCompanion(tabBarList);
            throw null;
        }
        Intrinsics.checkNotNullParameter(tabBarInteractorImpl, "");
        Intrinsics.checkNotNullParameter(tabBarList, "");
        TabBarList tabBarListColorUtilsCompanion = tabBarInteractorImpl.ColorUtilsCompanion(tabBarList);
        int i3 = ToggleMessage + 81;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return tabBarListColorUtilsCompanion;
        }
        throw null;
    }

    private static final TabBarList WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        TabBarList tabBarList = (TabBarList) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 27;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return tabBarList;
        }
        throw null;
    }

    @Override // br.com.xpinc.widgets.tabbar.domain.TabBarInteractor
    public final Flowable<TabBarList> IsEnabledMessage() {
        int i = 2 % 2;
        Flowable<TabBarList> flowableFlutterError = this.ColorUtils.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.widgets.tabbar.domain.TabBarInteractorImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TabBarList tabBarList = (TabBarList) TabBarInteractorImpl.ColorUtils(new Object[]{this.ColorUtilsCompanion, (TabBarList) obj}, 1804203858, SamplingUtil.IsEnabledMessage(), -1804203858, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
                int i5 = FlutterError + 107;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return tabBarList;
            }
        };
        Flowable<R> map = flowableFlutterError.map(new Function() { // from class: br.com.xpinc.widgets.tabbar.domain.TabBarInteractorImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TabBarList tabBarListColorUtilsCompanion = TabBarInteractorImpl.ColorUtilsCompanion(function1, obj);
                int i5 = FlutterError + 103;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return tabBarListColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.widgets.tabbar.domain.TabBarInteractorImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TabBarList tabBarList = (TabBarList) TabBarInteractorImpl.ColorUtils(new Object[]{this.ColorUtils, (TabBarList) obj}, -207008713, SamplingUtil.IsEnabledMessage(), 207008714, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
                int i5 = FlutterError + 69;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return tabBarList;
            }
        };
        Flowable map2 = map.map(new Function() { // from class: br.com.xpinc.widgets.tabbar.domain.TabBarInteractorImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TabBarList tabBarListIsEnabledMessage = TabBarInteractorImpl.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessage + 41;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return tabBarListIsEnabledMessage;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.widgets.tabbar.domain.TabBarInteractorImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    TabBarInteractorImpl.IsEnabledMessageCompanion(this.FlutterError, (TabBarList) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                TabBarList tabBarListIsEnabledMessageCompanion = TabBarInteractorImpl.IsEnabledMessageCompanion(this.FlutterError, (TabBarList) obj);
                int i4 = ColorUtilsCompanion + 57;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return tabBarListIsEnabledMessageCompanion;
            }
        };
        Flowable<TabBarList> map3 = map2.map(new Function() { // from class: br.com.xpinc.widgets.tabbar.domain.TabBarInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TabBarList tabBarListColorUtils = TabBarInteractorImpl.ColorUtils(function13, obj);
                int i5 = ColorUtils + 29;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 44 / 0;
                }
                return tabBarListColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map3, "");
        int i2 = ToggleMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 71 / 0;
        }
        return map3;
    }

    private static final TabBarList WakelockPlusApi(TabBarInteractorImpl tabBarInteractorImpl, TabBarList tabBarList) {
        TabBarList tabBarListIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(tabBarInteractorImpl, "");
            Intrinsics.checkNotNullParameter(tabBarList, "");
            tabBarListIsEnabledMessageCompanion = tabBarInteractorImpl.IsEnabledMessageCompanion(tabBarList);
            int i3 = 67 / 0;
        } else {
            Intrinsics.checkNotNullParameter(tabBarInteractorImpl, "");
            Intrinsics.checkNotNullParameter(tabBarList, "");
            tabBarListIsEnabledMessageCompanion = tabBarInteractorImpl.IsEnabledMessageCompanion(tabBarList);
        }
        int i4 = ToggleMessage + 105;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return tabBarListIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.widgets.tabbar.domain.TabBarInteractor
    public final Single<Boolean> FlutterError(int p0) {
        Object objFromJson;
        Object next;
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = this.IsEnabledMessage.iterator();
        while (true) {
            objFromJson = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            int i4 = ToggleMessage + 51;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                ((TabBarNavigation) it.next()).getId();
                objFromJson.hashCode();
                throw null;
            }
            next = it.next();
            if (((TabBarNavigation) next).getId() == p0) {
                break;
            }
        }
        TabBarNavigation tabBarNavigation = (TabBarNavigation) next;
        TabBar item = tabBarNavigation != null ? tabBarNavigation.getItem() : null;
        if (item != TabBar.EXCHANGE && item != TabBar.PRODUCTS) {
            Single<Boolean> singleJust = Single.just(Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(singleJust, "");
            return singleJust;
        }
        RemoteConfig remoteConfig = this.ColorUtilsCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i5 = ToggleMessageCompanion + 67;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("modal_pendencies_enabled"));
                objFromJson.hashCode();
                throw null;
            }
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("modal_pendencies_enabled"));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getLong("modal_pendencies_enabled");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getDouble("modal_pendencies_enabled");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            int i6 = ToggleMessageCompanion + 95;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            remoteConfig.IsEnabledMessageCompanion().getString("modal_pendencies_enabled");
        } else {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("modal_pendencies_enabled");
                Intrinsics.checkNotNullExpressionValue(string, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
            } catch (Exception unused) {
            }
        }
        if (!Intrinsics.areEqual(objFromJson, Boolean.FALSE)) {
            return this.FlutterError.ColorUtilsCompanion();
        }
        Single<Boolean> singleJust2 = Single.just(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(singleJust2, "");
        return singleJust2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dd A[PHI: r2 r4
      0x00dd: PHI (r2v17 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig) = 
      (r2v15 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
      (r2v19 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
     binds: [B:27:0x00db, B:24:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r4v14 kotlin.reflect.KClass) = (r4v13 kotlin.reflect.KClass), (r4v16 kotlin.reflect.KClass) binds: [B:27:0x00db, B:24:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014c A[PHI: r2
      0x014c: PHI (r2v16 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig) = 
      (r2v15 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
      (r2v19 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
     binds: [B:27:0x00db, B:24:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r9) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.widgets.tabbar.domain.TabBarInteractorImpl.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final TabBarList ColorUtilsCompanion(TabBarList p0) {
        int i = 2 % 2;
        TabBarList tabBarList = new TabBarList(CollectionsKt.take(p0.getItems(), 5));
        if (!(!tabBarList.getItems().isEmpty())) {
            tabBarList = null;
        }
        if (tabBarList == null) {
            int i2 = ToggleMessage + 19;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            tabBarList = this.IsEnabledMessageCompanion;
        }
        int i4 = ToggleMessage + 81;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
        return tabBarList;
    }

    private final TabBarList IsEnabledMessageCompanion(TabBarList p0) {
        int i = 2 % 2;
        List<TabBarItem> items = p0.getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            TabBarItem tabBarItem = (TabBarItem) obj;
            List<TabBarNavigation> list = this.IsEnabledMessage;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i2 = ToggleMessage + 11;
                ToggleMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    arrayList2.add(Integer.valueOf(((TabBarNavigation) it.next()).getItem().getId()));
                    throw null;
                }
                arrayList2.add(Integer.valueOf(((TabBarNavigation) it.next()).getItem().getId()));
            }
            if (arrayList2.contains(Integer.valueOf(tabBarItem.getItem().getId()))) {
                int i3 = ToggleMessage + 55;
                ToggleMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    arrayList.add(obj);
                    throw null;
                }
                arrayList.add(obj);
            }
        }
        return new TabBarList(arrayList);
    }

    private static TabBarList FlutterError(TabBarList p0) {
        Object next;
        int i = 2 % 2;
        List<TabBarItem> items = p0.getItems();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            int i2 = ToggleMessageCompanion + 5;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                next = it.next();
                int i3 = 23 / 0;
                if (!(!((TabBarItem) next).isIncluded())) {
                    arrayList.add(next);
                }
            } else {
                next = it.next();
                if (((TabBarItem) next).isIncluded()) {
                    arrayList.add(next);
                }
            }
        }
        TabBarList tabBarList = new TabBarList(arrayList);
        int i4 = ToggleMessageCompanion + 53;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return tabBarList;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TabBarInteractorImpl tabBarInteractorImpl = (TabBarInteractorImpl) objArr[0];
        TabBarList tabBarList = (TabBarList) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListColorUtilsCompanion = ColorUtilsCompanion(tabBarInteractorImpl, tabBarList);
        int i4 = ToggleMessage + 123;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return tabBarListColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TabBarInteractorImpl tabBarInteractorImpl = (TabBarInteractorImpl) objArr[0];
        TabBarList tabBarList = (TabBarList) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListFlutterError = FlutterError(tabBarInteractorImpl, tabBarList);
        int i4 = ToggleMessage + 101;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return tabBarListFlutterError;
    }

    @Override // br.com.xpinc.widgets.tabbar.domain.TabBarInteractor
    public final ModalPendency IsEnabledMessageCompanion() {
        return (ModalPendency) ColorUtils(new Object[]{this}, -420312352, SamplingUtil.IsEnabledMessage(), 420312354, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ TabBarList ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ToggleMessage + 71;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return tabBarListIsEnabledMessageCompanion;
    }

    public static /* synthetic */ TabBarList ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = ToggleMessage + 1;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return tabBarListWakelockPlusApi;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ TabBarList ColorUtils(TabBarInteractorImpl tabBarInteractorImpl, TabBarList tabBarList) {
        return (TabBarList) ColorUtils(new Object[]{tabBarInteractorImpl, tabBarList}, 1804203858, SamplingUtil.IsEnabledMessage(), -1804203858, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ TabBarList IsEnabledMessage(TabBarInteractorImpl tabBarInteractorImpl, TabBarList tabBarList) {
        return (TabBarList) ColorUtils(new Object[]{tabBarInteractorImpl, tabBarList}, -207008713, SamplingUtil.IsEnabledMessage(), 207008714, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ TabBarList IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListFlutterError = FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 87 / 0;
        }
        int i5 = ToggleMessageCompanion + 71;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return tabBarListFlutterError;
    }

    public static /* synthetic */ TabBarList IsEnabledMessageCompanion(TabBarInteractorImpl tabBarInteractorImpl, TabBarList tabBarList) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListWakelockPlusApi = WakelockPlusApi(tabBarInteractorImpl, tabBarList);
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        return tabBarListWakelockPlusApi;
    }
}
