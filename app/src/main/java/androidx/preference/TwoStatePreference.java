package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.preference.Preference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TwoStatePreference extends Preference {
    private CharSequence ColorUtils;
    private boolean ColorUtilsCompanion;
    private boolean FlutterError;
    private CharSequence IsEnabledMessage;
    protected boolean IsEnabledMessageCompanion;

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.preference.Preference
    protected void ColorUtils() {
        super.ColorUtils();
        boolean z = !Messages_gKt();
        if (IsEnabledMessageCompanion(Boolean.valueOf(z))) {
            IsEnabledMessage(z);
        }
    }

    public void IsEnabledMessage(boolean z) {
        boolean z2 = this.IsEnabledMessageCompanion != z;
        if (z2 || !this.FlutterError) {
            this.IsEnabledMessageCompanion = z;
            this.FlutterError = true;
            FlutterError(z);
            if (z2) {
                IsEnabledMessageCompanion(FlutterError());
                IsEnabledMessageCompanion();
            }
        }
    }

    @Override // androidx.preference.Preference
    public boolean FlutterError() {
        if (!this.ColorUtilsCompanion ? this.IsEnabledMessageCompanion : !this.IsEnabledMessageCompanion) {
            if (!super.FlutterError()) {
                return false;
            }
        }
        return true;
    }

    public void WakelockPlusApiCompanion(CharSequence charSequence) {
        this.IsEnabledMessage = charSequence;
        if (Messages_gKt()) {
            IsEnabledMessageCompanion();
        }
    }

    public void IsEnabledMessageCompanion(CharSequence charSequence) {
        this.ColorUtils = charSequence;
        if (Messages_gKt()) {
            return;
        }
        IsEnabledMessageCompanion();
    }

    @Override // androidx.preference.Preference
    protected Object IsEnabledMessageCompanion(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    protected void IsEnabledMessage(PreferenceViewHolder preferenceViewHolder) {
        IsEnabledMessageCompanion(preferenceViewHolder.FlutterError(android.R.id.summary));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void IsEnabledMessageCompanion(android.view.View r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof android.widget.TextView
            if (r0 != 0) goto L5
            return
        L5:
            android.widget.TextView r4 = (android.widget.TextView) r4
            boolean r0 = r3.IsEnabledMessageCompanion
            r1 = 0
            if (r0 == 0) goto L1a
            java.lang.CharSequence r0 = r3.IsEnabledMessage
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1a
            java.lang.CharSequence r0 = r3.IsEnabledMessage
            r4.setText(r0)
            goto L2b
        L1a:
            boolean r0 = r3.IsEnabledMessageCompanion
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r3.ColorUtils
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r3.ColorUtils
            r4.setText(r0)
        L2b:
            r0 = r1
            goto L2e
        L2d:
            r0 = 1
        L2e:
            if (r0 == 0) goto L3e
            java.lang.CharSequence r0 = r3.WakelockPlusApiCompanion()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L41
            r4.setText(r0)
            goto L43
        L3e:
            if (r0 != 0) goto L41
            goto L43
        L41:
            r1 = 8
        L43:
            int r0 = r4.getVisibility()
            if (r1 == r0) goto L4c
            r4.setVisibility(r1)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.TwoStatePreference.IsEnabledMessageCompanion(android.view.View):void");
    }

    @Override // androidx.preference.Preference
    protected Parcelable IsEnabledMessage() {
        Parcelable parcelableIsEnabledMessage = super.IsEnabledMessage();
        if (IEngagementSignalsCallbackDefault()) {
            return parcelableIsEnabledMessage;
        }
        SavedState savedState = new SavedState(parcelableIsEnabledMessage);
        savedState.mChecked = Messages_gKt();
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
        IsEnabledMessage(savedState.mChecked);
    }

    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.preference.TwoStatePreference.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        boolean mChecked;

        SavedState(Parcel parcel) {
            super(parcel);
            this.mChecked = parcel.readInt() == 1;
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mChecked ? 1 : 0);
        }
    }

    public void ColorUtilsCompanion(boolean z) {
        this.ColorUtilsCompanion = z;
    }

    public boolean Messages_gKt() {
        return this.IsEnabledMessageCompanion;
    }
}
