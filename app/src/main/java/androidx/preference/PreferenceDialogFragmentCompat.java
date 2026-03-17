package androidx.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.preference.DialogPreference;
import androidx.view.result.ActivityResultCaller;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PreferenceDialogFragmentCompat extends DialogFragment implements DialogInterface.OnClickListener {
    private CharSequence ColorUtils;
    private int ColorUtilsCompanion;
    private CharSequence FlutterError;
    private CharSequence IsEnabledMessage;
    private BitmapDrawable IsEnabledMessageCompanion;
    private CharSequence Messages_gKt;
    private DialogPreference ToggleMessageCompanion;
    private int WakelockPlusApi;

    protected void ColorUtilsCompanion() {
    }

    public abstract void ColorUtilsCompanion(boolean z);

    protected void FlutterError(AlertDialog.Builder builder) {
    }

    protected boolean IsEnabledMessageCompanion() {
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityResultCaller targetFragment = getTargetFragment();
        if (!(targetFragment instanceof DialogPreference.TargetFragment)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        DialogPreference.TargetFragment targetFragment2 = (DialogPreference.TargetFragment) targetFragment;
        requireArguments().getString(Constants.KEY);
        if (bundle == null) {
            DialogPreference dialogPreference = (DialogPreference) targetFragment2.F_();
            this.ToggleMessageCompanion = dialogPreference;
            this.IsEnabledMessage = dialogPreference.FlutterError;
            this.Messages_gKt = this.ToggleMessageCompanion.Messages_gKt;
            this.FlutterError = this.ToggleMessageCompanion.ColorUtils;
            this.ColorUtils = this.ToggleMessageCompanion.IsEnabledMessage;
            this.ColorUtilsCompanion = this.ToggleMessageCompanion.IsEnabledMessageCompanion;
            Drawable drawable = this.ToggleMessageCompanion.ColorUtilsCompanion;
            if (drawable == null || (drawable instanceof BitmapDrawable)) {
                this.IsEnabledMessageCompanion = (BitmapDrawable) drawable;
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            this.IsEnabledMessageCompanion = new BitmapDrawable(getResources(), bitmapCreateBitmap);
            return;
        }
        this.IsEnabledMessage = bundle.getCharSequence("PreferenceDialogFragment.title");
        this.Messages_gKt = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
        this.FlutterError = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
        this.ColorUtils = bundle.getCharSequence("PreferenceDialogFragment.message");
        this.ColorUtilsCompanion = bundle.getInt("PreferenceDialogFragment.layout", 0);
        Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
        if (bitmap != null) {
            this.IsEnabledMessageCompanion = new BitmapDrawable(getResources(), bitmap);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.IsEnabledMessage);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.Messages_gKt);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.FlutterError);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.ColorUtils);
        bundle.putInt("PreferenceDialogFragment.layout", this.ColorUtilsCompanion);
        BitmapDrawable bitmapDrawable = this.IsEnabledMessageCompanion;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        this.WakelockPlusApi = -2;
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(requireContext()).setTitle(this.IsEnabledMessage).setIcon(this.IsEnabledMessageCompanion).setPositiveButton(this.Messages_gKt, this).setNegativeButton(this.FlutterError, this);
        View viewIsEnabledMessageCompanion = IsEnabledMessageCompanion(requireContext());
        if (viewIsEnabledMessageCompanion != null) {
            FlutterError(viewIsEnabledMessageCompanion);
            negativeButton.setView(viewIsEnabledMessageCompanion);
        } else {
            negativeButton.setMessage(this.ColorUtils);
        }
        FlutterError(negativeButton);
        AlertDialog alertDialogCreate = negativeButton.create();
        if (IsEnabledMessageCompanion()) {
            ColorUtils(alertDialogCreate);
        }
        return alertDialogCreate;
    }

    public DialogPreference FlutterError() {
        if (this.ToggleMessageCompanion == null) {
            requireArguments().getString(Constants.KEY);
            this.ToggleMessageCompanion = (DialogPreference) ((DialogPreference.TargetFragment) getTargetFragment()).F_();
        }
        return this.ToggleMessageCompanion;
    }

    private void ColorUtils(Dialog dialog) {
        Window window = dialog.getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            Api30Impl.ColorUtilsCompanion(window);
        } else {
            ColorUtilsCompanion();
        }
    }

    protected View IsEnabledMessageCompanion(Context context) {
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            return null;
        }
        return getLayoutInflater().inflate(i, (ViewGroup) null);
    }

    protected void FlutterError(View view) {
        int i;
        View viewFindViewById = view.findViewById(android.R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.ColorUtils;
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

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        ColorUtilsCompanion(this.WakelockPlusApi == -1);
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static void ColorUtilsCompanion(Window window) {
            window.getDecorView().getWindowInsetsController().show(WindowInsets.Type.ime());
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.WakelockPlusApi = i;
    }
}
