package br.com.xpinc.mobile.commons.firestore.di;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreSettings;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/firestore/di/FirestoreModule;", "", "<init>", "()V", "Lcom/google/firebase/firestore/FirebaseFirestore;", "ColorUtils", "()Lcom/google/firebase/firestore/FirebaseFirestore;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class FirestoreModule {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    @Singleton
    public final FirebaseFirestore ColorUtils() {
        int i = 2 % 2;
        FirebaseFirestoreSettings firebaseFirestoreSettingsBuild = new FirebaseFirestoreSettings.Builder().setPersistenceEnabled(false).build();
        Intrinsics.checkNotNullExpressionValue(firebaseFirestoreSettingsBuild, "");
        FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseFirestore, "");
        firebaseFirestore.setFirestoreSettings(firebaseFirestoreSettingsBuild);
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return firebaseFirestore;
    }
}
