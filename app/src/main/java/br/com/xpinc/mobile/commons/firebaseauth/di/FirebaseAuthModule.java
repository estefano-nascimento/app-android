package br.com.xpinc.mobile.commons.firebaseauth.di;

import com.google.firebase.auth.FirebaseAuth;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/firebaseauth/di/FirebaseAuthModule;", "", "<init>", "()V", "Lcom/google/firebase/auth/FirebaseAuth;", "FlutterError", "()Lcom/google/firebase/auth/FirebaseAuth;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class FirebaseAuthModule {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Provides
    @Singleton
    public final FirebaseAuth FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(FirebaseAuth.getInstance(), "");
            throw null;
        }
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseAuth, "");
        int i3 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return firebaseAuth;
    }
}
