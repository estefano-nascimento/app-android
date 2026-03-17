package br.com.xp.carteira.eventbus;

import android.content.Context;
import br.com.xp.notificationdata.data.NotificationCache;
import br.com.xp.push.router.NotificationRouter;
import br.com.xpinc.mobile.commons.session.eventbus.Eventbus;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class CustomApplicationFlutterEventbusImpl_Factory implements Factory<CustomApplicationFlutterEventbusImpl> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final Provider<NotificationCache> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Eventbus> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Context> IsEnabledMessageCompanion;
    private final Provider<NotificationRouter> ToggleMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CustomApplicationFlutterEventbusImpl customApplicationFlutterEventbusImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessageCompanion + 49;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return customApplicationFlutterEventbusImplColorUtilsCompanion;
        }
        throw null;
    }

    private CustomApplicationFlutterEventbusImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        CustomApplicationFlutterEventbusImpl customApplicationFlutterEventbusImpl = new CustomApplicationFlutterEventbusImpl(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.ToggleMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = Messages_gKt + 63;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 53 / 0;
        }
        return customApplicationFlutterEventbusImpl;
    }
}
