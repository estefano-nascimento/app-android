package br.com.xpinc.mobile.commons.analytics.di;

import android.app.Application;
import com.google.firebase.analytics.FirebaseAnalytics;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/di/FirebaseAnalyticsModule;", "", "<init>", "()V", "Landroid/app/Application;", "p0", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "ColorUtilsCompanion", "(Landroid/app/Application;)Lcom/google/firebase/analytics/FirebaseAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class FirebaseAnalyticsModule {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Provides
    @Singleton
    public final FirebaseAnalytics ColorUtilsCompanion(Application p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullExpressionValue(FirebaseAnalytics.getInstance(p0), "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(p0);
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "");
        int i3 = IsEnabledMessage + 33;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return firebaseAnalytics;
        }
        obj.hashCode();
        throw null;
    }
}
