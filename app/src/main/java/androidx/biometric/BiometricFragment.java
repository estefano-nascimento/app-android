package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.biometric.AuthenticationCallbackProvider;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.BiometricViewModel;
import androidx.biometric.BiometricViewModel.AnonymousClass1;
import androidx.biometric.CancellationSignalProvider;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class BiometricFragment extends Fragment {
    Handler ColorUtilsCompanion = new Handler(Looper.getMainLooper());
    BiometricViewModel FlutterError;

    static class PromptExecutor implements Executor {
        private final Handler ColorUtils = new Handler(Looper.getMainLooper());

        PromptExecutor() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.ColorUtils.post(runnable);
        }
    }

    static class ShowPromptForAuthenticationRunnable implements Runnable {
        private final WeakReference<BiometricFragment> IsEnabledMessageCompanion;

        ShowPromptForAuthenticationRunnable(BiometricFragment biometricFragment) {
            this.IsEnabledMessageCompanion = new WeakReference<>(biometricFragment);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.IsEnabledMessageCompanion.get() != null) {
                this.IsEnabledMessageCompanion.get().IsEnabledMessage();
            }
        }
    }

    static class StopDelayingPromptRunnable implements Runnable {
        private final WeakReference<BiometricViewModel> ColorUtils;

        StopDelayingPromptRunnable(BiometricViewModel biometricViewModel) {
            this.ColorUtils = new WeakReference<>(biometricViewModel);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.ColorUtils.get() != null) {
                this.ColorUtils.get().CoroutineDebuggingKt = false;
            }
        }
    }

    static class StopIgnoringCancelRunnable implements Runnable {
        private final WeakReference<BiometricViewModel> ColorUtils;

        StopIgnoringCancelRunnable(BiometricViewModel biometricViewModel) {
            this.ColorUtils = new WeakReference<>(biometricViewModel);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.ColorUtils.get() != null) {
                this.ColorUtils.get()._CREATION = false;
            }
        }
    }

    static BiometricFragment IsEnabledMessageCompanion(boolean z) {
        BiometricFragment biometricFragment = new BiometricFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("host_activity", z);
        biometricFragment.setArguments(bundle);
        return biometricFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.FlutterError == null) {
            this.FlutterError = BiometricPrompt.IsEnabledMessage(this, getArguments().getBoolean("host_activity", true));
        }
        this.FlutterError.Messages_gKt = new WeakReference<>(getActivity());
        BiometricViewModel biometricViewModel = this.FlutterError;
        if (biometricViewModel.IsEnabledMessage == null) {
            biometricViewModel.IsEnabledMessage = new MutableLiveData<>();
        }
        biometricViewModel.IsEnabledMessage.observe(this, new Observer() { // from class: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda5
            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                BiometricFragment biometricFragment = this.IsEnabledMessage;
                BiometricPrompt.AuthenticationResult authenticationResult = (BiometricPrompt.AuthenticationResult) obj;
                if (authenticationResult != null) {
                    biometricFragment.IsEnabledMessage(authenticationResult);
                    biometricFragment.IsEnabledMessageCompanion();
                    BiometricViewModel biometricViewModel2 = biometricFragment.FlutterError;
                    if (biometricViewModel2.IsEnabledMessage == null) {
                        biometricViewModel2.IsEnabledMessage = new MutableLiveData<>();
                    }
                    BiometricViewModel.IsEnabledMessageCompanion(biometricViewModel2.IsEnabledMessage, null);
                }
            }
        });
        BiometricViewModel biometricViewModel2 = this.FlutterError;
        if (biometricViewModel2.FlutterError == null) {
            biometricViewModel2.FlutterError = new MutableLiveData<>();
        }
        biometricViewModel2.FlutterError.observe(this, new Observer() { // from class: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda6
            /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
            @Override // androidx.view.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onChanged(java.lang.Object r7) {
                /*
                    Method dump skipped, instruction units count: 207
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda6.onChanged(java.lang.Object):void");
            }
        });
        BiometricViewModel biometricViewModel3 = this.FlutterError;
        if (biometricViewModel3.ColorUtilsCompanion == null) {
            biometricViewModel3.ColorUtilsCompanion = new MutableLiveData<>();
        }
        biometricViewModel3.ColorUtilsCompanion.observe(this, new Observer() { // from class: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda7
            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                BiometricFragment biometricFragment = this.IsEnabledMessageCompanion;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (biometricFragment.FlutterError()) {
                        biometricFragment.ColorUtilsCompanion(charSequence);
                    }
                    BiometricViewModel biometricViewModel4 = biometricFragment.FlutterError;
                    if (biometricViewModel4.FlutterError == null) {
                        biometricViewModel4.FlutterError = new MutableLiveData<>();
                    }
                    BiometricViewModel.IsEnabledMessageCompanion(biometricViewModel4.FlutterError, null);
                }
            }
        });
        BiometricViewModel biometricViewModel4 = this.FlutterError;
        if (biometricViewModel4.WakelockPlusApiCompanioncodec2 == null) {
            biometricViewModel4.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>();
        }
        biometricViewModel4.WakelockPlusApiCompanioncodec2.observe(this, new Observer() { // from class: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda8
            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                final BiometricFragment biometricFragment = this.ColorUtils;
                if (((Boolean) obj).booleanValue()) {
                    if (biometricFragment.FlutterError()) {
                        biometricFragment.ColorUtilsCompanion(biometricFragment.getString(R.string.ToggleMessage));
                    }
                    if (biometricFragment.FlutterError.WakelockPlusApiCodec) {
                        Executor defaultExecutor = biometricFragment.FlutterError.ToggleMessage;
                        if (defaultExecutor == null) {
                            defaultExecutor = new BiometricViewModel.DefaultExecutor();
                        }
                        defaultExecutor.execute(new Runnable() { // from class: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                BiometricViewModel biometricViewModel5 = biometricFragment.FlutterError;
                                if (biometricViewModel5.WakelockPlusApiCompanion == null) {
                                    biometricViewModel5.WakelockPlusApiCompanion = biometricViewModel5.new AnonymousClass1();
                                }
                                biometricViewModel5.WakelockPlusApiCompanion.ColorUtils();
                            }
                        });
                    }
                    BiometricViewModel biometricViewModel5 = biometricFragment.FlutterError;
                    if (biometricViewModel5.WakelockPlusApiCompanioncodec2 == null) {
                        biometricViewModel5.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>();
                    }
                    BiometricViewModel.IsEnabledMessageCompanion(biometricViewModel5.WakelockPlusApiCompanioncodec2, Boolean.FALSE);
                }
            }
        });
        BiometricViewModel biometricViewModel5 = this.FlutterError;
        if (biometricViewModel5.ICustomTabsService == null) {
            biometricViewModel5.ICustomTabsService = new MutableLiveData<>();
        }
        biometricViewModel5.ICustomTabsService.observe(this, new Observer() { // from class: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda9
            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                BiometricFragment biometricFragment = this.ColorUtils;
                if (((Boolean) obj).booleanValue()) {
                    if (biometricFragment.ColorUtils()) {
                        biometricFragment.ColorUtilsCompanion();
                    } else {
                        BiometricViewModel biometricViewModel6 = biometricFragment.FlutterError;
                        CharSequence string = biometricViewModel6.ICustomTabsCallbackStubProxy;
                        if (string == null) {
                            BiometricPrompt.PromptInfo promptInfo = biometricViewModel6.ICustomTabsServiceStub;
                            if (promptInfo != null) {
                                CharSequence charSequence = promptInfo.IsEnabledMessage;
                                if (charSequence == null) {
                                    charSequence = "";
                                }
                                string = charSequence;
                            } else {
                                string = null;
                            }
                        }
                        if (string == null) {
                            string = biometricFragment.getString(R.string.FlutterError);
                        }
                        biometricFragment.IsEnabledMessageCompanion(13, string);
                        biometricFragment.IsEnabledMessageCompanion();
                        biometricFragment.IsEnabledMessage(2);
                    }
                    BiometricViewModel biometricViewModel7 = biometricFragment.FlutterError;
                    if (biometricViewModel7.ICustomTabsService == null) {
                        biometricViewModel7.ICustomTabsService = new MutableLiveData<>();
                    }
                    BiometricViewModel.IsEnabledMessageCompanion(biometricViewModel7.ICustomTabsService, Boolean.FALSE);
                }
            }
        });
        BiometricViewModel biometricViewModel6 = this.FlutterError;
        if (biometricViewModel6._BOUNDARY == null) {
            biometricViewModel6._BOUNDARY = new MutableLiveData<>();
        }
        biometricViewModel6._BOUNDARY.observe(this, new Observer() { // from class: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda10
            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                BiometricFragment biometricFragment = this.FlutterError;
                if (((Boolean) obj).booleanValue()) {
                    biometricFragment.IsEnabledMessage(1);
                    biometricFragment.IsEnabledMessageCompanion();
                    BiometricViewModel biometricViewModel7 = biometricFragment.FlutterError;
                    if (biometricViewModel7._BOUNDARY == null) {
                        biometricViewModel7._BOUNDARY = new MutableLiveData<>();
                    }
                    BiometricViewModel.IsEnabledMessageCompanion(biometricViewModel7._BOUNDARY, Boolean.FALSE);
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29) {
            BiometricViewModel biometricViewModel = this.FlutterError;
            BiometricPrompt.PromptInfo promptInfo = biometricViewModel.ICustomTabsServiceStub;
            if (AuthenticatorUtils.ColorUtilsCompanion(promptInfo != null ? AuthenticatorUtils.FlutterError(promptInfo, biometricViewModel.ToggleMessageCompanion) : 0)) {
                this.FlutterError._CREATION = true;
                this.ColorUtilsCompanion.postDelayed(new StopIgnoringCancelRunnable(this.FlutterError), 250L);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT >= 29 || this.FlutterError.ICustomTabsCallback) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations()) {
            IsEnabledMessage(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        int i3 = 1;
        if (i == 1) {
            this.FlutterError.ICustomTabsCallback = false;
            if (i2 == -1) {
                if (this.FlutterError.ICustomTabsCallbackStub) {
                    this.FlutterError.ICustomTabsCallbackStub = false;
                    i3 = -1;
                }
                IsEnabledMessage(new BiometricPrompt.AuthenticationResult(null, i3));
                IsEnabledMessageCompanion();
                return;
            }
            IsEnabledMessageCompanion(10, getString(R.string.WakelockPlusApiCodec));
            IsEnabledMessageCompanion();
        }
    }

    final void IsEnabledMessageCompanion() {
        Messages_gKt();
        this.FlutterError.ICustomTabsCallback_Parcel = false;
        if (!this.FlutterError.ICustomTabsCallback && isAdded()) {
            new BackStackRecord(getParentFragmentManager()).ColorUtils(this).IsEnabledMessageCompanion();
        }
        Context context = getContext();
        if (context == null || !DeviceUtils.IsEnabledMessageCompanion(context, Build.MODEL)) {
            return;
        }
        this.FlutterError.CoroutineDebuggingKt = true;
        this.ColorUtilsCompanion.postDelayed(new StopDelayingPromptRunnable(this.FlutterError), 600L);
    }

    final void ColorUtilsCompanion() {
        Context context = getContext();
        KeyguardManager keyguardManagerIsEnabledMessageCompanion = context != null ? KeyguardUtils.IsEnabledMessageCompanion(context) : null;
        if (keyguardManagerIsEnabledMessageCompanion != null) {
            BiometricPrompt.PromptInfo promptInfo = this.FlutterError.ICustomTabsServiceStub;
            CharSequence charSequence = promptInfo != null ? promptInfo.WakelockPlusApi : null;
            BiometricPrompt.PromptInfo promptInfo2 = this.FlutterError.ICustomTabsServiceStub;
            CharSequence charSequence2 = promptInfo2 != null ? promptInfo2.ToggleMessage : null;
            BiometricPrompt.PromptInfo promptInfo3 = this.FlutterError.ICustomTabsServiceStub;
            CharSequence charSequence3 = promptInfo3 != null ? promptInfo3.ColorUtils : null;
            if (charSequence2 == null) {
                charSequence2 = charSequence3;
            }
            Intent intentColorUtils = Api21Impl.ColorUtils(keyguardManagerIsEnabledMessageCompanion, charSequence, charSequence2);
            if (intentColorUtils == null) {
                IsEnabledMessageCompanion(14, getString(R.string.WakelockPlusApi));
                IsEnabledMessageCompanion();
                return;
            }
            this.FlutterError.ICustomTabsCallback = true;
            if (FlutterError()) {
                Messages_gKt();
            }
            intentColorUtils.setFlags(134742016);
            startActivityForResult(intentColorUtils, 1);
            return;
        }
        IsEnabledMessageCompanion(12, getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0));
        IsEnabledMessageCompanion();
    }

    final void ColorUtilsCompanion(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(R.string.FlutterError);
        }
        BiometricViewModel biometricViewModel = this.FlutterError;
        if (biometricViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
            biometricViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = new MutableLiveData<>();
        }
        BiometricViewModel.IsEnabledMessageCompanion(biometricViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0, 2);
        BiometricViewModel biometricViewModel2 = this.FlutterError;
        if (biometricViewModel2.ArtificialStackFrames == null) {
            biometricViewModel2.ArtificialStackFrames = new MutableLiveData<>();
        }
        BiometricViewModel.IsEnabledMessageCompanion(biometricViewModel2.ArtificialStackFrames, charSequence);
    }

    final boolean ColorUtils() {
        if (Build.VERSION.SDK_INT > 28) {
            return false;
        }
        BiometricViewModel biometricViewModel = this.FlutterError;
        BiometricPrompt.PromptInfo promptInfo = biometricViewModel.ICustomTabsServiceStub;
        return AuthenticatorUtils.ColorUtilsCompanion(promptInfo != null ? AuthenticatorUtils.FlutterError(promptInfo, biometricViewModel.ToggleMessageCompanion) : 0);
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static void cr_(BiometricPrompt.Builder builder, int i) {
            builder.setAllowedAuthenticators(i);
        }
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static void cp_(BiometricPrompt.Builder builder, boolean z) {
            builder.setConfirmationRequired(z);
        }

        static void cq_(BiometricPrompt.Builder builder, boolean z) {
            builder.setDeviceCredentialAllowed(z);
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static BiometricPrompt.Builder ck_(Context context) {
            return new BiometricPrompt.Builder(context);
        }

        static void co_(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }

        static void cn_(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void cl_(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void cm_(BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        static android.hardware.biometrics.BiometricPrompt cj_(BiometricPrompt.Builder builder) {
            return builder.build();
        }

        static void ci_(android.hardware.biometrics.BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, android.hardware.biometrics.BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }

        static void ch_(android.hardware.biometrics.BiometricPrompt biometricPrompt, BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, android.hardware.biometrics.BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static Intent ColorUtils(KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    private void Messages_gKt() {
        this.FlutterError.ICustomTabsCallback_Parcel = false;
        if (isAdded()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            FingerprintDialogFragment fingerprintDialogFragment = (FingerprintDialogFragment) parentFragmentManager.findFragmentByTag("androidx.biometric.FingerprintDialogFragment");
            if (fingerprintDialogFragment != null) {
                if (fingerprintDialogFragment.isAdded()) {
                    fingerprintDialogFragment.dismissAllowingStateLoss();
                } else {
                    new BackStackRecord(parentFragmentManager).ColorUtils(fingerprintDialogFragment).IsEnabledMessageCompanion();
                }
            }
        }
    }

    final boolean FlutterError() {
        Context context;
        return Build.VERSION.SDK_INT < 28 || !((context = getContext()) == null || this.FlutterError.ToggleMessageCompanion == null || !DeviceUtils.FlutterError(context, Build.MANUFACTURER, Build.MODEL)) || (Build.VERSION.SDK_INT == 28 && !getArguments().getBoolean("has_fingerprint", PackageUtils.IsEnabledMessage(getContext())));
    }

    final void IsEnabledMessageCompanion(final int i, final CharSequence charSequence) {
        if (!this.FlutterError.ICustomTabsCallback && this.FlutterError.WakelockPlusApiCodec) {
            this.FlutterError.WakelockPlusApiCodec = false;
            Executor defaultExecutor = this.FlutterError.ToggleMessage;
            if (defaultExecutor == null) {
                defaultExecutor = new BiometricViewModel.DefaultExecutor();
            }
            defaultExecutor.execute(new Runnable() { // from class: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    BiometricFragment biometricFragment = this.IsEnabledMessageCompanion;
                    int i2 = i;
                    CharSequence charSequence2 = charSequence;
                    BiometricViewModel biometricViewModel = biometricFragment.FlutterError;
                    if (biometricViewModel.WakelockPlusApiCompanion == null) {
                        biometricViewModel.WakelockPlusApiCompanion = biometricViewModel.new AnonymousClass1();
                    }
                    biometricViewModel.WakelockPlusApiCompanion.FlutterError(i2, charSequence2);
                }
            });
        }
    }

    final void IsEnabledMessage(final BiometricPrompt.AuthenticationResult authenticationResult) {
        if (this.FlutterError.WakelockPlusApiCodec) {
            this.FlutterError.WakelockPlusApiCodec = false;
            Executor defaultExecutor = this.FlutterError.ToggleMessage;
            if (defaultExecutor == null) {
                defaultExecutor = new BiometricViewModel.DefaultExecutor();
            }
            defaultExecutor.execute(new Runnable() { // from class: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    BiometricFragment biometricFragment = this.FlutterError;
                    BiometricPrompt.AuthenticationResult authenticationResult2 = authenticationResult;
                    BiometricViewModel biometricViewModel = biometricFragment.FlutterError;
                    if (biometricViewModel.WakelockPlusApiCompanion == null) {
                        biometricViewModel.WakelockPlusApiCompanion = biometricViewModel.new AnonymousClass1();
                    }
                    biometricViewModel.WakelockPlusApiCompanion.FlutterError(authenticationResult2);
                }
            });
        }
    }

    public final void IsEnabledMessage(int i) {
        if (i == 3 || !this.FlutterError._CREATION) {
            if (FlutterError()) {
                this.FlutterError.IsEnabledMessageCompanion = i;
                if (i == 1) {
                    IsEnabledMessageCompanion(10, ErrorUtils.IsEnabledMessageCompanion(getContext(), 10));
                }
            }
            BiometricViewModel biometricViewModel = this.FlutterError;
            if (biometricViewModel.WakelockPlusApi == null) {
                biometricViewModel.WakelockPlusApi = new CancellationSignalProvider();
            }
            CancellationSignalProvider cancellationSignalProvider = biometricViewModel.WakelockPlusApi;
            CancellationSignal cancellationSignal = cancellationSignalProvider.IsEnabledMessageCompanion;
            if (cancellationSignal != null) {
                try {
                    CancellationSignalProvider.Api16Impl.IsEnabledMessageCompanion(cancellationSignal);
                } catch (NullPointerException unused) {
                }
                cancellationSignalProvider.IsEnabledMessageCompanion = null;
            }
            androidx.core.os.CancellationSignal cancellationSignal2 = cancellationSignalProvider.ColorUtilsCompanion;
            if (cancellationSignal2 != null) {
                try {
                    cancellationSignal2.FlutterError();
                } catch (NullPointerException unused2) {
                }
                cancellationSignalProvider.ColorUtilsCompanion = null;
            }
        }
    }

    final void IsEnabledMessage() {
        int i;
        if (this.FlutterError.ICustomTabsCallback_Parcel || getContext() == null) {
            return;
        }
        this.FlutterError.ICustomTabsCallback_Parcel = true;
        this.FlutterError.WakelockPlusApiCodec = true;
        Context context = getContext();
        if (context != null && DeviceUtils.FlutterError(context, Build.MANUFACTURER)) {
            BiometricViewModel biometricViewModel = this.FlutterError;
            BiometricPrompt.PromptInfo promptInfo = biometricViewModel.ICustomTabsServiceStub;
            int iFlutterError = promptInfo != null ? AuthenticatorUtils.FlutterError(promptInfo, biometricViewModel.ToggleMessageCompanion) : 0;
            if (AuthenticatorUtils.IsEnabledMessageCompanion(iFlutterError) && AuthenticatorUtils.ColorUtilsCompanion(iFlutterError)) {
                this.FlutterError.ICustomTabsCallbackStub = true;
                ColorUtilsCompanion();
                return;
            }
        }
        if (FlutterError()) {
            Context applicationContext = requireContext().getApplicationContext();
            FingerprintManagerCompat fingerprintManagerCompatColorUtils = FingerprintManagerCompat.ColorUtils(applicationContext);
            if (fingerprintManagerCompatColorUtils.FlutterError()) {
                i = !fingerprintManagerCompatColorUtils.ColorUtilsCompanion() ? 11 : 0;
            } else {
                i = 12;
            }
            if (i == 0) {
                if (isAdded()) {
                    this.FlutterError.ICustomTabsCallbackDefault = true;
                    if (!DeviceUtils.ColorUtils(applicationContext, Build.MODEL)) {
                        this.ColorUtilsCompanion.postDelayed(new Runnable() { // from class: androidx.biometric.BiometricFragment$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.FlutterError.FlutterError.ICustomTabsCallbackDefault = false;
                            }
                        }, 500L);
                        FingerprintDialogFragment.IsEnabledMessageCompanion(getArguments().getBoolean("host_activity", true)).show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
                    }
                    this.FlutterError.IsEnabledMessageCompanion = 0;
                    FingerprintManagerCompat.CryptoObject cryptoObjectColorUtilsCompanion = CryptoObjectUtils.ColorUtilsCompanion(this.FlutterError.ToggleMessageCompanion);
                    BiometricViewModel biometricViewModel2 = this.FlutterError;
                    if (biometricViewModel2.WakelockPlusApi == null) {
                        biometricViewModel2.WakelockPlusApi = new CancellationSignalProvider();
                    }
                    CancellationSignalProvider cancellationSignalProvider = biometricViewModel2.WakelockPlusApi;
                    if (cancellationSignalProvider.ColorUtilsCompanion == null) {
                        cancellationSignalProvider.ColorUtilsCompanion = cancellationSignalProvider.FlutterError.IsEnabledMessage();
                    }
                    androidx.core.os.CancellationSignal cancellationSignal = cancellationSignalProvider.ColorUtilsCompanion;
                    BiometricViewModel biometricViewModel3 = this.FlutterError;
                    if (biometricViewModel3.ColorUtils == null) {
                        biometricViewModel3.ColorUtils = new AuthenticationCallbackProvider(new BiometricViewModel.CallbackListener(biometricViewModel3));
                    }
                    AuthenticationCallbackProvider authenticationCallbackProvider = biometricViewModel3.ColorUtils;
                    if (authenticationCallbackProvider.IsEnabledMessage == null) {
                        authenticationCallbackProvider.IsEnabledMessage = new FingerprintManagerCompat.AuthenticationCallback() { // from class: androidx.biometric.AuthenticationCallbackProvider.1
                            AnonymousClass1() {
                            }

                            @Override // androidx.core.hardware.fingerprint.FingerprintManagerCompat.AuthenticationCallback
                            public void ColorUtilsCompanion(int i2, CharSequence charSequence) {
                                AuthenticationCallbackProvider.this.ColorUtilsCompanion.FlutterError(i2, charSequence);
                            }

                            @Override // androidx.core.hardware.fingerprint.FingerprintManagerCompat.AuthenticationCallback
                            public void FlutterError(int i2, CharSequence charSequence) {
                                AuthenticationCallbackProvider.this.ColorUtilsCompanion.ColorUtilsCompanion(charSequence);
                            }

                            @Override // androidx.core.hardware.fingerprint.FingerprintManagerCompat.AuthenticationCallback
                            public void IsEnabledMessageCompanion(FingerprintManagerCompat.AuthenticationResult authenticationResult) {
                                AuthenticationCallbackProvider.this.ColorUtilsCompanion.IsEnabledMessage(new BiometricPrompt.AuthenticationResult(authenticationResult != null ? CryptoObjectUtils.IsEnabledMessage(authenticationResult.IsEnabledMessage()) : null, 2));
                            }

                            @Override // androidx.core.hardware.fingerprint.FingerprintManagerCompat.AuthenticationCallback
                            public void IsEnabledMessageCompanion() {
                                AuthenticationCallbackProvider.this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                            }
                        };
                    }
                    try {
                        fingerprintManagerCompatColorUtils.ColorUtilsCompanion(cryptoObjectColorUtilsCompanion, 0, cancellationSignal, authenticationCallbackProvider.IsEnabledMessage, null);
                        return;
                    } catch (NullPointerException unused) {
                        IsEnabledMessageCompanion(1, ErrorUtils.IsEnabledMessageCompanion(applicationContext, 1));
                        IsEnabledMessageCompanion();
                        return;
                    }
                }
                return;
            }
            IsEnabledMessageCompanion(i, ErrorUtils.IsEnabledMessageCompanion(applicationContext, i));
            IsEnabledMessageCompanion();
            return;
        }
        BiometricPrompt.Builder builderCk_ = Api28Impl.ck_(requireContext().getApplicationContext());
        BiometricPrompt.PromptInfo promptInfo2 = this.FlutterError.ICustomTabsServiceStub;
        String str = null;
        CharSequence charSequence = promptInfo2 != null ? promptInfo2.WakelockPlusApi : null;
        BiometricPrompt.PromptInfo promptInfo3 = this.FlutterError.ICustomTabsServiceStub;
        CharSequence charSequence2 = promptInfo3 != null ? promptInfo3.ToggleMessage : null;
        BiometricPrompt.PromptInfo promptInfo4 = this.FlutterError.ICustomTabsServiceStub;
        CharSequence charSequence3 = promptInfo4 != null ? promptInfo4.ColorUtils : null;
        if (charSequence != null) {
            Api28Impl.co_(builderCk_, charSequence);
        }
        if (charSequence2 != null) {
            Api28Impl.cn_(builderCk_, charSequence2);
        }
        if (charSequence3 != null) {
            Api28Impl.cl_(builderCk_, charSequence3);
        }
        BiometricViewModel biometricViewModel4 = this.FlutterError;
        CharSequence charSequence4 = biometricViewModel4.ICustomTabsCallbackStubProxy;
        if (charSequence4 != null) {
            str = charSequence4;
        } else {
            BiometricPrompt.PromptInfo promptInfo5 = biometricViewModel4.ICustomTabsServiceStub;
            if (promptInfo5 != null) {
                CharSequence charSequence5 = promptInfo5.IsEnabledMessage;
                str = charSequence5 == null ? "" : charSequence5;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            Executor defaultExecutor = this.FlutterError.ToggleMessage;
            if (defaultExecutor == null) {
                defaultExecutor = new BiometricViewModel.DefaultExecutor();
            }
            BiometricViewModel biometricViewModel5 = this.FlutterError;
            if (biometricViewModel5.ICustomTabsServiceDefault == null) {
                biometricViewModel5.ICustomTabsServiceDefault = new BiometricViewModel.NegativeButtonListener(biometricViewModel5);
            }
            Api28Impl.cm_(builderCk_, str, defaultExecutor, biometricViewModel5.ICustomTabsServiceDefault);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            BiometricPrompt.PromptInfo promptInfo6 = this.FlutterError.ICustomTabsServiceStub;
            Api29Impl.cp_(builderCk_, promptInfo6 == null || promptInfo6.ColorUtilsCompanion);
        }
        BiometricViewModel biometricViewModel6 = this.FlutterError;
        BiometricPrompt.PromptInfo promptInfo7 = biometricViewModel6.ICustomTabsServiceStub;
        int iFlutterError2 = promptInfo7 != null ? AuthenticatorUtils.FlutterError(promptInfo7, biometricViewModel6.ToggleMessageCompanion) : 0;
        if (Build.VERSION.SDK_INT >= 30) {
            Api30Impl.cr_(builderCk_, iFlutterError2);
        } else if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.cq_(builderCk_, AuthenticatorUtils.ColorUtilsCompanion(iFlutterError2));
        }
        android.hardware.biometrics.BiometricPrompt biometricPromptCj_ = Api28Impl.cj_(builderCk_);
        Context context2 = getContext();
        BiometricPrompt.CryptoObject cryptoObjectCy_ = CryptoObjectUtils.cy_(this.FlutterError.ToggleMessageCompanion);
        BiometricViewModel biometricViewModel7 = this.FlutterError;
        if (biometricViewModel7.WakelockPlusApi == null) {
            biometricViewModel7.WakelockPlusApi = new CancellationSignalProvider();
        }
        CancellationSignalProvider cancellationSignalProvider2 = biometricViewModel7.WakelockPlusApi;
        if (cancellationSignalProvider2.IsEnabledMessageCompanion == null) {
            cancellationSignalProvider2.IsEnabledMessageCompanion = cancellationSignalProvider2.FlutterError.IsEnabledMessageCompanion();
        }
        CancellationSignal cancellationSignal2 = cancellationSignalProvider2.IsEnabledMessageCompanion;
        PromptExecutor promptExecutor = new PromptExecutor();
        BiometricViewModel biometricViewModel8 = this.FlutterError;
        if (biometricViewModel8.ColorUtils == null) {
            biometricViewModel8.ColorUtils = new AuthenticationCallbackProvider(new BiometricViewModel.CallbackListener(biometricViewModel8));
        }
        AuthenticationCallbackProvider authenticationCallbackProvider2 = biometricViewModel8.ColorUtils;
        if (authenticationCallbackProvider2.FlutterError == null) {
            authenticationCallbackProvider2.FlutterError = AuthenticationCallbackProvider.Api28Impl.ce_(authenticationCallbackProvider2.ColorUtilsCompanion);
        }
        android.hardware.biometrics.BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = authenticationCallbackProvider2.FlutterError;
        try {
            if (cryptoObjectCy_ == null) {
                Api28Impl.ci_(biometricPromptCj_, cancellationSignal2, promptExecutor, biometricPrompt$AuthenticationCallback);
            } else {
                Api28Impl.ch_(biometricPromptCj_, cryptoObjectCy_, cancellationSignal2, promptExecutor, biometricPrompt$AuthenticationCallback);
            }
        } catch (NullPointerException unused2) {
            IsEnabledMessageCompanion(1, context2 != null ? context2.getString(R.string.FlutterError) : "");
            IsEnabledMessageCompanion();
        }
    }
}
