package br.com.xpinc.mobile.commons.firebaseauth.di;

import com.google.firebase.auth.FirebaseAuth;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAuthModule_ProvidesFirebaseAuthFactory implements Factory<FirebaseAuth> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final FirebaseAuthModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirebaseAuth firebaseAuthIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return firebaseAuthIsEnabledMessage;
    }

    private FirebaseAuthModule_ProvidesFirebaseAuthFactory(FirebaseAuthModule firebaseAuthModule) {
        this.FlutterError = firebaseAuthModule;
    }

    private FirebaseAuth IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.FlutterError);
        }
        int i3 = 84 / 0;
        return ColorUtilsCompanion(this.FlutterError);
    }

    public static FirebaseAuthModule_ProvidesFirebaseAuthFactory IsEnabledMessage(FirebaseAuthModule firebaseAuthModule) {
        int i = 2 % 2;
        FirebaseAuthModule_ProvidesFirebaseAuthFactory firebaseAuthModule_ProvidesFirebaseAuthFactory = new FirebaseAuthModule_ProvidesFirebaseAuthFactory(firebaseAuthModule);
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return firebaseAuthModule_ProvidesFirebaseAuthFactory;
        }
        throw null;
    }

    private static FirebaseAuth ColorUtilsCompanion(FirebaseAuthModule firebaseAuthModule) {
        FirebaseAuth firebaseAuth;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(firebaseAuthModule.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            firebaseAuth = (FirebaseAuth) objIsEnabledMessage;
            int i4 = 59 / 0;
        } else {
            firebaseAuth = (FirebaseAuth) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return firebaseAuth;
    }
}
