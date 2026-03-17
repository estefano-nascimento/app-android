package androidx.preference;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PreferenceGroupAdapter extends RecyclerView.Adapter<PreferenceViewHolder> implements Preference.OnPreferenceChangeInternalListener, PreferenceGroup.PreferencePositionCallback {
    private final PreferenceGroup ColorUtils;
    List<Preference> ColorUtilsCompanion;
    private final List<PreferenceResourceDescriptor> FlutterError;
    final Runnable IsEnabledMessage = new Runnable() { // from class: androidx.preference.PreferenceGroupAdapter.1
        @Override // java.lang.Runnable
        public void run() {
            PreferenceGroupAdapter.this.ColorUtils();
        }
    };
    final Handler IsEnabledMessageCompanion = new Handler(Looper.getMainLooper());
    private List<Preference> ToggleMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        PreferenceViewHolder preferenceViewHolder = (PreferenceViewHolder) viewHolder;
        Preference preference = (i < 0 || i >= getItemCount()) ? null : this.ColorUtilsCompanion.get(i);
        if (preferenceViewHolder.itemView.getBackground() != preferenceViewHolder.ColorUtils) {
            ViewCompat.ColorUtilsCompanion(preferenceViewHolder.itemView, preferenceViewHolder.ColorUtils);
        }
        TextView textView = (TextView) preferenceViewHolder.FlutterError(android.R.id.title);
        if (textView != null && preferenceViewHolder.ColorUtilsCompanion != null && !textView.getTextColors().equals(preferenceViewHolder.ColorUtilsCompanion)) {
            textView.setTextColor(preferenceViewHolder.ColorUtilsCompanion);
        }
        preference.ColorUtilsCompanion(preferenceViewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        PreferenceResourceDescriptor preferenceResourceDescriptor = this.FlutterError.get(i);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, R.styleable.IsEnabledMessage);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.IsEnabledMessageCompanion);
        if (drawable == null) {
            drawable = AppCompatResources.ColorUtilsCompanion(viewGroup.getContext(), android.R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(preferenceResourceDescriptor.ColorUtilsCompanion, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            ViewCompat.ColorUtilsCompanion(viewInflate, drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(android.R.id.widget_frame);
        if (viewGroup2 != null) {
            if (preferenceResourceDescriptor.IsEnabledMessageCompanion != 0) {
                layoutInflaterFrom.inflate(preferenceResourceDescriptor.IsEnabledMessageCompanion, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new PreferenceViewHolder(viewInflate);
    }

    public PreferenceGroupAdapter(PreferenceGroup preferenceGroup) {
        this.ColorUtils = preferenceGroup;
        preferenceGroup.IsEnabledMessage(this);
        this.ToggleMessageCompanion = new ArrayList();
        this.ColorUtilsCompanion = new ArrayList();
        this.FlutterError = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            setHasStableIds(((PreferenceScreen) preferenceGroup).IsEnabledMessageCompanion);
        } else {
            setHasStableIds(true);
        }
        ColorUtils();
    }

    final void ColorUtils() {
        Iterator<Preference> it = this.ToggleMessageCompanion.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessage((Preference.OnPreferenceChangeInternalListener) null);
        }
        ArrayList arrayList = new ArrayList(this.ToggleMessageCompanion.size());
        this.ToggleMessageCompanion = arrayList;
        ColorUtils(arrayList, this.ColorUtils);
        final List<Preference> list = this.ColorUtilsCompanion;
        final List<Preference> listColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils);
        this.ColorUtilsCompanion = listColorUtilsCompanion;
        PreferenceManager preferenceManagerICustomTabsCallback = this.ColorUtils.ICustomTabsCallback();
        if (preferenceManagerICustomTabsCallback == null || preferenceManagerICustomTabsCallback.ColorUtilsCompanion == null) {
            notifyDataSetChanged();
        } else {
            final PreferenceManager.PreferenceComparisonCallback preferenceComparisonCallback = preferenceManagerICustomTabsCallback.ColorUtilsCompanion;
            DiffUtil.IsEnabledMessageCompanion(new DiffUtil.Callback() { // from class: androidx.preference.PreferenceGroupAdapter.2
                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                /* JADX INFO: renamed from: getOldListSize */
                public int getFlutterError() {
                    return list.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                /* JADX INFO: renamed from: getNewListSize */
                public int getColorUtils() {
                    return listColorUtilsCompanion.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public boolean areItemsTheSame(int i, int i2) {
                    return preferenceComparisonCallback.IsEnabledMessage((Preference) list.get(i), (Preference) listColorUtilsCompanion.get(i2));
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public boolean areContentsTheSame(int i, int i2) {
                    return preferenceComparisonCallback.ColorUtils((Preference) list.get(i), (Preference) listColorUtilsCompanion.get(i2));
                }
            }).IsEnabledMessage(new AdapterListUpdateCallback(this));
        }
        Iterator<Preference> it2 = this.ToggleMessageCompanion.iterator();
        while (it2.hasNext()) {
            it2.next().ToggleMessage();
        }
    }

    private List<Preference> ColorUtilsCompanion(final PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = preferenceGroup.ColorUtilsCompanion.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Preference preference = preferenceGroup.ColorUtilsCompanion.get(i2);
            if (preference.ICustomTabsService_Parcel()) {
                if (preferenceGroup.FlutterError == Integer.MAX_VALUE || i < preferenceGroup.FlutterError) {
                    arrayList.add(preference);
                } else {
                    arrayList2.add(preference);
                }
                if (preference instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preference;
                    if (!preferenceGroup2.Messages_gKt()) {
                        continue;
                    } else {
                        if (preferenceGroup.FlutterError != Integer.MAX_VALUE && preferenceGroup2.FlutterError != Integer.MAX_VALUE) {
                            throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                        }
                        for (Preference preference2 : ColorUtilsCompanion(preferenceGroup2)) {
                            if (preferenceGroup.FlutterError == Integer.MAX_VALUE || i < preferenceGroup.FlutterError) {
                                arrayList.add(preference2);
                            } else {
                                arrayList2.add(preference2);
                            }
                            i++;
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        if (preferenceGroup.FlutterError != Integer.MAX_VALUE && i > preferenceGroup.FlutterError) {
            ExpandButton expandButton = new ExpandButton(preferenceGroup.WakelockPlusApi(), arrayList2, preferenceGroup.ColorUtilsCompanion());
            expandButton.FlutterError(new Preference.OnPreferenceClickListener() { // from class: androidx.preference.PreferenceGroupAdapter.3
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean IsEnabledMessageCompanion() {
                    preferenceGroup.FlutterError = Integer.MAX_VALUE;
                    PreferenceGroupAdapter preferenceGroupAdapter = PreferenceGroupAdapter.this;
                    preferenceGroupAdapter.IsEnabledMessageCompanion.removeCallbacks(preferenceGroupAdapter.IsEnabledMessage);
                    preferenceGroupAdapter.IsEnabledMessageCompanion.post(preferenceGroupAdapter.IsEnabledMessage);
                    PreferenceGroup.OnExpandButtonClickListener onExpandButtonClickListener = preferenceGroup.IsEnabledMessage;
                    return true;
                }
            });
            arrayList.add(expandButton);
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.ColorUtilsCompanion.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (hasStableIds()) {
            return ((i < 0 || i >= getItemCount()) ? null : this.ColorUtilsCompanion.get(i)).ColorUtilsCompanion();
        }
        return -1L;
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeInternalListener
    public final void IsEnabledMessageCompanion(Preference preference) {
        int iIndexOf = this.ColorUtilsCompanion.indexOf(preference);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf, preference);
        }
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeInternalListener
    public final void FlutterError() {
        this.IsEnabledMessageCompanion.removeCallbacks(this.IsEnabledMessage);
        this.IsEnabledMessageCompanion.post(this.IsEnabledMessage);
    }

    @Override // androidx.preference.PreferenceGroup.PreferencePositionCallback
    public final int IsEnabledMessageCompanion(String str) {
        int size = this.ColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(str, this.ColorUtilsCompanion.get(i).WakelockPlusApiCompanionExternalSyntheticLambda0())) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.preference.PreferenceGroup.PreferencePositionCallback
    public final int ColorUtilsCompanion(Preference preference) {
        int size = this.ColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            Preference preference2 = this.ColorUtilsCompanion.get(i);
            if (preference2 != null && preference2.equals(preference)) {
                return i;
            }
        }
        return -1;
    }

    static class PreferenceResourceDescriptor {
        int ColorUtilsCompanion;
        String IsEnabledMessage;
        int IsEnabledMessageCompanion;

        PreferenceResourceDescriptor(Preference preference) {
            this.IsEnabledMessage = preference.getClass().getName();
            this.ColorUtilsCompanion = preference.ICustomTabsCallbackDefault();
            this.IsEnabledMessageCompanion = preference.ICustomTabsCallback_Parcel();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof PreferenceResourceDescriptor)) {
                return false;
            }
            PreferenceResourceDescriptor preferenceResourceDescriptor = (PreferenceResourceDescriptor) obj;
            return this.ColorUtilsCompanion == preferenceResourceDescriptor.ColorUtilsCompanion && this.IsEnabledMessageCompanion == preferenceResourceDescriptor.IsEnabledMessageCompanion && TextUtils.equals(this.IsEnabledMessage, preferenceResourceDescriptor.IsEnabledMessage);
        }

        public int hashCode() {
            int i = this.ColorUtilsCompanion;
            return ((((i + 527) * 31) + this.IsEnabledMessageCompanion) * 31) + this.IsEnabledMessage.hashCode();
        }
    }

    private void ColorUtils(List<Preference> list, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.ColorUtilsCompanion);
        }
        int size = preferenceGroup.ColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            Preference preference = preferenceGroup.ColorUtilsCompanion.get(i);
            list.add(preference);
            PreferenceResourceDescriptor preferenceResourceDescriptor = new PreferenceResourceDescriptor(preference);
            if (!this.FlutterError.contains(preferenceResourceDescriptor)) {
                this.FlutterError.add(preferenceResourceDescriptor);
            }
            if (preference instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preference;
                if (preferenceGroup2.Messages_gKt()) {
                    ColorUtils(list, preferenceGroup2);
                }
            }
            preference.IsEnabledMessage(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        PreferenceResourceDescriptor preferenceResourceDescriptor = new PreferenceResourceDescriptor((i < 0 || i >= getItemCount()) ? null : this.ColorUtilsCompanion.get(i));
        int iIndexOf = this.FlutterError.indexOf(preferenceResourceDescriptor);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = this.FlutterError.size();
        this.FlutterError.add(preferenceResourceDescriptor);
        return size;
    }
}
