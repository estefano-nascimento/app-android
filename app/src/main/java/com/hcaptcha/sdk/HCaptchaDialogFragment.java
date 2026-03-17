package com.hcaptcha.sdk;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import com.hcaptcha.sdk.tasks.OnFailureListener;
import com.hcaptcha.sdk.tasks.OnLoadedListener;
import com.hcaptcha.sdk.tasks.OnSuccessListener;

/* JADX INFO: loaded from: classes10.dex */
public class HCaptchaDialogFragment extends DialogFragment implements OnLoadedListener, OnSuccessListener<HCaptchaTokenResponse>, OnFailureListener {
    private LinearLayout ColorUtils;
    private HCaptchaDialogListener ColorUtilsCompanion;
    private HCaptchaDebugInfo FlutterError;
    private HCaptchaJSInterface IsEnabledMessage;
    private final Handler IsEnabledMessageCompanion = new Handler(Looper.getMainLooper());
    private boolean ToggleMessage;
    private WebView WakelockPlusApi;
    private View WakelockPlusApiCompanion;

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        HCaptchaException hCaptchaException = new HCaptchaException(HCaptchaError.CHALLENGE_CLOSED);
        if (isAdded()) {
            dismiss();
        }
        this.IsEnabledMessageCompanion.post(new AnonymousClass2(hCaptchaException));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        this.WakelockPlusApiCompanion = viewInflate;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.ColorUtilsCompanion);
        this.ColorUtils = linearLayout;
        linearLayout.setVisibility(!this.ToggleMessage ? 8 : 0);
        WebView webView = (WebView) this.WakelockPlusApiCompanion.findViewById(R.id.FlutterError);
        this.WakelockPlusApi = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        webView.setBackgroundColor(0);
        webView.setLayerType(1, null);
        webView.addJavascriptInterface(this.IsEnabledMessage, "JSInterface");
        webView.addJavascriptInterface(this.FlutterError, "JSDI");
        webView.loadUrl("file:///android_asset/hcaptcha-form.html");
        return this.WakelockPlusApiCompanion;
    }

    @Override // com.hcaptcha.sdk.tasks.OnSuccessListener
    public final /* synthetic */ void ColorUtilsCompanion(HCaptchaTokenResponse hCaptchaTokenResponse) {
        final HCaptchaTokenResponse hCaptchaTokenResponse2 = hCaptchaTokenResponse;
        if (isAdded()) {
            dismiss();
        }
        this.IsEnabledMessageCompanion.post(new Runnable() { // from class: com.hcaptcha.sdk.HCaptchaDialogFragment.3
            @Override // java.lang.Runnable
            public void run() {
                HCaptchaDialogFragment.this.ColorUtilsCompanion.IsEnabledMessage(hCaptchaTokenResponse2);
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (this.ToggleMessage) {
                return;
            }
            window.clearFlags(2);
        }
    }

    @Override // com.hcaptcha.sdk.tasks.OnLoadedListener
    public final void ColorUtils() {
        this.IsEnabledMessageCompanion.post(new Runnable() { // from class: com.hcaptcha.sdk.HCaptchaDialogFragment.1
            @Override // java.lang.Runnable
            public void run() {
                if (HCaptchaDialogFragment.this.ToggleMessage) {
                    HCaptchaDialogFragment.this.ColorUtils.animate().alpha(0.0f).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: com.hcaptcha.sdk.HCaptchaDialogFragment.1.1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            HCaptchaDialogFragment.this.ColorUtils.setVisibility(8);
                        }
                    });
                    return;
                }
                Dialog dialog = HCaptchaDialogFragment.this.getDialog();
                if (dialog != null) {
                    dialog.getWindow().addFlags(2);
                }
            }
        });
    }

    @Override // com.hcaptcha.sdk.tasks.OnFailureListener
    public final void ColorUtils(HCaptchaException hCaptchaException) {
        if (isAdded()) {
            dismiss();
        }
        this.IsEnabledMessageCompanion.post(new AnonymousClass2(hCaptchaException));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.WakelockPlusApi;
        if (webView != null) {
            webView.removeJavascriptInterface("JSInterface");
            this.WakelockPlusApi.removeJavascriptInterface("JSDI");
            ((ViewGroup) this.WakelockPlusApiCompanion).removeAllViews();
            this.WakelockPlusApi.destroy();
            this.WakelockPlusApi = null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            this.ColorUtilsCompanion = (HCaptchaDialogListener) getArguments().getParcelable("hCaptchaDialogListener");
            HCaptchaConfig hCaptchaConfig = (HCaptchaConfig) getArguments().getSerializable("hCaptchaConfig");
            this.IsEnabledMessage = new HCaptchaJSInterface(hCaptchaConfig, this, this, this);
            this.FlutterError = new HCaptchaDebugInfo(getContext());
            this.ToggleMessage = hCaptchaConfig.getLoading().booleanValue();
            setStyle(2, R.style.IsEnabledMessage);
        } catch (BadParcelableException unused) {
            dismiss();
        }
    }

    /* JADX INFO: renamed from: com.hcaptcha.sdk.HCaptchaDialogFragment$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        public final /* synthetic */ HCaptchaException FlutterError;

        @Override // java.lang.Runnable
        public void run() {
            HCaptchaDialogFragment.this.ColorUtilsCompanion.ColorUtilsCompanion(this.FlutterError);
        }

        public AnonymousClass2(HCaptchaException hCaptchaException) {
            this.FlutterError = hCaptchaException;
        }
    }
}
