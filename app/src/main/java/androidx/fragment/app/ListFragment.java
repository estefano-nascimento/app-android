package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes6.dex */
public class ListFragment extends Fragment {
    View ColorUtils;
    View ColorUtilsCompanion;
    ListView FlutterError;
    CharSequence IsEnabledMessage;
    ListAdapter IsEnabledMessageCompanion;
    View Messages_gKt;
    TextView ToggleMessageCompanion;
    boolean WakelockPlusApiCompanion;
    private final Handler WakelockPlusApi = new Handler();
    private final Runnable ArtificialStackFrames = new Runnable() { // from class: androidx.fragment.app.ListFragment.1
        @Override // java.lang.Runnable
        public void run() {
            ListFragment.this.FlutterError.focusableViewAvailable(ListFragment.this.FlutterError);
        }
    };
    private final AdapterView.OnItemClickListener ToggleMessage = new AdapterView.OnItemClickListener() { // from class: androidx.fragment.app.ListFragment.2
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            Callback.onItemClick_enter(view, i);
            try {
            } finally {
                Callback.onItemClick_exit();
            }
        }
    };

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextRequireContext, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(contextRequireContext);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextRequireContext);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ColorUtilsCompanion();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.WakelockPlusApi.removeCallbacks(this.ArtificialStackFrames);
        this.FlutterError = null;
        this.WakelockPlusApiCompanion = false;
        this.ColorUtilsCompanion = null;
        this.Messages_gKt = null;
        this.ColorUtils = null;
        this.ToggleMessageCompanion = null;
        super.onDestroyView();
    }

    private void IsEnabledMessageCompanion(boolean z, boolean z2) {
        ColorUtilsCompanion();
        View view = this.Messages_gKt;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.WakelockPlusApiCompanion == z) {
            return;
        }
        this.WakelockPlusApiCompanion = z;
        if (z) {
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
                this.ColorUtilsCompanion.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            } else {
                view.clearAnimation();
                this.ColorUtilsCompanion.clearAnimation();
            }
            this.Messages_gKt.setVisibility(8);
            this.ColorUtilsCompanion.setVisibility(0);
            return;
        }
        if (z2) {
            view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            this.ColorUtilsCompanion.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.ColorUtilsCompanion.clearAnimation();
        }
        this.Messages_gKt.setVisibility(0);
        this.ColorUtilsCompanion.setVisibility(8);
    }

    private void ColorUtilsCompanion() {
        if (this.FlutterError != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.FlutterError = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            this.ToggleMessageCompanion = textView;
            if (textView == null) {
                this.ColorUtils = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.Messages_gKt = view.findViewById(16711682);
            this.ColorUtilsCompanion = view.findViewById(16711683);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById == null) {
                    throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                }
                throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
            }
            ListView listView = (ListView) viewFindViewById;
            this.FlutterError = listView;
            View view2 = this.ColorUtils;
            if (view2 != null) {
                listView.setEmptyView(view2);
            } else {
                CharSequence charSequence = this.IsEnabledMessage;
                if (charSequence != null) {
                    this.ToggleMessageCompanion.setText(charSequence);
                    this.FlutterError.setEmptyView(this.ToggleMessageCompanion);
                }
            }
        }
        this.WakelockPlusApiCompanion = true;
        this.FlutterError.setOnItemClickListener(this.ToggleMessage);
        ListAdapter listAdapter = this.IsEnabledMessageCompanion;
        if (listAdapter != null) {
            this.IsEnabledMessageCompanion = null;
            this.IsEnabledMessageCompanion = listAdapter;
            ListView listView2 = this.FlutterError;
            if (listView2 != null) {
                listView2.setAdapter(listAdapter);
                if (!this.WakelockPlusApiCompanion) {
                    IsEnabledMessageCompanion(true, requireView().getWindowToken() != null);
                }
            }
        } else if (this.Messages_gKt != null) {
            IsEnabledMessageCompanion(false, false);
        }
        this.WakelockPlusApi.post(this.ArtificialStackFrames);
    }
}
