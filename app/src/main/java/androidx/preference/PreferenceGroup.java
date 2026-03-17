package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.collection.SimpleArrayMap;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PreferenceGroup extends Preference {
    final SimpleArrayMap<String, Long> ColorUtils;
    final List<Preference> ColorUtilsCompanion;
    int FlutterError;
    OnExpandButtonClickListener IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private final Runnable Messages_gKt;
    private int ToggleMessage;
    private boolean ToggleMessageCompanion;
    private final Handler WakelockPlusApi;

    public interface OnExpandButtonClickListener {
    }

    public interface PreferencePositionCallback {
        int ColorUtilsCompanion(Preference preference);

        int IsEnabledMessageCompanion(String str);
    }

    protected boolean Messages_gKt() {
        return true;
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, 0);
        this.ColorUtils = new SimpleArrayMap<>();
        this.WakelockPlusApi = new Handler(Looper.getMainLooper());
        this.ToggleMessageCompanion = true;
        this.ToggleMessage = 0;
        this.IsEnabledMessageCompanion = false;
        this.FlutterError = Integer.MAX_VALUE;
        this.IsEnabledMessage = null;
        this.Messages_gKt = new Runnable() { // from class: androidx.preference.PreferenceGroup.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    PreferenceGroup.this.ColorUtils.clear();
                }
            }
        };
        this.ColorUtilsCompanion = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.INotificationSideChannelDefault, i, 0);
        this.ToggleMessageCompanion = TypedArrayUtils.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.ITrustedWebActivityServiceStub, R.styleable.ITrustedWebActivityServiceStub, true);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.INotificationSideChannel)) {
            int i3 = R.styleable.INotificationSideChannel;
            int iColorUtils = TypedArrayUtils.ColorUtils(typedArrayObtainStyledAttributes, i3, i3);
            if (iColorUtils != Integer.MAX_VALUE) {
                ICustomTabsService();
            }
            this.FlutterError = iColorUtils;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final <T extends Preference> T ColorUtils(CharSequence charSequence) {
        T t;
        if (charSequence == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (TextUtils.equals(WakelockPlusApiCompanionExternalSyntheticLambda0(), charSequence)) {
            return this;
        }
        int size = this.ColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            T t2 = (T) this.ColorUtilsCompanion.get(i);
            if (TextUtils.equals(t2.WakelockPlusApiCompanionExternalSyntheticLambda0(), charSequence)) {
                return t2;
            }
            if ((t2 instanceof PreferenceGroup) && (t = (T) ((PreferenceGroup) t2).ColorUtils(charSequence)) != null) {
                return t;
            }
        }
        return null;
    }

    @Override // androidx.preference.Preference
    public void ICustomTabsServiceStub() {
        super.ICustomTabsServiceStub();
        this.IsEnabledMessageCompanion = true;
        int size = this.ColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            this.ColorUtilsCompanion.get(i).ICustomTabsServiceStub();
        }
    }

    @Override // androidx.preference.Preference
    public void IEngagementSignalsCallback_Parcel() {
        super.IEngagementSignalsCallback_Parcel();
        this.IsEnabledMessageCompanion = false;
        int size = this.ColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            this.ColorUtilsCompanion.get(i).IEngagementSignalsCallback_Parcel();
        }
    }

    @Override // androidx.preference.Preference
    public void IsEnabledMessageCompanion(boolean z) {
        super.IsEnabledMessageCompanion(z);
        int size = this.ColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            this.ColorUtilsCompanion.get(i).IsEnabledMessage(this, z);
        }
    }

    @Override // androidx.preference.Preference
    protected void ColorUtilsCompanion(Bundle bundle) {
        super.ColorUtilsCompanion(bundle);
        int size = this.ColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            this.ColorUtilsCompanion.get(i).ColorUtilsCompanion(bundle);
        }
    }

    @Override // androidx.preference.Preference
    protected void IsEnabledMessageCompanion(Bundle bundle) {
        super.IsEnabledMessageCompanion(bundle);
        int size = this.ColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            this.ColorUtilsCompanion.get(i).IsEnabledMessageCompanion(bundle);
        }
    }

    @Override // androidx.preference.Preference
    protected Parcelable IsEnabledMessage() {
        return new SavedState(super.IsEnabledMessage(), this.FlutterError);
    }

    @Override // androidx.preference.Preference
    protected void IsEnabledMessage(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.IsEnabledMessage(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.FlutterError = savedState.mInitialExpandedChildrenCount;
        super.IsEnabledMessage(savedState.getSuperState());
    }

    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.preference.PreferenceGroup.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int mInitialExpandedChildrenCount;

        SavedState(Parcel parcel) {
            super(parcel);
            this.mInitialExpandedChildrenCount = parcel.readInt();
        }

        SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.mInitialExpandedChildrenCount = i;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mInitialExpandedChildrenCount);
        }
    }
}
