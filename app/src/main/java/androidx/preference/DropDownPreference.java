package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes6.dex */
public class DropDownPreference extends ListPreference {
    private final AdapterView.OnItemSelectedListener ArtificialStackFrames;
    private final ArrayAdapter ToggleMessage;
    private Spinner WakelockPlusApiCodec;
    private final Context WakelockPlusApiCompanionExternalSyntheticLambda1;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.IsEnabledMessageCompanion);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, (byte) 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DropDownPreference(Context context, AttributeSet attributeSet, int i, byte b) {
        super(context, attributeSet, i, 0);
        this.ArtificialStackFrames = new AdapterView.OnItemSelectedListener() { // from class: androidx.preference.DropDownPreference.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                Callback.onItemSelected_enter(view, i2);
                if (i2 >= 0) {
                    try {
                        String string = ((ListPreference) DropDownPreference.this).WakelockPlusApiCompanion[i2].toString();
                        if (!string.equals(((ListPreference) DropDownPreference.this).ToggleMessageCompanion) && DropDownPreference.this.IsEnabledMessageCompanion((Object) string)) {
                            DropDownPreference.this.ColorUtilsCompanion(string);
                        }
                    } finally {
                        Callback.onItemSelected_exit();
                    }
                }
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = context;
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item);
        this.ToggleMessage = arrayAdapter;
        arrayAdapter.clear();
        if (((ListPreference) this).WakelockPlusApi != null) {
            for (CharSequence charSequence : ((ListPreference) this).WakelockPlusApi) {
                this.ToggleMessage.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    protected void ColorUtils() {
        this.WakelockPlusApiCodec.performClick();
    }

    @Override // androidx.preference.Preference
    protected void IsEnabledMessageCompanion() {
        super.IsEnabledMessageCompanion();
        ArrayAdapter arrayAdapter = this.ToggleMessage;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.Preference
    public void ColorUtilsCompanion(PreferenceViewHolder preferenceViewHolder) {
        int length;
        Spinner spinner = (Spinner) preferenceViewHolder.itemView.findViewById(R.id.ToggleMessage);
        this.WakelockPlusApiCodec = spinner;
        spinner.setAdapter((SpinnerAdapter) this.ToggleMessage);
        this.WakelockPlusApiCodec.setOnItemSelectedListener(this.ArtificialStackFrames);
        Spinner spinner2 = this.WakelockPlusApiCodec;
        String str = ((ListPreference) this).ToggleMessageCompanion;
        CharSequence[] charSequenceArr = ((ListPreference) this).WakelockPlusApiCompanion;
        if (str == null || charSequenceArr == null) {
            length = -1;
        } else {
            length = charSequenceArr.length - 1;
            while (length >= 0) {
                if (TextUtils.equals(charSequenceArr[length].toString(), str)) {
                    break;
                } else {
                    length--;
                }
            }
            length = -1;
        }
        spinner2.setSelection(length);
        super.ColorUtilsCompanion(preferenceViewHolder);
    }
}
