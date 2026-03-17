package br.com.xp.carteira.di.navigator.push;

import br.com.xp.carteira.navigator.push.EditOrderNavigator;
import br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewNavigation;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/carteira/di/navigator/push/EditOrderNavigatorModule;", "", "<init>", "()V", "Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewNavigation;", "IsEnabledMessageCompanion", "()Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewNavigation;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class EditOrderNavigatorModule {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    public final EditOrderViewNavigation IsEnabledMessageCompanion() {
        int i = 2 % 2;
        EditOrderNavigator editOrderNavigator = new EditOrderNavigator();
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return editOrderNavigator;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
