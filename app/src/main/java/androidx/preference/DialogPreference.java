package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DialogPreference extends Preference {
    CharSequence ColorUtils;
    Drawable ColorUtilsCompanion;
    CharSequence FlutterError;
    CharSequence IsEnabledMessage;
    int IsEnabledMessageCompanion;
    CharSequence Messages_gKt;

    public interface TargetFragment {
        <T extends Preference> T F_();
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ToggleMessage, i, i2);
        String strFlutterError = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable._BOUNDARY, R.styleable.ArtificialStackFrames);
        this.FlutterError = strFlutterError;
        if (strFlutterError == null) {
            this.FlutterError = ICustomTabsServiceDefault();
        }
        this.IsEnabledMessage = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.CoroutineDebuggingKt, R.styleable.WakelockPlusApiCodec);
        this.ColorUtilsCompanion = TypedArrayUtils.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ICustomTabsCallback, R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.Messages_gKt = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.ICustomTabsCallback_Parcel, R.styleable._CREATION);
        this.ColorUtils = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes, R.styleable.ICustomTabsService, R.styleable.WakelockPlusApiCompanioncodec2);
        this.IsEnabledMessageCompanion = TypedArrayUtils.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.ICustomTabsCallbackDefault, R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, TypedArrayUtils.IsEnabledMessageCompanion(context, R.attr.ColorUtils, android.R.attr.dialogPreferenceStyle));
    }

    @Override // androidx.preference.Preference
    protected void ColorUtils() {
        ICustomTabsCallback();
    }
}
