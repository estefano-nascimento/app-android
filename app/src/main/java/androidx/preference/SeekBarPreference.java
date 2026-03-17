package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.Preference;

/* JADX INFO: loaded from: classes6.dex */
public class SeekBarPreference extends Preference {
    int ColorUtils;
    TextView ColorUtilsCompanion;
    SeekBar FlutterError;
    int IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private final SeekBar.OnSeekBarChangeListener Messages_gKt;
    boolean ToggleMessage;
    private int ToggleMessageCompanion;
    private int WakelockPlusApi;
    boolean WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final View.OnKeyListener WakelockPlusApiCompanionExternalSyntheticLambda1;

    private SeekBarPreference(Context context, AttributeSet attributeSet, int i, byte b) {
        super(context, attributeSet, i, 0);
        this.Messages_gKt = new SeekBar.OnSeekBarChangeListener() { // from class: androidx.preference.SeekBarPreference.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                if (z && (SeekBarPreference.this.WakelockPlusApiCompanion || !SeekBarPreference.this.ToggleMessage)) {
                    SeekBarPreference.this.IsEnabledMessage(seekBar);
                    return;
                }
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                int i3 = i2 + seekBarPreference.ColorUtils;
                TextView textView = seekBarPreference.ColorUtilsCompanion;
                if (textView != null) {
                    textView.setText(String.valueOf(i3));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                SeekBarPreference.this.ToggleMessage = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                SeekBarPreference.this.ToggleMessage = false;
                if (seekBar.getProgress() + SeekBarPreference.this.ColorUtils != SeekBarPreference.this.IsEnabledMessage) {
                    SeekBarPreference.this.IsEnabledMessage(seekBar);
                }
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new View.OnKeyListener() { // from class: androidx.preference.SeekBarPreference.2
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i2, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                if ((!SeekBarPreference.this.IsEnabledMessageCompanion && (i2 == 21 || i2 == 22)) || i2 == 23 || i2 == 66 || SeekBarPreference.this.FlutterError == null) {
                    return false;
                }
                return SeekBarPreference.this.FlutterError.onKeyDown(i2, keyEvent);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatMediaBrowserImplBase2, i, 0);
        this.ColorUtils = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1, 100);
        int i3 = this.ColorUtils;
        i2 = i2 < i3 ? i3 : i2;
        if (i2 != this.ToggleMessageCompanion) {
            this.ToggleMessageCompanion = i2;
            IsEnabledMessageCompanion();
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaBrowserCompatMediaBrowserServiceCallbackImpl, 0);
        if (i4 != this.WakelockPlusApi) {
            this.WakelockPlusApi = Math.min(this.ToggleMessageCompanion - this.ColorUtils, Math.abs(i4));
            IsEnabledMessageCompanion();
        }
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2, true);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatMediaItem, false);
        this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatSearchResultReceiver, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, (byte) 0);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.WakelockPlusApiCodec);
    }

    @Override // androidx.preference.Preference
    public void ColorUtilsCompanion(PreferenceViewHolder preferenceViewHolder) {
        super.ColorUtilsCompanion(preferenceViewHolder);
        preferenceViewHolder.itemView.setOnKeyListener(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.FlutterError = (SeekBar) preferenceViewHolder.FlutterError(R.id.ToggleMessageCompanion);
        TextView textView = (TextView) preferenceViewHolder.FlutterError(R.id.WakelockPlusApi);
        this.ColorUtilsCompanion = textView;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.ColorUtilsCompanion = null;
        }
        SeekBar seekBar = this.FlutterError;
        if (seekBar == null) {
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.Messages_gKt);
        this.FlutterError.setMax(this.ToggleMessageCompanion - this.ColorUtils);
        int i = this.WakelockPlusApi;
        if (i != 0) {
            this.FlutterError.setKeyProgressIncrement(i);
        } else {
            this.WakelockPlusApi = this.FlutterError.getKeyProgressIncrement();
        }
        this.FlutterError.setProgress(this.IsEnabledMessage - this.ColorUtils);
        int i2 = this.IsEnabledMessage;
        TextView textView2 = this.ColorUtilsCompanion;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i2));
        }
        this.FlutterError.setEnabled(ICustomTabsCallbackStubProxy());
    }

    @Override // androidx.preference.Preference
    protected Object IsEnabledMessageCompanion(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    final void IsEnabledMessage(SeekBar seekBar) {
        int progress = this.ColorUtils + seekBar.getProgress();
        if (progress != this.IsEnabledMessage) {
            if (IsEnabledMessageCompanion(Integer.valueOf(progress))) {
                int i = this.ColorUtils;
                if (progress < i) {
                    progress = i;
                }
                int i2 = this.ToggleMessageCompanion;
                if (progress > i2) {
                    progress = i2;
                }
                if (progress != this.IsEnabledMessage) {
                    this.IsEnabledMessage = progress;
                    TextView textView = this.ColorUtilsCompanion;
                    if (textView != null) {
                        textView.setText(String.valueOf(progress));
                    }
                    ColorUtilsCompanion(progress);
                    return;
                }
                return;
            }
            seekBar.setProgress(this.IsEnabledMessage - this.ColorUtils);
            int i3 = this.IsEnabledMessage;
            TextView textView2 = this.ColorUtilsCompanion;
            if (textView2 != null) {
                textView2.setText(String.valueOf(i3));
            }
        }
    }

    @Override // androidx.preference.Preference
    protected Parcelable IsEnabledMessage() {
        Parcelable parcelableIsEnabledMessage = super.IsEnabledMessage();
        if (IEngagementSignalsCallbackDefault()) {
            return parcelableIsEnabledMessage;
        }
        SavedState savedState = new SavedState(parcelableIsEnabledMessage);
        savedState.mSeekBarValue = this.IsEnabledMessage;
        savedState.mMin = this.ColorUtils;
        savedState.mMax = this.ToggleMessageCompanion;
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
        this.IsEnabledMessage = savedState.mSeekBarValue;
        this.ColorUtils = savedState.mMin;
        this.ToggleMessageCompanion = savedState.mMax;
        IsEnabledMessageCompanion();
    }

    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.preference.SeekBarPreference.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int mMax;
        int mMin;
        int mSeekBarValue;

        SavedState(Parcel parcel) {
            super(parcel);
            this.mSeekBarValue = parcel.readInt();
            this.mMin = parcel.readInt();
            this.mMax = parcel.readInt();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mSeekBarValue);
            parcel.writeInt(this.mMin);
            parcel.writeInt(this.mMax);
        }
    }
}
