package br.com.xp.push.shoppingCart.domain.repository;

import br.com.xp.notificationcenter.NotificationCenter;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.notificationcenter.domain.model.XPAnswers;
import br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart;
import br.com.xp.push.shoppingCart.data.service.ShoppingCartService;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n0\u00110\u000b2\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a"}, d2 = {"Lbr/com/xp/push/shoppingCart/domain/repository/ShoppingCartRepositoryImpl;", "Lbr/com/xp/push/shoppingCart/domain/repository/ShoppingCartRepository;", "Lbr/com/xp/notificationcenter/NotificationCenter;", "p0", "Lbr/com/xp/push/shoppingCart/data/service/ShoppingCartService;", "p1", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p2", "<init>", "(Lbr/com/xp/notificationcenter/NotificationCenter;Lbr/com/xp/push/shoppingCart/data/service/ShoppingCartService;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/push/shoppingCart/data/model/XPPushShoppingCart;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "Lkotlin/Pair;", "", "(Lbr/com/xp/notificationcenter/domain/model/XPAnswers;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xp/notificationcenter/NotificationCenter;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xp/push/shoppingCart/data/service/ShoppingCartService;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShoppingCartRepositoryImpl implements ShoppingCartRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final NotificationCenter IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ShoppingCartService IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RemoteConfig ColorUtilsCompanion;

    @Inject
    public ShoppingCartRepositoryImpl(NotificationCenter notificationCenter, ShoppingCartService shoppingCartService, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(notificationCenter, "");
        Intrinsics.checkNotNullParameter(shoppingCartService, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessage = notificationCenter;
        this.IsEnabledMessageCompanion = shoppingCartService;
        this.ColorUtilsCompanion = remoteConfig;
    }

    @Override // br.com.xp.push.shoppingCart.domain.repository.ShoppingCartRepository
    public final Single<Response<XPPushShoppingCart>> FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.IsEnabledMessageCompanion.ColorUtils(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 38 / 0;
        return this.IsEnabledMessageCompanion.ColorUtils(p0);
    }

    @Override // br.com.xp.push.shoppingCart.domain.repository.ShoppingCartRepository
    public final Single<Pair<Integer, String>> FlutterError(XPAnswers p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CentralVersion.Companion companion = CentralVersion.INSTANCE;
        RemoteConfig remoteConfig = this.ColorUtilsCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
        Object objFromJson = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getBoolean("notification_center_apim_version");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            int i2 = FlutterError + 81;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            remoteConfig.IsEnabledMessageCompanion().getLong("notification_center_apim_version");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            int i4 = IsEnabledMessageCompanion + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            remoteConfig.IsEnabledMessageCompanion().getDouble("notification_center_apim_version");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            int i6 = FlutterError + 39;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            remoteConfig.IsEnabledMessageCompanion().getString("notification_center_apim_version");
        } else {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("notification_center_apim_version");
                Intrinsics.checkNotNullExpressionValue(string, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(Integer.class).lenient().fromJson(string);
            } catch (Exception unused) {
            }
        }
        Integer num = (Integer) objFromJson;
        return NotificationCenter.IsEnabledMessage(p0, CentralVersion.Companion.IsEnabledMessageCompanion(num != null ? num.intValue() : 2));
    }
}
