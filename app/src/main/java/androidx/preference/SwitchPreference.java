package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import androidx.core.content.res.TypedArrayUtils;

/* JADX INFO: loaded from: classes6.dex */
public class SwitchPreference extends TwoStatePreference {
    private CharSequence ColorUtils;
    private final Listener ColorUtilsCompanion;
    private CharSequence IsEnabledMessage;

    private SwitchPreference(Context context, AttributeSet attributeSet, int i, byte b) {
        super(context, attributeSet, i, 0);
        this.ColorUtilsCompanion = new Listener();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatServiceBinderWrapper, i, 0);
        WakelockPlusApiCompanion(TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.IMediaControllerCallback, R.styleable.RatingCompatStarStyle));
        IsEnabledMessageCompanion((CharSequence) TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.RatingCompat, R.styleable.MediaMetadataCompat));
        this.ColorUtils = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.IMediaControllerCallbackDefault, R.styleable.RatingCompat1);
        IsEnabledMessageCompanion();
        this.IsEnabledMessage = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.IMediaControllerCallbackStub, R.styleable.RatingCompatApi19Impl);
        IsEnabledMessageCompanion();
        ColorUtilsCompanion(TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaMetadataCompatBuilder, R.styleable.MediaDescriptionCompatBuilder, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, (byte) 0);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, TypedArrayUtils.IsEnabledMessageCompanion(context, R.attr.ArtificialStackFrames, android.R.attr.switchPreferenceStyle));
    }

    @Override // androidx.preference.Preference
    public void ColorUtilsCompanion(PreferenceViewHolder preferenceViewHolder) {
        super.ColorUtilsCompanion(preferenceViewHolder);
        FlutterError(preferenceViewHolder.FlutterError(android.R.id.switch_widget));
        IsEnabledMessage(preferenceViewHolder);
    }

    @Override // androidx.preference.Preference
    protected void IsEnabledMessage(View view) {
        super.IsEnabledMessage(view);
        if (((AccessibilityManager) WakelockPlusApi().getSystemService("accessibility")).isEnabled()) {
            FlutterError(view.findViewById(android.R.id.switch_widget));
            IsEnabledMessageCompanion(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void FlutterError(View view) {
        boolean z = view instanceof Switch;
        if (z) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.IsEnabledMessageCompanion);
        }
        if (z) {
            Switch r4 = (Switch) view;
            r4.setTextOn(this.ColorUtils);
            r4.setTextOff(this.IsEnabledMessage);
            r4.setOnCheckedChangeListener(this.ColorUtilsCompanion);
        }
    }

    class Listener implements CompoundButton.OnCheckedChangeListener {
        Listener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!SwitchPreference.this.IsEnabledMessageCompanion(Boolean.valueOf(z))) {
                compoundButton.setChecked(!z);
            } else {
                SwitchPreference.this.IsEnabledMessage(z);
            }
        }
    }
}
