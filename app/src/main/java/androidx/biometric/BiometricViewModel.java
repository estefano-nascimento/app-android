package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.biometric.AuthenticationCallbackProvider;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import androidx.view.MutableLiveData;
import androidx.view.ViewModel;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class BiometricViewModel extends ViewModel {
    MutableLiveData<CharSequence> ArtificialStackFrames;
    AuthenticationCallbackProvider ColorUtils;
    MutableLiveData<CharSequence> ColorUtilsCompanion;
    boolean CoroutineDebuggingKt;
    MutableLiveData<BiometricErrorData> FlutterError;
    boolean ICustomTabsCallback;
    boolean ICustomTabsCallbackStub;
    CharSequence ICustomTabsCallbackStubProxy;
    boolean ICustomTabsCallback_Parcel;
    MutableLiveData<Boolean> ICustomTabsService;
    DialogInterface.OnClickListener ICustomTabsServiceDefault;
    BiometricPrompt.PromptInfo ICustomTabsServiceStub;
    MutableLiveData<BiometricPrompt.AuthenticationResult> IsEnabledMessage;
    public WeakReference<FragmentActivity> Messages_gKt;
    Executor ToggleMessage;
    BiometricPrompt.CryptoObject ToggleMessageCompanion;
    CancellationSignalProvider WakelockPlusApi;
    boolean WakelockPlusApiCodec;
    BiometricPrompt.AuthenticationCallback WakelockPlusApiCompanion;
    MutableLiveData<Integer> WakelockPlusApiCompanionExternalSyntheticLambda0;
    MutableLiveData<Boolean> WakelockPlusApiCompanioncodec2;
    MutableLiveData<Boolean> _BOUNDARY;
    boolean _CREATION;
    int IsEnabledMessageCompanion = 0;
    boolean ICustomTabsCallbackDefault = true;
    int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;

    static class DefaultExecutor implements Executor {
        private final Handler FlutterError = new Handler(Looper.getMainLooper());

        DefaultExecutor() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.FlutterError.post(runnable);
        }
    }

    static final class CallbackListener extends AuthenticationCallbackProvider.Listener {
        private final WeakReference<BiometricViewModel> IsEnabledMessageCompanion;

        CallbackListener(BiometricViewModel biometricViewModel) {
            this.IsEnabledMessageCompanion = new WeakReference<>(biometricViewModel);
        }

        @Override // androidx.biometric.AuthenticationCallbackProvider.Listener
        final void IsEnabledMessage(BiometricPrompt.AuthenticationResult authenticationResult) {
            if (this.IsEnabledMessageCompanion.get() == null || !this.IsEnabledMessageCompanion.get().WakelockPlusApiCodec) {
                return;
            }
            int i = -1;
            if (authenticationResult.IsEnabledMessageCompanion == -1) {
                BiometricPrompt.CryptoObject cryptoObject = authenticationResult.IsEnabledMessage;
                BiometricViewModel biometricViewModel = this.IsEnabledMessageCompanion.get();
                BiometricPrompt.PromptInfo promptInfo = biometricViewModel.ICustomTabsServiceStub;
                int iFlutterError = promptInfo != null ? AuthenticatorUtils.FlutterError(promptInfo, biometricViewModel.ToggleMessageCompanion) : 0;
                if (AuthenticatorUtils.ColorUtils(iFlutterError) && !AuthenticatorUtils.ColorUtilsCompanion(iFlutterError)) {
                    i = 2;
                }
                authenticationResult = new BiometricPrompt.AuthenticationResult(cryptoObject, i);
            }
            BiometricViewModel biometricViewModel2 = this.IsEnabledMessageCompanion.get();
            if (biometricViewModel2.IsEnabledMessage == null) {
                biometricViewModel2.IsEnabledMessage = new MutableLiveData<>();
            }
            MutableLiveData<BiometricPrompt.AuthenticationResult> mutableLiveData = biometricViewModel2.IsEnabledMessage;
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                mutableLiveData.setValue(authenticationResult);
            } else {
                mutableLiveData.postValue(authenticationResult);
            }
        }

        @Override // androidx.biometric.AuthenticationCallbackProvider.Listener
        final void FlutterError(int i, CharSequence charSequence) {
            if (this.IsEnabledMessageCompanion.get() == null || this.IsEnabledMessageCompanion.get().ICustomTabsCallback || !this.IsEnabledMessageCompanion.get().WakelockPlusApiCodec) {
                return;
            }
            BiometricViewModel biometricViewModel = this.IsEnabledMessageCompanion.get();
            BiometricErrorData biometricErrorData = new BiometricErrorData(i, charSequence);
            if (biometricViewModel.FlutterError == null) {
                biometricViewModel.FlutterError = new MutableLiveData<>();
            }
            MutableLiveData<BiometricErrorData> mutableLiveData = biometricViewModel.FlutterError;
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                mutableLiveData.setValue(biometricErrorData);
            } else {
                mutableLiveData.postValue(biometricErrorData);
            }
        }

        @Override // androidx.biometric.AuthenticationCallbackProvider.Listener
        final void ColorUtilsCompanion(CharSequence charSequence) {
            if (this.IsEnabledMessageCompanion.get() != null) {
                BiometricViewModel biometricViewModel = this.IsEnabledMessageCompanion.get();
                if (biometricViewModel.ColorUtilsCompanion == null) {
                    biometricViewModel.ColorUtilsCompanion = new MutableLiveData<>();
                }
                BiometricViewModel.IsEnabledMessageCompanion(biometricViewModel.ColorUtilsCompanion, charSequence);
            }
        }

        @Override // androidx.biometric.AuthenticationCallbackProvider.Listener
        final void IsEnabledMessageCompanion() {
            if (this.IsEnabledMessageCompanion.get() == null || !this.IsEnabledMessageCompanion.get().WakelockPlusApiCodec) {
                return;
            }
            BiometricViewModel biometricViewModel = this.IsEnabledMessageCompanion.get();
            if (biometricViewModel.WakelockPlusApiCompanioncodec2 == null) {
                biometricViewModel.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>();
            }
            MutableLiveData<Boolean> mutableLiveData = biometricViewModel.WakelockPlusApiCompanioncodec2;
            Boolean bool = Boolean.TRUE;
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                mutableLiveData.setValue(bool);
            } else {
                mutableLiveData.postValue(bool);
            }
        }
    }

    static class NegativeButtonListener implements DialogInterface.OnClickListener {
        private final WeakReference<BiometricViewModel> IsEnabledMessage;

        NegativeButtonListener(BiometricViewModel biometricViewModel) {
            this.IsEnabledMessage = new WeakReference<>(biometricViewModel);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (this.IsEnabledMessage.get() != null) {
                this.IsEnabledMessage.get().IsEnabledMessageCompanion(true);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.BiometricViewModel$1, reason: invalid class name */
    class AnonymousClass1 extends BiometricPrompt.AuthenticationCallback {
        AnonymousClass1() {
        }
    }

    final void IsEnabledMessageCompanion(boolean z) {
        if (this.ICustomTabsService == null) {
            this.ICustomTabsService = new MutableLiveData<>();
        }
        MutableLiveData<Boolean> mutableLiveData = this.ICustomTabsService;
        Boolean bool = Boolean.TRUE;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            mutableLiveData.setValue(bool);
        } else {
            mutableLiveData.postValue(bool);
        }
    }

    final void ColorUtils(int i) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new MutableLiveData<>();
        }
        MutableLiveData<Integer> mutableLiveData = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            mutableLiveData.setValue(1);
        } else {
            mutableLiveData.postValue(1);
        }
    }

    final void IsEnabledMessage(CharSequence charSequence) {
        if (this.ArtificialStackFrames == null) {
            this.ArtificialStackFrames = new MutableLiveData<>();
        }
        MutableLiveData<CharSequence> mutableLiveData = this.ArtificialStackFrames;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            mutableLiveData.setValue(charSequence);
        } else {
            mutableLiveData.postValue(charSequence);
        }
    }

    static <T> void IsEnabledMessageCompanion(MutableLiveData<T> mutableLiveData, T t) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            mutableLiveData.setValue(t);
        } else {
            mutableLiveData.postValue(t);
        }
    }
}
