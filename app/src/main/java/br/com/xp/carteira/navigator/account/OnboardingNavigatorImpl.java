package br.com.xp.carteira.navigator.account;

import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/carteira/navigator/account/OnboardingNavigatorImpl;", "Lbr/com/xp/carteira/navigator/account/OnboardingNavigator;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "p1", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p2", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)V", "Landroid/app/Activity;", "", "IsEnabledMessageCompanion", "(Landroid/app/Activity;)V", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "FlutterError", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OnboardingNavigatorImpl implements OnboardingNavigator {
    private static final Set<Flavor> ColorUtils = SetsKt.setOf((Object[]) new Flavor[]{Flavor.WakelockPlusApiCompanioncodec2, Flavor.ToggleMessage, Flavor.ColorUtils});
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SelectedFlavor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FlutterCrossingManager FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessage;

    public OnboardingNavigatorImpl(FirebaseRemoteConfig firebaseRemoteConfig, FlutterCrossingManager flutterCrossingManager, SelectedFlavor selectedFlavor) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        this.IsEnabledMessage = firebaseRemoteConfig;
        this.FlutterError = flutterCrossingManager;
        this.IsEnabledMessageCompanion = selectedFlavor;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    @Override // br.com.xp.carteira.navigator.account.OnboardingNavigator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(android.app.Activity r10) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            java.util.Set<br.com.xpinc.mobile.commons.flavor.Flavor> r2 = br.com.xp.carteira.navigator.account.OnboardingNavigatorImpl.ColorUtils
            br.com.xpinc.mobile.commons.flavor.SelectedFlavor r3 = r9.IsEnabledMessageCompanion
            br.com.xpinc.mobile.commons.flavor.Flavor r3 = r3.IsEnabledMessage()
            boolean r2 = r2.contains(r3)
            r3 = 1
            if (r2 == r3) goto L4c
            int r2 = br.com.xp.carteira.navigator.account.OnboardingNavigatorImpl.WakelockPlusApi
            int r2 = r2 + 53
            int r3 = r2 % 128
            br.com.xp.carteira.navigator.account.OnboardingNavigatorImpl.ToggleMessage = r3
            int r2 = r2 % r0
            r3 = 2131952549(0x7f1303a5, float:1.9541544E38)
            if (r2 != 0) goto L36
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r2 = r9.IsEnabledMessage
            java.lang.String r3 = r10.getString(r3)
            boolean r2 = r2.getBoolean(r3)
            r3 = 83
            int r3 = r3 / 0
            if (r2 != 0) goto L4c
            goto L42
        L36:
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r2 = r9.IsEnabledMessage
            java.lang.String r3 = r10.getString(r3)
            boolean r2 = r2.getBoolean(r3)
            if (r2 != 0) goto L4c
        L42:
            br.com.xp.main.v2.main.presentation.MainActivity$Companion_ r1 = br.com.xp.main.v2.main.presentation.MainActivity.INSTANCE
            r1 = r10
            android.content.Context r1 = (android.content.Context) r1
            android.content.Intent r1 = br.com.xp.main.v2.main.presentation.MainActivity.Companion.ColorUtilsCompanion(r1)
            goto L64
        L4c:
            br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager r2 = r9.FlutterError
            r3 = r10
            android.content.Context r3 = (android.content.Context) r3
            r4 = 2131953372(0x7f1306dc, float:1.9543213E38)
            java.lang.String r4 = r10.getString(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            r5 = 0
            r6 = 0
            r7 = 12
            r8 = 0
            android.content.Intent r1 = br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager.DefaultImpls.buildIntent$default(r2, r3, r4, r5, r6, r7, r8)
        L64:
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            r1.addFlags(r2)
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r1.addFlags(r2)
            r10.finishAffinity()
            r10.startActivity(r1)
            int r10 = br.com.xp.carteira.navigator.account.OnboardingNavigatorImpl.ToggleMessage
            int r10 = r10 + 49
            int r1 = r10 % 128
            br.com.xp.carteira.navigator.account.OnboardingNavigatorImpl.WakelockPlusApi = r1
            int r10 = r10 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.navigator.account.OnboardingNavigatorImpl.IsEnabledMessageCompanion(android.app.Activity):void");
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xp/carteira/navigator/account/OnboardingNavigatorImpl$Companion;", "", "<init>", "()V", "", "Lbr/com/xpinc/mobile/commons/flavor/Flavor;", "ColorUtils", "Ljava/util/Set;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 7;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static final /* synthetic */ Set access$getALLOWED_FOR_JOURNEY$cp() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
