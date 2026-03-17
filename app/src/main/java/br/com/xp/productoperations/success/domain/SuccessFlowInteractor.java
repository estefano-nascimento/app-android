package br.com.xp.productoperations.success.domain;

import android.content.SharedPreferences;
import br.com.xp.productoperations.success.domain.SuccessFlowContract;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r"}, d2 = {"Lbr/com/xp/productoperations/success/domain/SuccessFlowInteractor;", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IInteractor;", "Landroid/content/SharedPreferences;", "p0", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p1", "<init>", "(Landroid/content/SharedPreferences;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "", "ColorUtils", "()V", "ColorUtilsCompanion", "Landroid/content/SharedPreferences;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessFlowInteractor implements SuccessFlowContract.IInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessageCompanion;
    private final SharedPreferences ColorUtilsCompanion;

    @Inject
    public SuccessFlowInteractor(SharedPreferences sharedPreferences, FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.ColorUtilsCompanion = sharedPreferences;
        this.IsEnabledMessageCompanion = firebaseRemoteConfig;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/success/domain/SuccessFlowInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.productoperations.success.domain.SuccessFlowContract.IInteractor
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences.Editor editorEdit = this.ColorUtilsCompanion.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
        editorEdit.remove("last_portfolio_update");
        editorEdit.apply();
        int i4 = FlutterError + 109;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
