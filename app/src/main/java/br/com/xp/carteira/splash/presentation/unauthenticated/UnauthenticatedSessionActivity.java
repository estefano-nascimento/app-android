package br.com.xp.carteira.splash.presentation.unauthenticated;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.rico.mobile.R;
import br.com.xp.carteira.databinding.ActivityUnauthenticatedSessionBinding;
import br.com.xp.carteira.databinding.UnauthenticatedSessionBottomSheetBinding;
import br.com.xp.shared.extensions.StringExtensionsKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.xpinc.soma.bottomnavigation.SomaBottomSheetDialog;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u001b\u0010\u0016\u001a\u00020\u00118CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\""}, d2 = {"Lbr/com/xp/carteira/splash/presentation/unauthenticated/UnauthenticatedSessionActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onInit", "setupBottomSheet", "setupObservers", "navigateToSplash", "Lbr/com/xp/carteira/splash/presentation/unauthenticated/UnauthenticatedSessionViewModel;", "viewModel$delegate", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "getViewModel", "()Lbr/com/xp/carteira/splash/presentation/unauthenticated/UnauthenticatedSessionViewModel;", "viewModel", "Lbr/com/xp/carteira/databinding/ActivityUnauthenticatedSessionBinding;", "binding", "Lbr/com/xp/carteira/databinding/ActivityUnauthenticatedSessionBinding;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "Landroid/view/View;", "bottomSheetWarning", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "Lbr/com/xp/carteira/databinding/UnauthenticatedSessionBottomSheetBinding;", "bottomSheetBinding$delegate", "Lkotlin/Lazy;", "getBottomSheetBinding", "()Lbr/com/xp/carteira/databinding/UnauthenticatedSessionBottomSheetBinding;", "bottomSheetBinding", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UnauthenticatedSessionActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static long IsEnabledMessage = 0;
    public static final String UNAUTHORIZED_SESSION = "unauthorized_session";
    public static final String URL = "url";
    private ActivityUnauthenticatedSessionBinding binding;

    /* JADX INFO: renamed from: bottomSheetBinding$delegate, reason: from kotlin metadata */
    private final Lazy bottomSheetBinding = LazyKt.lazy(new Function0() { // from class: br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            UnauthenticatedSessionBottomSheetBinding unauthenticatedSessionBottomSheetBinding$r8$lambda$MEgiXttLpgiwK2EZIKRQY97Vm6c = UnauthenticatedSessionActivity.$r8$lambda$MEgiXttLpgiwK2EZIKRQY97Vm6c(this.f$0);
            int i4 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 83 / 0;
            }
            return unauthenticatedSessionBottomSheetBinding$r8$lambda$MEgiXttLpgiwK2EZIKRQY97Vm6c;
        }
    });
    private SomaBottomSheetDialog<View> bottomSheetWarning;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final ViewModelDelegate viewModel;
    private static final byte[] $$c = {Ascii.US, 10, 97, -60};
    private static final int $$d = 6;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {32, 44, -39, Ascii.ESC, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 171;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, byte r7, int r8) {
        /*
            int r6 = r6 * 4
            int r0 = r6 + 1
            int r7 = r7 + 4
            int r8 = r8 * 4
            int r8 = r8 + 109
            byte[] r1 = br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r4 = r6
            r8 = r7
            r3 = r2
            goto L2a
        L15:
            r3 = r2
            r5 = r8
            r8 = r7
            r7 = r5
        L19:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            int r8 = r8 + 1
            int r3 = r3 + 1
            r4 = r1[r8]
        L2a:
            int r7 = r7 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.$$e(short, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.$$a
            int r1 = 25 - r8
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r6 = r6 + 4
            byte[] r1 = new byte[r1]
            int r8 = 24 - r8
            r2 = 0
            if (r0 != 0) goto L15
            r7 = r6
            r4 = r8
            r3 = r2
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L23:
            int r6 = r6 + 1
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r5
        L2c:
            int r4 = -r4
            int r6 = r6 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.a(byte, byte, int, java.lang.Object[]):void");
    }

    public UnauthenticatedSessionActivity() {
        final UnauthenticatedSessionActivity unauthenticatedSessionActivity = this;
        this.viewModel = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(UnauthenticatedSessionViewModel.class), unauthenticatedSessionActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 11;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = unauthenticatedSessionActivity.getVmFactory();
                int i4 = IsEnabledMessageCompanion + 85;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 7;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryInvoke = invoke();
                int i4 = FlutterError + 39;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryInvoke;
            }
        });
    }

    static {
        FlutterError = 0;
        IsEnabledMessage();
        $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(UnauthenticatedSessionActivity.class, "viewModel", "getViewModel()Lbr/com/xp/carteira/splash/presentation/unauthenticated/UnauthenticatedSessionViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ColorUtils + 61;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 78 / 0;
        }
    }

    private final UnauthenticatedSessionViewModel getViewModel() {
        ViewModelDelegate viewModelDelegate;
        UnauthenticatedSessionActivity unauthenticatedSessionActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.viewModel;
            unauthenticatedSessionActivity = this;
            kProperty = $$delegatedProperties[1];
        } else {
            viewModelDelegate = this.viewModel;
            unauthenticatedSessionActivity = this;
            kProperty = $$delegatedProperties[0];
        }
        return (UnauthenticatedSessionViewModel) viewModelDelegate.FlutterError(unauthenticatedSessionActivity, kProperty);
    }

    private final UnauthenticatedSessionBottomSheetBinding getBottomSheetBinding() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        UnauthenticatedSessionBottomSheetBinding unauthenticatedSessionBottomSheetBinding = (UnauthenticatedSessionBottomSheetBinding) this.bottomSheetBinding.getValue();
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
        return unauthenticatedSessionBottomSheetBinding;
    }

    private static final UnauthenticatedSessionBottomSheetBinding bottomSheetBinding_delegate$lambda$0(UnauthenticatedSessionActivity unauthenticatedSessionActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(unauthenticatedSessionActivity, "");
        UnauthenticatedSessionBottomSheetBinding unauthenticatedSessionBottomSheetBindingColorUtilsCompanion = UnauthenticatedSessionBottomSheetBinding.ColorUtilsCompanion(unauthenticatedSessionActivity.getLayoutInflater());
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unauthenticatedSessionBottomSheetBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(savedInstanceState);
        this.binding = ActivityUnauthenticatedSessionBinding.ColorUtils(getLayoutInflater());
        if (Build.VERSION.SDK_INT != 26) {
            int i4 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            setRequestedOrientation(1);
        }
        ActivityUnauthenticatedSessionBinding activityUnauthenticatedSessionBinding = this.binding;
        if (activityUnauthenticatedSessionBinding == null) {
            int i6 = ColorUtilsCompanion + 17;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityUnauthenticatedSessionBinding = null;
        }
        setContentView(activityUnauthenticatedSessionBinding.ColorUtils());
        onInit(getIntent());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(intent, "");
            super.onNewIntent(intent);
            onInit(intent);
            int i3 = 34 / 0;
        } else {
            Intrinsics.checkNotNullParameter(intent, "");
            super.onNewIntent(intent);
            onInit(intent);
        }
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void onInit(android.content.Intent r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            if (r5 == 0) goto L24
            android.net.Uri r1 = r5.getData()
            if (r1 == 0) goto L24
            int r2 = br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.ColorUtilsCompanion
            int r2 = r2 + 109
            int r3 = r2 % 128
            br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L1f
            java.lang.String r1 = r1.getHost()
            r2 = 48
            int r2 = r2 / 0
            goto L25
        L1f:
            java.lang.String r1 = r1.getHost()
            goto L25
        L24:
            r1 = 0
        L25:
            r2 = 2131952355(0x7f1302e3, float:1.954115E38)
            java.lang.String r2 = r4.getString(r2)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ 1
            if (r1 == 0) goto L6b
            br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionViewModel r1 = r4.getViewModel()
            if (r5 == 0) goto L51
            int r2 = br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.ColorUtilsCompanion
            int r2 = r2 + 103
            int r3 = r2 % 128
            br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            android.net.Uri r5 = r5.getData()
            if (r5 == 0) goto L51
            java.lang.String r0 = "url"
            java.lang.String r5 = r5.getQueryParameter(r0)
            if (r5 != 0) goto L53
        L51:
            java.lang.String r5 = ""
        L53:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "unauthorized_session: "
            r0.<init>(r2)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r1.logUnauthorizedSession(r5)
            r4.setupObservers()
            r4.setupBottomSheet()
            return
        L6b:
            r4.navigateToSplash()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.onInit(android.content.Intent):void");
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i3 = toggleMessage.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b - 1);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf("", "") + 56295), Color.red(0) + 1480, (ViewConfiguration.getLongPressTimeout() >> 16) + 36, -1078681797, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i3] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() ^ (IsEnabledMessage ^ (-6171705376137800136L));
                Object[] objArr3 = {toggleMessage, toggleMessage};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.normalizeMetaState(0), 703 - View.resolveSize(0, 0), ((byte) KeyEvent.getModifierMetaStateMask()) + 36, 15601263, false, $$e(b3, b4, (byte) (-b4)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i4 = $11 + 117;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            Object[] objArr4 = {toggleMessage, toggleMessage};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-77753429);
            if (objColorUtils3 == null) {
                byte b5 = (byte) 0;
                byte b6 = (byte) (b5 - 1);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) Gravity.getAbsoluteGravity(0, 0), AndroidCharacter.getMirror('0') + 655, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 35, 15601263, false, $$e(b5, b6, (byte) (-b6)), new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            int i6 = $10 + 55;
            $11 = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 / 5;
            }
        }
        String str = new String(cArr2);
        int i8 = $11 + 95;
        $10 = i8 % 128;
        if (i8 % 2 == 0) {
            objArr[0] = str;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void setupBottomSheet$lambda$2$lambda$1(br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity r4, android.view.View r5) {
        /*
            r5 = 2
            int r0 = r5 % r5
            int r0 = br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.ColorUtilsCompanion
            int r0 = r0 + 47
            int r1 = r0 % 128
            br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.IsEnabledMessageCompanion = r1
            int r0 = r0 % r5
            r1 = 0
            java.lang.String r2 = ""
            if (r0 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            com.xpinc.soma.bottomnavigation.SomaBottomSheetDialog<android.view.View> r0 = r4.bottomSheetWarning
            r3 = 43
            int r3 = r3 / 0
            if (r0 != 0) goto L28
            goto L24
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            com.xpinc.soma.bottomnavigation.SomaBottomSheetDialog<android.view.View> r0 = r4.bottomSheetWarning
            if (r0 != 0) goto L28
        L24:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r1
        L28:
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto L50
            com.xpinc.soma.bottomnavigation.SomaBottomSheetDialog<android.view.View> r0 = r4.bottomSheetWarning
            if (r0 != 0) goto L45
            int r0 = br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.IsEnabledMessageCompanion
            int r0 = r0 + 77
            int r3 = r0 % 128
            br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.ColorUtilsCompanion = r3
            int r0 = r0 % r5
            if (r0 != 0) goto L41
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L46
        L41:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            throw r1
        L45:
            r1 = r0
        L46:
            r1.dismiss()
            br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionViewModel r4 = r4.getViewModel()
            r4.unlockAndNavigateToSplash()
        L50:
            int r4 = br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.ColorUtilsCompanion
            int r4 = r4 + 13
            int r0 = r4 % 128
            br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.IsEnabledMessageCompanion = r0
            int r4 = r4 % r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity.setupBottomSheet$lambda$2$lambda$1(br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity, android.view.View):void");
    }

    private final void setupBottomSheet() {
        int i = 2 % 2;
        if (this.bottomSheetWarning == null) {
            SomaBottomSheetDialog.Builder builder = new SomaBottomSheetDialog.Builder();
            ConstraintLayout constraintLayoutIsEnabledMessageCompanion = getBottomSheetBinding().IsEnabledMessageCompanion();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessageCompanion, "");
            ConstraintLayout constraintLayout = constraintLayoutIsEnabledMessageCompanion;
            Intrinsics.checkNotNullParameter(constraintLayout, "");
            builder.FlutterError = constraintLayout;
            this.bottomSheetWarning = builder.ColorUtils(this);
            int i2 = IsEnabledMessageCompanion + 65;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 / 5;
            }
        }
        SomaBottomSheetDialog<View> somaBottomSheetDialog = this.bottomSheetWarning;
        SomaBottomSheetDialog<View> somaBottomSheetDialog2 = null;
        if (somaBottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaBottomSheetDialog = null;
        }
        if (somaBottomSheetDialog.isShowing()) {
            return;
        }
        UnauthenticatedSessionBottomSheetBinding bottomSheetBinding = getBottomSheetBinding();
        bottomSheetBinding.IsEnabledMessageCompanion.setText(getString(R.string.entry_authentication_session_title));
        bottomSheetBinding.FlutterError.setText(getString(R.string.entry_authentication_session_description));
        bottomSheetBinding.ColorUtilsCompanion.setText(getString(R.string.entry_authentication_session_continue_button));
        bottomSheetBinding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 111;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                UnauthenticatedSessionActivity.m102$r8$lambda$apxQpxp71JV6EuZjCfKPe5RSOg(this.f$0, view);
                if (i6 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        SomaBottomSheetDialog<View> somaBottomSheetDialog3 = this.bottomSheetWarning;
        if (somaBottomSheetDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaBottomSheetDialog3 = null;
        }
        somaBottomSheetDialog3.setCancelable(false);
        SomaBottomSheetDialog<View> somaBottomSheetDialog4 = this.bottomSheetWarning;
        if (somaBottomSheetDialog4 == null) {
            int i4 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                throw null;
            }
        } else {
            somaBottomSheetDialog2 = somaBottomSheetDialog4;
        }
        somaBottomSheetDialog2.show();
    }

    private final void setupObservers() {
        int i = 2 % 2;
        getViewModel().getGoToSplash().observe(this, new SafeObserver(new Function1() { // from class: br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                UnauthenticatedSessionActivity unauthenticatedSessionActivity = this.f$0;
                Boolean bool = (Boolean) obj;
                if (i4 == 0) {
                    return UnauthenticatedSessionActivity.$r8$lambda$q_VqIhGKB14Ix7EQNYhWoo45WJc(unauthenticatedSessionActivity, bool);
                }
                UnauthenticatedSessionActivity.$r8$lambda$q_VqIhGKB14Ix7EQNYhWoo45WJc(unauthenticatedSessionActivity, bool);
                throw null;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit setupObservers$lambda$3(UnauthenticatedSessionActivity unauthenticatedSessionActivity, Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(unauthenticatedSessionActivity, "");
        if (!(!bool.booleanValue())) {
            int i2 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                unauthenticatedSessionActivity.navigateToSplash();
                int i3 = 23 / 0;
            } else {
                unauthenticatedSessionActivity.navigateToSplash();
            }
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit navigateToSplash$lambda$4(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void navigateToSplash() {
        int i = 2 % 2;
        SomaBottomSheetDialog<View> somaBottomSheetDialog = this.bottomSheetWarning;
        if (somaBottomSheetDialog != null) {
            SomaBottomSheetDialog<View> somaBottomSheetDialog2 = null;
            if (somaBottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaBottomSheetDialog = null;
            }
            if (somaBottomSheetDialog.isShowing()) {
                SomaBottomSheetDialog<View> somaBottomSheetDialog3 = this.bottomSheetWarning;
                if (somaBottomSheetDialog3 == null) {
                    int i2 = ColorUtilsCompanion + 11;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    somaBottomSheetDialog2 = somaBottomSheetDialog3;
                }
                somaBottomSheetDialog2.dismiss();
            }
        }
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.FlutterError(StringExtensionsKt.IsEnabledMessage(FlutterDeeplinkHandlerImpl.SPLASH_DEEP_LINK), (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 27;
                FlutterError = i5 % 128;
                Intent intent = (Intent) obj;
                if (i5 % 2 != 0) {
                    UnauthenticatedSessionActivity.$r8$lambda$f4KfWWgBn8jYNutwI_d5UuPxtzo(intent);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$f4KfWWgBn8jYNutwI_d5UuPxtzo = UnauthenticatedSessionActivity.$r8$lambda$f4KfWWgBn8jYNutwI_d5UuPxtzo(intent);
                int i6 = FlutterError + 85;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unit$r8$lambda$f4KfWWgBn8jYNutwI_d5UuPxtzo;
            }
        }), this);
        finish();
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b"}, d2 = {"Lbr/com/xp/carteira/splash/presentation/unauthenticated/UnauthenticatedSessionActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "newIntent", "(Landroid/content/Context;)Landroid/content/Intent;", "", "UNAUTHORIZED_SESSION", "Ljava/lang/String;", "URL"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public final Intent newIntent(Context context) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intent intent = new Intent(context, (Class<?>) UnauthenticatedSessionActivity.class);
            int i2 = FlutterError + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i;
        int i2 = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
            int defaultSize = View.getDefaultSize(0, 0) + 872;
            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
            byte[] bArr = $$a;
            byte b = bArr[8];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, defaultSize, tapTimeout, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 55896, new char[]{26061, 49081, 53566, 60079, 3119, 8610, 31530, 40159, 46619, 52108, 60748, 1718, 22545, 32224, 38754, 43260, 49777, 59332, 14694, 21218, 29779, 35280}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_for_pattern).substring(26, 27).length() + 55290, new char[]{26057, 45627, 51771, 57901, 14899, 21038, 27178, 33315, 55825, 61982, 2574, 8721, 31233, 37502, 43635}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf2 = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
            int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 873;
            int scrollDefaultDelay = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[12], bArr2[18], bArr2[23], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf2, iLastIndexOf, scrollDefaultDelay, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                int i3 = 872 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[0], bArr3[11], bArr3[7], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, i3, iMakeMeasureSpec, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboardHidden;
            int i7 = ~i6;
            int i8 = (-772642228) + (((~((-809107577) | i7)) | (~((-346482957) | i6))) * (-370)) + (((~(i6 | (-809107577))) | (~(i7 | (-346482957))) | (-884926845)) * (-370)) + 2105082634;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            i = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 41489, new char[]{26054, 51182, 8604, 33700, 60686, 20335, 43295, 2871, 29907, 54969, 12449, 37460, 64635, 24095, 47139, 58828}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_error_user_canceled).substring(11, 12).codePointAt(0) + 38561, new char[]{26053, 62217, 18507, 41345, 16092, 37888, 60766, 31378, 54252, 10500, 34389, 8079, 29923, 49678, 23366, 45190}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1180494835};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1189, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1184466508, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int iMyPid = 872 - (Process.myPid() >> 22);
                    int iLastIndexOf2 = TextUtils.lastIndexOf("", '0', 0) + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[0], bArr4[11], bArr4[7], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, iMyPid, iLastIndexOf2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TextUtils.lastIndexOf("", '0', 0) + 1), (ViewConfiguration.getFadingEdgeLength() >> 16) + 1090, View.resolveSize(0, 0) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    int i11 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0');
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[0], bArr5[11], bArr5[7], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), i11, iIndexOf, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(55930 - TextUtils.lastIndexOf("", '0', 0), new char[]{26061, 49081, 53566, 60079, 3119, 8610, 31530, 40159, 46619, 52108, 60748, 1718, 22545, 32224, 38754, 43260, 49777, 59332, 14694, 21218, 29779, 35280}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((Process.myTid() >> 22) + 55291, new char[]{26057, 45627, 51771, 57901, 14899, 21038, 27178, 33315, 55825, 61982, 2574, 8721, 31233, 37502, 43635}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        int touchSlop = 872 - (ViewConfiguration.getTouchSlop() >> 8);
                        int longPressTimeout = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[12], bArr6[18], bArr6[23], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, touchSlop, longPressTimeout, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                        int i12 = 872 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        int i13 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        byte[] bArr7 = $$a;
                        byte b3 = bArr7[8];
                        byte b4 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, b4, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, i12, i13, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i14 = IsEnabledMessageCompanion + 65;
                    ColorUtilsCompanion = i14 % 128;
                    i = 2;
                    int i15 = i14 % 2;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i16 = ((int[]) objArr[3])[0];
        int i17 = ((int[]) objArr[i])[0];
        if (i17 != i16) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            int[] iArr = new int[i17];
            int i18 = i17 - 1;
            iArr[i18] = 1;
            Toast.makeText((Context) null, iArr[((i17 * i18) % 2) - 1], 1).show();
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i19 = ((int[]) objArr[0])[0];
            int i20 = ((int[]) objArr[2])[0];
            int i21 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int i22 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().mcc;
            int i23 = ~i22;
            int i24 = (~((-135945540) | i23)) | 134351937;
            int i25 = ~(i22 | 1021238595);
            int i26 = i19 + ((i24 | i25) * (-252)) + 652540288 + ((i25 | (~(i23 | (-1593603)))) * 252);
            int i27 = (i26 << 13) ^ i26;
            int i28 = i27 ^ (i27 >>> 17);
            ((int[]) objArr18[0])[0] = i28 ^ (i28 << 5);
            return;
        }
        int i29 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i29 % 128;
        int i30 = i29 % i;
        Object[] objArr19 = new Object[4];
        objArr19[0] = new int[1];
        objArr19[i] = new int[]{i};
        objArr19[3] = new int[]{i};
        int i31 = ((int[]) objArr[0])[0];
        int i32 = ((int[]) objArr[i])[0];
        int i33 = ((int[]) objArr[3])[0];
        objArr19[1] = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i34 = ~iIdentityHashCode;
        int i35 = i31 + 706175316 + (((~((-1011462693) | i34)) | (-144127841) | (~(1011462692 | iIdentityHashCode))) * (-564)) + ((~(iIdentityHashCode | (-9831745))) * 1128) + (((~((-144127841) | i34)) | (-1021294437)) * 564);
        int i36 = (i35 << 13) ^ i35;
        int i37 = i36 ^ (i36 >>> 17);
        ((int[]) objArr19[0])[0] = i37 ^ (i37 << 5);
    }

    static void IsEnabledMessage() {
        IsEnabledMessage = 3873622125179990932L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: instrumented$0$setupBottomSheet$--V, reason: not valid java name */
    private static /* synthetic */ void m103instrumented$0$setupBottomSheet$V(UnauthenticatedSessionActivity unauthenticatedSessionActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            setupBottomSheet$lambda$2$lambda$1(unauthenticatedSessionActivity, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$q_VqIhGKB14Ix7EQNYhWoo45WJc(UnauthenticatedSessionActivity unauthenticatedSessionActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = setupObservers$lambda$3(unauthenticatedSessionActivity, bool);
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$f4KfWWgBn8jYNutwI_d5UuPxtzo(Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitNavigateToSplash$lambda$4 = navigateToSplash$lambda$4(intent);
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return unitNavigateToSplash$lambda$4;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$apxQpxp71JV6EuZjC-fKPe5RSOg, reason: not valid java name */
    public static /* synthetic */ void m102$r8$lambda$apxQpxp71JV6EuZjCfKPe5RSOg(UnauthenticatedSessionActivity unauthenticatedSessionActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m103instrumented$0$setupBottomSheet$V(unauthenticatedSessionActivity, view);
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ UnauthenticatedSessionBottomSheetBinding $r8$lambda$MEgiXttLpgiwK2EZIKRQY97Vm6c(UnauthenticatedSessionActivity unauthenticatedSessionActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            bottomSheetBinding_delegate$lambda$0(unauthenticatedSessionActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UnauthenticatedSessionBottomSheetBinding unauthenticatedSessionBottomSheetBindingBottomSheetBinding_delegate$lambda$0 = bottomSheetBinding_delegate$lambda$0(unauthenticatedSessionActivity);
        int i3 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unauthenticatedSessionBottomSheetBindingBottomSheetBinding_delegate$lambda$0;
    }
}
