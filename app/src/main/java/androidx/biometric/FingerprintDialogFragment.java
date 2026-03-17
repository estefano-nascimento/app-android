package androidx.biometric;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;

/* JADX INFO: loaded from: classes6.dex */
public class FingerprintDialogFragment extends DialogFragment {
    ImageView ColorUtils;
    TextView ColorUtilsCompanion;
    int FlutterError;
    int IsEnabledMessage;
    final Handler IsEnabledMessageCompanion = new Handler(Looper.getMainLooper());
    final Runnable ToggleMessage = new Runnable() { // from class: androidx.biometric.FingerprintDialogFragment.1
        @Override // java.lang.Runnable
        public void run() {
            FingerprintDialogFragment fingerprintDialogFragment = FingerprintDialogFragment.this;
            Context context = fingerprintDialogFragment.getContext();
            if (context != null) {
                fingerprintDialogFragment.WakelockPlusApiCompanion.ColorUtils(1);
                fingerprintDialogFragment.WakelockPlusApiCompanion.IsEnabledMessage(context.getString(R.string.ColorUtilsCompanion));
            }
        }
    };
    BiometricViewModel WakelockPlusApiCompanion;

    private FingerprintDialogFragment() {
    }

    static FingerprintDialogFragment IsEnabledMessageCompanion(boolean z) {
        FingerprintDialogFragment fingerprintDialogFragment = new FingerprintDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("host_activity", z);
        fingerprintDialogFragment.setArguments(bundle);
        return fingerprintDialogFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BiometricViewModel biometricViewModelIsEnabledMessage = BiometricPrompt.IsEnabledMessage(this, getArguments().getBoolean("host_activity", true));
        this.WakelockPlusApiCompanion = biometricViewModelIsEnabledMessage;
        if (biometricViewModelIsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
            biometricViewModelIsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0 = new MutableLiveData<>();
        }
        biometricViewModelIsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0.observe(this, new Observer<Integer>() { // from class: androidx.biometric.FingerprintDialogFragment.3
            /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
            @Override // androidx.view.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public /* synthetic */ void onChanged(java.lang.Integer r8) {
                /*
                    r7 = this;
                    java.lang.Integer r8 = (java.lang.Integer) r8
                    androidx.biometric.FingerprintDialogFragment r0 = androidx.biometric.FingerprintDialogFragment.this
                    android.os.Handler r0 = r0.IsEnabledMessageCompanion
                    androidx.biometric.FingerprintDialogFragment r1 = androidx.biometric.FingerprintDialogFragment.this
                    java.lang.Runnable r1 = r1.ToggleMessage
                    r0.removeCallbacks(r1)
                    androidx.biometric.FingerprintDialogFragment r0 = androidx.biometric.FingerprintDialogFragment.this
                    int r1 = r8.intValue()
                    android.widget.ImageView r2 = r0.ColorUtils
                    r3 = 2
                    if (r2 == 0) goto L60
                    androidx.biometric.BiometricViewModel r2 = r0.WakelockPlusApiCompanion
                    int r2 = r2.WakelockPlusApiCompanionExternalSyntheticLambda1
                    android.content.Context r4 = r0.getContext()
                    r5 = 1
                    if (r4 == 0) goto L44
                    if (r2 != 0) goto L2a
                    if (r1 != r5) goto L2a
                    int r6 = androidx.biometric.R.drawable.FlutterError
                    goto L3f
                L2a:
                    if (r2 != r5) goto L31
                    if (r1 != r3) goto L31
                    int r6 = androidx.biometric.R.drawable.ColorUtilsCompanion
                    goto L3f
                L31:
                    if (r2 != r3) goto L38
                    if (r1 != r5) goto L38
                    int r6 = androidx.biometric.R.drawable.FlutterError
                    goto L3f
                L38:
                    if (r2 != r5) goto L44
                    r6 = 3
                    if (r1 != r6) goto L44
                    int r6 = androidx.biometric.R.drawable.FlutterError
                L3f:
                    android.graphics.drawable.Drawable r4 = androidx.core.content.ContextCompat.getDrawable(r4, r6)
                    goto L45
                L44:
                    r4 = 0
                L45:
                    if (r4 == 0) goto L60
                    android.widget.ImageView r6 = r0.ColorUtils
                    r6.setImageDrawable(r4)
                    if (r2 != 0) goto L50
                    if (r1 == r5) goto L5c
                L50:
                    if (r2 != r5) goto L55
                    if (r1 != r3) goto L55
                    goto L59
                L55:
                    if (r2 != r3) goto L5c
                    if (r1 != r5) goto L5c
                L59:
                    androidx.biometric.FingerprintDialogFragment.Api21Impl.IsEnabledMessage(r4)
                L5c:
                    androidx.biometric.BiometricViewModel r0 = r0.WakelockPlusApiCompanion
                    r0.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
                L60:
                    androidx.biometric.FingerprintDialogFragment r0 = androidx.biometric.FingerprintDialogFragment.this
                    int r8 = r8.intValue()
                    android.widget.TextView r1 = r0.ColorUtilsCompanion
                    if (r1 == 0) goto L74
                    if (r8 != r3) goto L6f
                    int r8 = r0.FlutterError
                    goto L71
                L6f:
                    int r8 = r0.IsEnabledMessage
                L71:
                    r1.setTextColor(r8)
                L74:
                    androidx.biometric.FingerprintDialogFragment r8 = androidx.biometric.FingerprintDialogFragment.this
                    android.os.Handler r8 = r8.IsEnabledMessageCompanion
                    androidx.biometric.FingerprintDialogFragment r0 = androidx.biometric.FingerprintDialogFragment.this
                    java.lang.Runnable r0 = r0.ToggleMessage
                    r1 = 2000(0x7d0, double:9.88E-321)
                    r8.postDelayed(r0, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.biometric.FingerprintDialogFragment.AnonymousClass3.onChanged(java.lang.Object):void");
            }
        });
        BiometricViewModel biometricViewModel = this.WakelockPlusApiCompanion;
        if (biometricViewModel.ArtificialStackFrames == null) {
            biometricViewModel.ArtificialStackFrames = new MutableLiveData<>();
        }
        biometricViewModel.ArtificialStackFrames.observe(this, new Observer<CharSequence>() { // from class: androidx.biometric.FingerprintDialogFragment.4
            @Override // androidx.view.Observer
            public /* synthetic */ void onChanged(CharSequence charSequence) {
                CharSequence charSequence2 = charSequence;
                FingerprintDialogFragment.this.IsEnabledMessageCompanion.removeCallbacks(FingerprintDialogFragment.this.ToggleMessage);
                TextView textView = FingerprintDialogFragment.this.ColorUtilsCompanion;
                if (textView != null) {
                    textView.setText(charSequence2);
                }
                FingerprintDialogFragment.this.IsEnabledMessageCompanion.postDelayed(FingerprintDialogFragment.this.ToggleMessage, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            }
        });
        if (Build.VERSION.SDK_INT >= 26) {
            this.FlutterError = IsEnabledMessageCompanion(Api26Impl.ColorUtilsCompanion());
        } else {
            Context context = getContext();
            this.FlutterError = context != null ? ContextCompat.getColor(context, R.color.ColorUtilsCompanion) : 0;
        }
        this.IsEnabledMessage = IsEnabledMessageCompanion(android.R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        BiometricPrompt.PromptInfo promptInfo = this.WakelockPlusApiCompanion.ICustomTabsServiceStub;
        CharSequence string = null;
        builder.setTitle(promptInfo != null ? promptInfo.WakelockPlusApi : null);
        View viewInflate = LayoutInflater.from(builder.getContext()).inflate(R.layout.ColorUtils, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ColorUtilsCompanion);
        if (textView != null) {
            BiometricPrompt.PromptInfo promptInfo2 = this.WakelockPlusApiCompanion.ICustomTabsServiceStub;
            CharSequence charSequence = promptInfo2 != null ? promptInfo2.ToggleMessage : null;
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequence);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.IsEnabledMessageCompanion);
        if (textView2 != null) {
            BiometricPrompt.PromptInfo promptInfo3 = this.WakelockPlusApiCompanion.ICustomTabsServiceStub;
            CharSequence charSequence2 = promptInfo3 != null ? promptInfo3.ColorUtils : null;
            if (TextUtils.isEmpty(charSequence2)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequence2);
            }
        }
        this.ColorUtils = (ImageView) viewInflate.findViewById(R.id.ColorUtils);
        this.ColorUtilsCompanion = (TextView) viewInflate.findViewById(R.id.IsEnabledMessage);
        BiometricViewModel biometricViewModel = this.WakelockPlusApiCompanion;
        BiometricPrompt.PromptInfo promptInfo4 = biometricViewModel.ICustomTabsServiceStub;
        if (AuthenticatorUtils.ColorUtilsCompanion(promptInfo4 != null ? AuthenticatorUtils.FlutterError(promptInfo4, biometricViewModel.ToggleMessageCompanion) : 0)) {
            string = getString(R.string.ColorUtils);
        } else {
            BiometricViewModel biometricViewModel2 = this.WakelockPlusApiCompanion;
            CharSequence charSequence3 = biometricViewModel2.ICustomTabsCallbackStubProxy;
            if (charSequence3 != null) {
                string = charSequence3;
            } else {
                BiometricPrompt.PromptInfo promptInfo5 = biometricViewModel2.ICustomTabsServiceStub;
                if (promptInfo5 != null && (string = promptInfo5.IsEnabledMessage) == null) {
                    string = "";
                }
            }
        }
        builder.setNegativeButton(string, new DialogInterface.OnClickListener() { // from class: androidx.biometric.FingerprintDialogFragment.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                FingerprintDialogFragment.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(true);
            }
        });
        builder.setView(viewInflate);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.WakelockPlusApiCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.WakelockPlusApiCompanion.ColorUtils(1);
        this.WakelockPlusApiCompanion.IsEnabledMessage(getString(R.string.ColorUtilsCompanion));
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.IsEnabledMessageCompanion.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        BiometricViewModel biometricViewModel = this.WakelockPlusApiCompanion;
        if (biometricViewModel._BOUNDARY == null) {
            biometricViewModel._BOUNDARY = new MutableLiveData<>();
        }
        MutableLiveData<Boolean> mutableLiveData = biometricViewModel._BOUNDARY;
        Boolean bool = Boolean.TRUE;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            mutableLiveData.setValue(bool);
        } else {
            mutableLiveData.postValue(bool);
        }
    }

    private int IsEnabledMessageCompanion(int i) {
        Context context = getContext();
        if (context == null) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static int ColorUtilsCompanion() {
            return androidx.appcompat.R.attr.IPostMessageService_Parcel;
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static void IsEnabledMessage(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }
}
