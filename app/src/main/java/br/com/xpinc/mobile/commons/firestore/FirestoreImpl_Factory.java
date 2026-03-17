package br.com.xpinc.mobile.commons.firestore;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class FirestoreImpl_Factory implements Factory<FirestoreImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<FirebaseAuth> FlutterError;
    private final Provider<FirebaseFirestore> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirestoreImpl firestoreImplColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
        return firestoreImplColorUtils;
    }

    private FirestoreImpl_Factory(Provider<FirebaseFirestore> provider, Provider<FirebaseAuth> provider2) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
    }

    private FirestoreImpl ColorUtils() {
        int i = 2 % 2;
        FirestoreImpl firestoreImpl = new FirestoreImpl(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return firestoreImpl;
    }

    public static FirestoreImpl_Factory ColorUtils(Provider<FirebaseFirestore> provider, Provider<FirebaseAuth> provider2) {
        int i = 2 % 2;
        FirestoreImpl_Factory firestoreImpl_Factory = new FirestoreImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return firestoreImpl_Factory;
    }
}
