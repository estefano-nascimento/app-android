package br.com.xp.carteira.splash.data.repository.warnings;

import android.content.SharedPreferences;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r"}, d2 = {"Lbr/com/xp/carteira/splash/data/repository/warnings/WarningConfigImpl;", "Lbr/com/xp/carteira/splash/data/repository/warnings/WarningConfig;", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Landroid/content/SharedPreferences;)V", "Lio/reactivex/Single;", "", "getSharingWarningAcknowledgement", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "setSharingWarningAcknowledged", "()Lio/reactivex/Completable;", "Landroid/content/SharedPreferences;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WarningConfigImpl implements WarningConfig {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    public static final String KEY_SHARING_WARNING_ACKNOWLEDGEMENT_PREF = "key_inv_sharing_warning_acknowledgement_pref";
    private final SharedPreferences sharedPreferences;

    @Inject
    public WarningConfigImpl(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.sharedPreferences = sharedPreferences;
    }

    @Override // br.com.xp.carteira.splash.data.repository.warnings.WarningConfig
    public final Single<Integer> getSharingWarningAcknowledgement() {
        int i = 2 % 2;
        Single<Integer> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xp.carteira.splash.data.repository.warnings.WarningConfigImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 3;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Integer num$r8$lambda$c1qD2DekHoM8ip6LElg9qSxa3YQ = WarningConfigImpl.$r8$lambda$c1qD2DekHoM8ip6LElg9qSxa3YQ(this.f$0);
                int i5 = ColorUtilsCompanion + 119;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 86 / 0;
                }
                return num$r8$lambda$c1qD2DekHoM8ip6LElg9qSxa3YQ;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final Integer getSharingWarningAcknowledgement$lambda$0(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(warningConfigImpl, "");
        } else {
            Intrinsics.checkNotNullParameter(warningConfigImpl, "");
        }
        Integer numValueOf = Integer.valueOf(warningConfigImpl.sharedPreferences.getInt(KEY_SHARING_WARNING_ACKNOWLEDGEMENT_PREF, 0));
        int i3 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return numValueOf;
    }

    @Override // br.com.xp.carteira.splash.data.repository.warnings.WarningConfig
    public final Completable setSharingWarningAcknowledged() {
        int i = 2 % 2;
        Completable completableFromAction = Completable.fromAction(new Action() { // from class: br.com.xp.carteira.splash.data.repository.warnings.WarningConfigImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WarningConfigImpl.m88$r8$lambda$8BAH_VvqATnm8QRQhX507XIsdU(this.f$0);
                int i5 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "");
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return completableFromAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/carteira/splash/data/repository/warnings/WarningConfigImpl$Companion;", "", "<init>", "()V", "", "KEY_SHARING_WARNING_ACKNOWLEDGEMENT_PREF", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final void setSharingWarningAcknowledged$lambda$2(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(warningConfigImpl, "");
        int i4 = warningConfigImpl.sharedPreferences.getInt(KEY_SHARING_WARNING_ACKNOWLEDGEMENT_PREF, 0);
        SharedPreferences.Editor editorEdit = warningConfigImpl.sharedPreferences.edit();
        editorEdit.putInt(KEY_SHARING_WARNING_ACKNOWLEDGEMENT_PREF, i4 + 1);
        editorEdit.apply();
        int i5 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    static {
        int i = FlutterError + 31;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Integer $r8$lambda$c1qD2DekHoM8ip6LElg9qSxa3YQ(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer sharingWarningAcknowledgement$lambda$0 = getSharingWarningAcknowledgement$lambda$0(warningConfigImpl);
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sharingWarningAcknowledgement$lambda$0;
    }

    /* JADX INFO: renamed from: $r8$lambda$8BAH_VvqAT-nm8QRQhX507XIsdU, reason: not valid java name */
    public static /* synthetic */ void m88$r8$lambda$8BAH_VvqATnm8QRQhX507XIsdU(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        setSharingWarningAcknowledged$lambda$2(warningConfigImpl);
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
