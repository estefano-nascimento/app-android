package androidx.biometric.auth;

import android.os.Handler;
import android.os.Looper;
import androidx.biometric.BiometricFragment;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.BiometricViewModel;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
class AuthPromptUtils {
    private AuthPromptUtils() {
    }

    static class AuthPromptWrapper implements AuthPrompt {
        private final WeakReference<BiometricPrompt> ColorUtils;

        @Override // androidx.biometric.auth.AuthPrompt
        public final void IsEnabledMessageCompanion() {
            FragmentManager fragmentManager;
            BiometricFragment biometricFragmentIsEnabledMessage;
            if (this.ColorUtils.get() == null || (fragmentManager = this.ColorUtils.get().IsEnabledMessage) == null || (biometricFragmentIsEnabledMessage = BiometricPrompt.IsEnabledMessage(fragmentManager)) == null) {
                return;
            }
            biometricFragmentIsEnabledMessage.IsEnabledMessage(3);
        }
    }

    static class DefaultExecutor implements Executor {
        private final Handler FlutterError = new Handler(Looper.getMainLooper());

        DefaultExecutor() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.FlutterError.post(runnable);
        }
    }

    static class AuthenticationCallbackWrapper extends BiometricPrompt.AuthenticationCallback {
        private final WeakReference<BiometricViewModel> ColorUtils;
        private final AuthPromptCallback FlutterError;

        @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
        public final void FlutterError(int i, CharSequence charSequence) {
            AuthPromptCallback authPromptCallback = this.FlutterError;
            IsEnabledMessage(this.ColorUtils);
            authPromptCallback.FlutterError(i, charSequence);
        }

        @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
        public final void FlutterError(BiometricPrompt.AuthenticationResult authenticationResult) {
            AuthPromptCallback authPromptCallback = this.FlutterError;
            IsEnabledMessage(this.ColorUtils);
            authPromptCallback.IsEnabledMessageCompanion(authenticationResult);
        }

        @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
        public final void ColorUtils() {
            AuthPromptCallback authPromptCallback = this.FlutterError;
            IsEnabledMessage(this.ColorUtils);
            authPromptCallback.ColorUtilsCompanion();
        }

        private static FragmentActivity IsEnabledMessage(WeakReference<BiometricViewModel> weakReference) {
            WeakReference<FragmentActivity> weakReference2;
            if (weakReference.get() == null || (weakReference2 = weakReference.get().Messages_gKt) == null) {
                return null;
            }
            return weakReference2.get();
        }
    }
}
