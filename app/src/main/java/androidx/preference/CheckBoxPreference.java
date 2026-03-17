package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.core.content.res.TypedArrayUtils;

/* JADX INFO: loaded from: classes6.dex */
public class CheckBoxPreference extends TwoStatePreference {
    private final Listener ColorUtils;

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, (byte) 0);
    }

    private CheckBoxPreference(Context context, AttributeSet attributeSet, int i, byte b) {
        super(context, attributeSet, i, 0);
        this.ColorUtils = new Listener();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FlutterError, i, 0);
        WakelockPlusApiCompanion(TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.Messages_gKt, R.styleable.WakelockPlusApi));
        IsEnabledMessageCompanion((CharSequence) TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.ToggleMessageCompanion, R.styleable.ColorUtils));
        ColorUtilsCompanion(TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.WakelockPlusApiCompanion, R.styleable.ColorUtilsCompanion, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, TypedArrayUtils.IsEnabledMessageCompanion(context, R.attr.ColorUtilsCompanion, android.R.attr.checkBoxPreferenceStyle));
    }

    @Override // androidx.preference.Preference
    public void ColorUtilsCompanion(PreferenceViewHolder preferenceViewHolder) {
        super.ColorUtilsCompanion(preferenceViewHolder);
        ColorUtils(preferenceViewHolder.FlutterError(android.R.id.checkbox));
        IsEnabledMessage(preferenceViewHolder);
    }

    @Override // androidx.preference.Preference
    protected void IsEnabledMessage(View view) {
        super.IsEnabledMessage(view);
        if (((AccessibilityManager) WakelockPlusApi().getSystemService("accessibility")).isEnabled()) {
            ColorUtils(view.findViewById(android.R.id.checkbox));
            IsEnabledMessageCompanion(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ColorUtils(View view) {
        boolean z = view instanceof CompoundButton;
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.IsEnabledMessageCompanion);
        }
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.ColorUtils);
        }
    }

    class Listener implements CompoundButton.OnCheckedChangeListener {
        Listener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!CheckBoxPreference.this.IsEnabledMessageCompanion(Boolean.valueOf(z))) {
                compoundButton.setChecked(!z);
            } else {
                CheckBoxPreference.this.IsEnabledMessage(z);
            }
        }
    }
}
