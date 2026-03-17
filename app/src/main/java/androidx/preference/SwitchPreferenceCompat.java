package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.res.TypedArrayUtils;

/* JADX INFO: loaded from: classes6.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    private CharSequence ColorUtils;
    private final Listener FlutterError;
    private CharSequence IsEnabledMessage;

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.FlutterError = new Listener();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatMediaItem1, i, i2);
        WakelockPlusApiCompanion(TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.MediaMetadataCompat1, R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26));
        IsEnabledMessageCompanion((CharSequence) TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.MediaDescriptionCompat, R.styleable.MediaBrowserCompatSubscription));
        FlutterError((CharSequence) TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.MediaDescriptionCompatApi21Impl, R.styleable.MediaDescriptionCompat1));
        ColorUtils((CharSequence) TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.MediaDescriptionCompatApi23Impl, R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21));
        ColorUtilsCompanion(TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaBrowserCompatSubscriptionCallback, R.styleable.MediaBrowserCompatSearchCallback, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.WakelockPlusApiCompanioncodec2);
    }

    @Override // androidx.preference.Preference
    public void ColorUtilsCompanion(PreferenceViewHolder preferenceViewHolder) {
        super.ColorUtilsCompanion(preferenceViewHolder);
        ColorUtilsCompanion(preferenceViewHolder.FlutterError(R.id.WakelockPlusApiCompanion));
        IsEnabledMessage(preferenceViewHolder);
    }

    public void FlutterError(CharSequence charSequence) {
        this.ColorUtils = charSequence;
        IsEnabledMessageCompanion();
    }

    public void ColorUtils(CharSequence charSequence) {
        this.IsEnabledMessage = charSequence;
        IsEnabledMessageCompanion();
    }

    @Override // androidx.preference.Preference
    protected void IsEnabledMessage(View view) {
        super.IsEnabledMessage(view);
        ColorUtils(view);
    }

    private void ColorUtils(View view) {
        if (((AccessibilityManager) WakelockPlusApi().getSystemService("accessibility")).isEnabled()) {
            ColorUtilsCompanion(view.findViewById(R.id.WakelockPlusApiCompanion));
            IsEnabledMessageCompanion(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ColorUtilsCompanion(View view) {
        boolean z = view instanceof SwitchCompat;
        if (z) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.IsEnabledMessageCompanion);
        }
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.ColorUtils);
            switchCompat.setTextOff(this.IsEnabledMessage);
            switchCompat.setOnCheckedChangeListener(this.FlutterError);
        }
    }

    class Listener implements CompoundButton.OnCheckedChangeListener {
        Listener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!SwitchPreferenceCompat.this.IsEnabledMessageCompanion(Boolean.valueOf(z))) {
                compoundButton.setChecked(!z);
            } else {
                SwitchPreferenceCompat.this.IsEnabledMessage(z);
            }
        }
    }
}
