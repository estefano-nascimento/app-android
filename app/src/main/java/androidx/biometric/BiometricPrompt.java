package androidx.biometric;

import android.security.identity.IdentityCredential;
import android.security.identity.PresentationSession;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStoreOwner;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public class BiometricPrompt {
    public FragmentManager IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;

    public static abstract class AuthenticationCallback {
        public void ColorUtils() {
        }

        public void FlutterError(int i, CharSequence charSequence) {
        }

        public void FlutterError(AuthenticationResult authenticationResult) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface AuthenticationError {
    }

    public static class CryptoObject {
        final IdentityCredential ColorUtils;
        final Cipher ColorUtilsCompanion;
        final Mac FlutterError;
        final PresentationSession IsEnabledMessage;
        final Signature IsEnabledMessageCompanion;

        public CryptoObject(Signature signature) {
            this.IsEnabledMessageCompanion = signature;
            this.ColorUtilsCompanion = null;
            this.FlutterError = null;
            this.ColorUtils = null;
            this.IsEnabledMessage = null;
        }

        public CryptoObject(Cipher cipher) {
            this.IsEnabledMessageCompanion = null;
            this.ColorUtilsCompanion = cipher;
            this.FlutterError = null;
            this.ColorUtils = null;
            this.IsEnabledMessage = null;
        }

        public CryptoObject(Mac mac) {
            this.IsEnabledMessageCompanion = null;
            this.ColorUtilsCompanion = null;
            this.FlutterError = mac;
            this.ColorUtils = null;
            this.IsEnabledMessage = null;
        }

        public CryptoObject(IdentityCredential identityCredential) {
            this.IsEnabledMessageCompanion = null;
            this.ColorUtilsCompanion = null;
            this.FlutterError = null;
            this.ColorUtils = identityCredential;
            this.IsEnabledMessage = null;
        }

        public CryptoObject(PresentationSession presentationSession) {
            this.IsEnabledMessageCompanion = null;
            this.ColorUtilsCompanion = null;
            this.FlutterError = null;
            this.ColorUtils = null;
            this.IsEnabledMessage = presentationSession;
        }
    }

    public static class AuthenticationResult {
        final CryptoObject IsEnabledMessage;
        final int IsEnabledMessageCompanion;

        AuthenticationResult(CryptoObject cryptoObject, int i) {
            this.IsEnabledMessage = cryptoObject;
            this.IsEnabledMessageCompanion = i;
        }
    }

    public static class PromptInfo {
        final CharSequence ColorUtils;
        final boolean ColorUtilsCompanion;
        final int FlutterError;
        final CharSequence IsEnabledMessage;
        final boolean IsEnabledMessageCompanion;
        final CharSequence ToggleMessage;
        final CharSequence WakelockPlusApi;

        public static class Builder {
            public CharSequence Messages_gKt = null;
            public CharSequence ToggleMessageCompanion = null;
            public CharSequence IsEnabledMessage = null;
            public CharSequence IsEnabledMessageCompanion = null;
            public boolean ColorUtils = true;
            public boolean FlutterError = false;
            public int ColorUtilsCompanion = 0;
        }

        public PromptInfo(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z, boolean z2, int i) {
            this.WakelockPlusApi = charSequence;
            this.ToggleMessage = charSequence2;
            this.ColorUtils = charSequence3;
            this.IsEnabledMessage = charSequence4;
            this.ColorUtilsCompanion = z;
            this.IsEnabledMessageCompanion = z2;
            this.FlutterError = i;
        }
    }

    static class ResetCallbackObserver implements DefaultLifecycleObserver {
        private final WeakReference<BiometricViewModel> ColorUtils;

        @Override // androidx.view.DefaultLifecycleObserver
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            if (this.ColorUtils.get() != null) {
                this.ColorUtils.get().WakelockPlusApiCompanion = null;
            }
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        }
    }

    public BiometricPrompt(FragmentActivity fragmentActivity, AuthenticationCallback authenticationCallback) {
        if (fragmentActivity == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (authenticationCallback == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        BiometricViewModel biometricViewModel = (BiometricViewModel) new ViewModelProvider(fragmentActivity).get(BiometricViewModel.class);
        this.IsEnabledMessageCompanion = true;
        this.IsEnabledMessage = supportFragmentManager;
        biometricViewModel.WakelockPlusApiCompanion = authenticationCallback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00da, code lost:
    
        if (r7 == 0) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(androidx.biometric.BiometricPrompt.PromptInfo r7, androidx.biometric.BiometricPrompt.CryptoObject r8) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.biometric.BiometricPrompt.ColorUtilsCompanion(androidx.biometric.BiometricPrompt$PromptInfo, androidx.biometric.BiometricPrompt$CryptoObject):void");
    }

    static BiometricViewModel IsEnabledMessage(Fragment fragment, boolean z) {
        ViewModelStoreOwner activity = z ? fragment.getActivity() : null;
        if (activity == null) {
            activity = fragment.getParentFragment();
        }
        if (activity == null) {
            throw new IllegalStateException("view model not found");
        }
        return (BiometricViewModel) new ViewModelProvider(activity).get(BiometricViewModel.class);
    }

    public static BiometricFragment IsEnabledMessage(FragmentManager fragmentManager) {
        return (BiometricFragment) fragmentManager.findFragmentByTag("androidx.biometric.BiometricFragment");
    }
}
