package br.com.xp.push.pendingItem.fragments.editOrder.domain;

import android.content.SharedPreferences;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class EditOrderViewInteractor_Factory implements Factory<EditOrderViewInteractor> {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private final Provider<EditOrderViewContract.IRepository> ColorUtils;
    private final Provider<FirebaseRemoteConfig> ColorUtilsCompanion;
    private final Provider<String> FlutterError;
    private final Provider<SharedPreferences> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewInteractor editOrderViewInteractorFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 103;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return editOrderViewInteractorFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private EditOrderViewInteractor FlutterError() {
        int i = 2 % 2;
        EditOrderViewInteractor editOrderViewInteractor = new EditOrderViewInteractor(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = Messages_gKt + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return editOrderViewInteractor;
    }
}
