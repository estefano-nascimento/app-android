package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.Preference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class MultiSelectListPreference extends DialogPreference {
    CharSequence[] ToggleMessage;
    Set<String> ToggleMessageCompanion;
    CharSequence[] WakelockPlusApi;

    private MultiSelectListPreference(Context context, AttributeSet attributeSet, int i, byte b) {
        super(context, attributeSet, i, 0);
        this.ToggleMessageCompanion = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IEngagementSignalsCallbackStubProxy, i, 0);
        this.WakelockPlusApi = TypedArrayUtils.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.IPostMessageService, R.styleable.IEngagementSignalsCallbackStub);
        this.ToggleMessage = TypedArrayUtils.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.IEngagementSignalsCallback_Parcel, R.styleable.IPostMessageServiceDefault);
        typedArrayObtainStyledAttributes.recycle();
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, (byte) 0);
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, TypedArrayUtils.IsEnabledMessageCompanion(context, R.attr.ColorUtils, android.R.attr.dialogPreferenceStyle));
    }

    public final void FlutterError(Set<String> set) {
        this.ToggleMessageCompanion.clear();
        this.ToggleMessageCompanion.addAll(set);
        IsEnabledMessageCompanion(set);
        IsEnabledMessageCompanion();
    }

    @Override // androidx.preference.Preference
    protected Object IsEnabledMessageCompanion(TypedArray typedArray, int i) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    @Override // androidx.preference.Preference
    protected Parcelable IsEnabledMessage() {
        Parcelable parcelableIsEnabledMessage = super.IsEnabledMessage();
        if (IEngagementSignalsCallbackDefault()) {
            return parcelableIsEnabledMessage;
        }
        SavedState savedState = new SavedState(parcelableIsEnabledMessage);
        savedState.mValues = this.ToggleMessageCompanion;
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
        Set<String> set = savedState.mValues;
        this.ToggleMessageCompanion.clear();
        this.ToggleMessageCompanion.addAll(set);
        IsEnabledMessageCompanion(set);
        IsEnabledMessageCompanion();
    }

    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.preference.MultiSelectListPreference.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        Set<String> mValues;

        SavedState(Parcel parcel) {
            super(parcel);
            int i = parcel.readInt();
            this.mValues = new HashSet();
            String[] strArr = new String[i];
            parcel.readStringArray(strArr);
            Collections.addAll(this.mValues, strArr);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mValues.size());
            Set<String> set = this.mValues;
            parcel.writeStringArray((String[]) set.toArray(new String[set.size()]));
        }
    }
}
