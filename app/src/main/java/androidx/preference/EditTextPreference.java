package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.Preference;

/* JADX INFO: loaded from: classes6.dex */
public class EditTextPreference extends DialogPreference {
    String ToggleMessage;
    OnBindEditTextListener ToggleMessageCompanion;

    public interface OnBindEditTextListener {
    }

    private EditTextPreference(Context context, AttributeSet attributeSet, int i, byte b) {
        super(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ICustomTabsCallbackStub, i, 0);
        int i2 = R.styleable.ICustomTabsCallbackStubProxy;
        if (TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, i2, i2, false)) {
            IsEnabledMessage(SimpleSummaryProvider.IsEnabledMessageCompanion());
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public EditTextPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, (byte) 0);
    }

    public EditTextPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, TypedArrayUtils.IsEnabledMessageCompanion(context, R.attr.IsEnabledMessage, android.R.attr.editTextPreferenceStyle));
    }

    public final void IsEnabledMessage(String str) {
        boolean zFlutterError = FlutterError();
        this.ToggleMessage = str;
        IsEnabledMessageCompanion(str);
        boolean zFlutterError2 = FlutterError();
        if (zFlutterError2 != zFlutterError) {
            IsEnabledMessageCompanion(zFlutterError2);
        }
        IsEnabledMessageCompanion();
    }

    @Override // androidx.preference.Preference
    protected Object IsEnabledMessageCompanion(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // androidx.preference.Preference
    public boolean FlutterError() {
        return TextUtils.isEmpty(this.ToggleMessage) || super.FlutterError();
    }

    @Override // androidx.preference.Preference
    protected Parcelable IsEnabledMessage() {
        Parcelable parcelableIsEnabledMessage = super.IsEnabledMessage();
        if (IEngagementSignalsCallbackDefault()) {
            return parcelableIsEnabledMessage;
        }
        SavedState savedState = new SavedState(parcelableIsEnabledMessage);
        savedState.mText = this.ToggleMessage;
        return savedState;
    }

    @Override // androidx.preference.Preference
    protected void IsEnabledMessage(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.IsEnabledMessage(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.IsEnabledMessage(savedState.getSuperState());
        IsEnabledMessage(savedState.mText);
    }

    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.preference.EditTextPreference.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        String mText;

        SavedState(Parcel parcel) {
            super(parcel);
            this.mText = parcel.readString();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.mText);
        }
    }

    public static final class SimpleSummaryProvider implements Preference.SummaryProvider<EditTextPreference> {
        private static SimpleSummaryProvider ColorUtils;

        @Override // androidx.preference.Preference.SummaryProvider
        public final /* synthetic */ CharSequence ColorUtils(Preference preference) {
            EditTextPreference editTextPreference = (EditTextPreference) preference;
            if (TextUtils.isEmpty(editTextPreference.ToggleMessage)) {
                return editTextPreference.WakelockPlusApi().getString(R.string.IsEnabledMessageCompanion);
            }
            return editTextPreference.ToggleMessage;
        }

        private SimpleSummaryProvider() {
        }

        public static SimpleSummaryProvider IsEnabledMessageCompanion() {
            if (ColorUtils == null) {
                ColorUtils = new SimpleSummaryProvider();
            }
            return ColorUtils;
        }
    }
}
