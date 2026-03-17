package br.com.xpinc.mobile.commons.firestore.di;

import com.google.firebase.firestore.FirebaseFirestore;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class FirestoreModule_ProvidesFirestoreInstanceFactory implements Factory<FirebaseFirestore> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final FirestoreModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        FirebaseFirestore firebaseFirestoreColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return firebaseFirestoreColorUtilsCompanion;
    }

    private FirestoreModule_ProvidesFirestoreInstanceFactory(FirestoreModule firestoreModule) {
        this.FlutterError = firestoreModule;
    }

    private FirebaseFirestore ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FirebaseFirestore firebaseFirestoreColorUtils = ColorUtils(this.FlutterError);
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return firebaseFirestoreColorUtils;
    }

    public static FirestoreModule_ProvidesFirestoreInstanceFactory FlutterError(FirestoreModule firestoreModule) {
        int i = 2 % 2;
        FirestoreModule_ProvidesFirestoreInstanceFactory firestoreModule_ProvidesFirestoreInstanceFactory = new FirestoreModule_ProvidesFirestoreInstanceFactory(firestoreModule);
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 30 / 0;
        }
        return firestoreModule_ProvidesFirestoreInstanceFactory;
    }

    private static FirebaseFirestore ColorUtils(FirestoreModule firestoreModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FirebaseFirestore firebaseFirestore = (FirebaseFirestore) Preconditions.IsEnabledMessage(firestoreModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return firebaseFirestore;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
