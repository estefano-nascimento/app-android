package br.com.xpinc.mobile.commons.firebaseauth;

import com.google.firebase.auth.FirebaseAuth;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FirebaseAuthImpl_Factory implements Factory<FirebaseAuthImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<FirebaseAuth> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FirebaseAuthImpl firebaseAuthImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return firebaseAuthImplIsEnabledMessageCompanion;
    }

    private FirebaseAuthImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FirebaseAuthImpl firebaseAuthImpl = new FirebaseAuthImpl(this.IsEnabledMessage.get());
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return firebaseAuthImpl;
    }
}
