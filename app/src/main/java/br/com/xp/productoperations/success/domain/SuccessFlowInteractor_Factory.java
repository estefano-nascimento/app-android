package br.com.xp.productoperations.success.domain;

import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SuccessFlowInteractor_Factory implements Factory<SuccessFlowInteractor> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<SharedPreferences> ColorUtilsCompanion;
    private final Provider<FirebaseRemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SuccessFlowInteractor successFlowInteractorColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 11 / 0;
        }
        return successFlowInteractorColorUtils;
    }

    private SuccessFlowInteractor ColorUtils() {
        int i = 2 % 2;
        SuccessFlowInteractor successFlowInteractor = new SuccessFlowInteractor(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return successFlowInteractor;
        }
        throw null;
    }
}
