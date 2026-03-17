package androidx.preference;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.preference.DialogPreference;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class PreferenceDialogFragment extends DialogFragment implements DialogInterface.OnClickListener {
    private int ColorUtils;
    private BitmapDrawable ColorUtilsCompanion;
    private CharSequence FlutterError;
    private CharSequence IsEnabledMessage;
    private CharSequence IsEnabledMessageCompanion;
    private int ToggleMessage;
    private CharSequence ToggleMessageCompanion;
    private DialogPreference WakelockPlusApi;

    @Deprecated
    public abstract void ColorUtils(boolean z);

    protected boolean IsEnabledMessage() {
        return false;
    }

    @Deprecated
    protected void IsEnabledMessageCompanion(AlertDialog.Builder builder) {
    }

    @Deprecated
    public PreferenceDialogFragment() {
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ComponentCallbacks2 targetFragment = getTargetFragment();
        if (!(targetFragment instanceof DialogPreference.TargetFragment)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        DialogPreference.TargetFragment targetFragment2 = (DialogPreference.TargetFragment) targetFragment;
        getArguments().getString(Constants.KEY);
        if (bundle == null) {
            DialogPreference dialogPreference = (DialogPreference) targetFragment2.F_();
            this.WakelockPlusApi = dialogPreference;
            this.IsEnabledMessageCompanion = dialogPreference.FlutterError;
            this.ToggleMessageCompanion = this.WakelockPlusApi.Messages_gKt;
            this.IsEnabledMessage = this.WakelockPlusApi.ColorUtils;
            this.FlutterError = this.WakelockPlusApi.IsEnabledMessage;
            this.ColorUtils = this.WakelockPlusApi.IsEnabledMessageCompanion;
            Drawable drawable = this.WakelockPlusApi.ColorUtilsCompanion;
            if (drawable == null || (drawable instanceof BitmapDrawable)) {
                this.ColorUtilsCompanion = (BitmapDrawable) drawable;
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            this.ColorUtilsCompanion = new BitmapDrawable(getResources(), bitmapCreateBitmap);
            return;
        }
        this.IsEnabledMessageCompanion = bundle.getCharSequence("PreferenceDialogFragment.title");
        this.ToggleMessageCompanion = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
        this.IsEnabledMessage = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
        this.FlutterError = bundle.getCharSequence("PreferenceDialogFragment.message");
        this.ColorUtils = bundle.getInt("PreferenceDialogFragment.layout", 0);
        Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
        if (bitmap != null) {
            this.ColorUtilsCompanion = new BitmapDrawable(getResources(), bitmap);
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.IsEnabledMessageCompanion);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.ToggleMessageCompanion);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.IsEnabledMessage);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.FlutterError);
        bundle.putInt("PreferenceDialogFragment.layout", this.ColorUtils);
        BitmapDrawable bitmapDrawable = this.ColorUtilsCompanion;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Activity activity = getActivity();
        this.ToggleMessage = -2;
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(activity).setTitle(this.IsEnabledMessageCompanion).setIcon(this.ColorUtilsCompanion).setPositiveButton(this.ToggleMessageCompanion, this).setNegativeButton(this.IsEnabledMessage, this);
        int i = this.ColorUtils;
        View viewInflate = i != 0 ? LayoutInflater.from(activity).inflate(i, (ViewGroup) null) : null;
        if (viewInflate != null) {
            IsEnabledMessageCompanion(viewInflate);
            negativeButton.setView(viewInflate);
        } else {
            negativeButton.setMessage(this.FlutterError);
        }
        IsEnabledMessageCompanion(negativeButton);
        AlertDialog alertDialogCreate = negativeButton.create();
        if (IsEnabledMessage()) {
            Window window = alertDialogCreate.getWindow();
            if (Build.VERSION.SDK_INT >= 30) {
                Api30Impl.IsEnabledMessage(window);
            } else {
                window.setSoftInputMode(5);
            }
        }
        return alertDialogCreate;
    }

    @Deprecated
    public final DialogPreference ColorUtils() {
        if (this.WakelockPlusApi == null) {
            getArguments().getString(Constants.KEY);
            this.WakelockPlusApi = (DialogPreference) ((DialogPreference.TargetFragment) getTargetFragment()).F_();
        }
        return this.WakelockPlusApi;
    }

    @Deprecated
    protected void IsEnabledMessageCompanion(View view) {
        int i;
        View viewFindViewById = view.findViewById(android.R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.FlutterError;
            if (TextUtils.isEmpty(charSequence)) {
                i = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i = 0;
            }
            if (viewFindViewById.getVisibility() != i) {
                viewFindViewById.setVisibility(i);
            }
        }
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        ColorUtils(this.ToggleMessage == -1);
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static void IsEnabledMessage(Window window) {
            window.getDecorView().getWindowInsetsController().show(WindowInsets.Type.ime());
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    @Deprecated
    public void onClick(DialogInterface dialogInterface, int i) {
        this.ToggleMessage = i;
    }
}
