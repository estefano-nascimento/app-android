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
public class ListPreference extends DialogPreference {
    private String ToggleMessage;
    String ToggleMessageCompanion;
    CharSequence[] WakelockPlusApi;
    CharSequence[] WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanioncodec2;

    public ListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ICustomTabsServiceDefault, i, 0);
        this.WakelockPlusApi = TypedArrayUtils.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.IEngagementSignalsCallback, R.styleable.IEngagementSignalsCallbackDefault);
        this.WakelockPlusApiCompanion = TypedArrayUtils.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.ICustomTabsServiceStubProxy, R.styleable.ICustomTabsServiceStub);
        int i3 = R.styleable.ICustomTabsService_Parcel;
        if (TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, i3, i3, false)) {
            IsEnabledMessage(SimpleSummaryProvider.FlutterError());
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R.styleable.ITrustedWebActivityCallbackDefault, i, 0);
        this.ToggleMessage = TypedArrayUtils.FlutterError(typedArrayObtainStyledAttributes2, R.styleable.MediaBrowserCompatMediaBrowserImplBase5, R.styleable.MediaBrowserCompatCustomActionCallback);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, TypedArrayUtils.IsEnabledMessageCompanion(context, R.attr.ColorUtils, android.R.attr.dialogPreferenceStyle));
    }

    @Override // androidx.preference.Preference
    public void IsEnabledMessage(CharSequence charSequence) {
        super.IsEnabledMessage(charSequence);
        if (charSequence == null) {
            this.ToggleMessage = null;
        } else {
            this.ToggleMessage = charSequence.toString();
        }
    }

    @Override // androidx.preference.Preference
    public CharSequence WakelockPlusApiCompanion() {
        if (_BOUNDARY() != null) {
            return _BOUNDARY().ColorUtils(this);
        }
        CharSequence charSequenceMessages_gKt = Messages_gKt();
        CharSequence charSequenceWakelockPlusApiCompanion = super.WakelockPlusApiCompanion();
        String str = this.ToggleMessage;
        if (str == null) {
            return charSequenceWakelockPlusApiCompanion;
        }
        Object[] objArr = new Object[1];
        if (charSequenceMessages_gKt == null) {
            charSequenceMessages_gKt = "";
        }
        objArr[0] = charSequenceMessages_gKt;
        String str2 = String.format(str, objArr);
        return TextUtils.equals(str2, charSequenceWakelockPlusApiCompanion) ? charSequenceWakelockPlusApiCompanion : str2;
    }

    public final void ColorUtilsCompanion(String str) {
        boolean z = !TextUtils.equals(this.ToggleMessageCompanion, str);
        if (z || !this.WakelockPlusApiCompanioncodec2) {
            this.ToggleMessageCompanion = str;
            this.WakelockPlusApiCompanioncodec2 = true;
            IsEnabledMessageCompanion(str);
            if (z) {
                IsEnabledMessageCompanion();
            }
        }
    }

    public final CharSequence Messages_gKt() {
        CharSequence[] charSequenceArr;
        int iIsEnabledMessage = IsEnabledMessage(this.ToggleMessageCompanion);
        if (iIsEnabledMessage < 0 || (charSequenceArr = this.WakelockPlusApi) == null) {
            return null;
        }
        return charSequenceArr[iIsEnabledMessage];
    }

    public final int IsEnabledMessage(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.WakelockPlusApiCompanion) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (TextUtils.equals(this.WakelockPlusApiCompanion[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    @Override // androidx.preference.Preference
    protected Object IsEnabledMessageCompanion(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // androidx.preference.Preference
    protected Parcelable IsEnabledMessage() {
        Parcelable parcelableIsEnabledMessage = super.IsEnabledMessage();
        if (IEngagementSignalsCallbackDefault()) {
            return parcelableIsEnabledMessage;
        }
        SavedState savedState = new SavedState(parcelableIsEnabledMessage);
        savedState.mValue = this.ToggleMessageCompanion;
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
        ColorUtilsCompanion(savedState.mValue);
    }

    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.preference.ListPreference.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        String mValue;

        SavedState(Parcel parcel) {
            super(parcel);
            this.mValue = parcel.readString();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.mValue);
        }
    }

    public static final class SimpleSummaryProvider implements Preference.SummaryProvider<ListPreference> {
        private static SimpleSummaryProvider ColorUtils;

        @Override // androidx.preference.Preference.SummaryProvider
        public final /* synthetic */ CharSequence ColorUtils(Preference preference) {
            ListPreference listPreference = (ListPreference) preference;
            if (TextUtils.isEmpty(listPreference.Messages_gKt())) {
                return listPreference.WakelockPlusApi().getString(R.string.IsEnabledMessageCompanion);
            }
            return listPreference.Messages_gKt();
        }

        private SimpleSummaryProvider() {
        }

        public static SimpleSummaryProvider FlutterError() {
            if (ColorUtils == null) {
                ColorUtils = new SimpleSummaryProvider();
            }
            return ColorUtils;
        }
    }
}
