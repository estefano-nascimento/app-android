package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import androidx.fragment.app.FragmentTransaction;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {
    private int ColorUtils;
    private boolean ColorUtilsCompanion;
    private Context FlutterError;
    private TabInfo IsEnabledMessage;
    private FragmentManager IsEnabledMessageCompanion;
    private TabHost.OnTabChangeListener ToggleMessageCompanion;
    private final ArrayList<TabInfo> WakelockPlusApi;
    private FrameLayout WakelockPlusApiCompanion;

    static final class TabInfo {
        final String ColorUtils;
        Fragment ColorUtilsCompanion;
        final Class<?> FlutterError;
        final Bundle IsEnabledMessage;
    }

    static class DummyTabFactory implements TabHost.TabContentFactory {
        private final Context FlutterError;

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.FlutterError);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.fragment.app.FragmentTabHost.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        String curTab;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.curTab = parcel.readString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.curTab);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("FragmentTabHost.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" curTab=");
            sb.append(this.curTab);
            sb.append("}");
            return sb.toString();
        }
    }

    @Deprecated
    public FragmentTabHost(Context context) {
        super(context, null);
        this.WakelockPlusApi = new ArrayList<>();
        ColorUtilsCompanion(context, null);
    }

    @Deprecated
    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.WakelockPlusApi = new ArrayList<>();
        ColorUtilsCompanion(context, attributeSet);
    }

    private void ColorUtilsCompanion(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.inflatedId}, 0, 0);
        this.ColorUtils = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    private void ColorUtils(Context context) {
        if (findViewById(R.id.tabs) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(R.id.tabs);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(R.id.tabcontent);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.WakelockPlusApiCompanion = frameLayout2;
            frameLayout2.setId(this.ColorUtils);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public void setup(Context context, FragmentManager fragmentManager) {
        ColorUtils(context);
        super.setup();
        this.FlutterError = context;
        this.IsEnabledMessageCompanion = fragmentManager;
        IsEnabledMessage();
    }

    @Deprecated
    public void setup(Context context, FragmentManager fragmentManager, int i) {
        ColorUtils(context);
        super.setup();
        this.FlutterError = context;
        this.IsEnabledMessageCompanion = fragmentManager;
        this.ColorUtils = i;
        IsEnabledMessage();
        this.WakelockPlusApiCompanion.setId(i);
        if (getId() == -1) {
            setId(R.id.tabhost);
        }
    }

    private void IsEnabledMessage() {
        if (this.WakelockPlusApiCompanion == null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(this.ColorUtils);
            this.WakelockPlusApiCompanion = frameLayout;
            if (frameLayout != null) {
                return;
            }
            StringBuilder sb = new StringBuilder("No tab content FrameLayout found for id ");
            sb.append(this.ColorUtils);
            throw new IllegalStateException(sb.toString());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.WakelockPlusApi.size();
        BackStackRecord backStackRecord = null;
        for (int i = 0; i < size; i++) {
            TabInfo tabInfo = this.WakelockPlusApi.get(i);
            tabInfo.ColorUtilsCompanion = this.IsEnabledMessageCompanion.findFragmentByTag(tabInfo.ColorUtils);
            if (tabInfo.ColorUtilsCompanion != null && !tabInfo.ColorUtilsCompanion.isDetached()) {
                if (tabInfo.ColorUtils.equals(currentTabTag)) {
                    this.IsEnabledMessage = tabInfo;
                } else {
                    if (backStackRecord == null) {
                        backStackRecord = new BackStackRecord(this.IsEnabledMessageCompanion);
                    }
                    backStackRecord.IsEnabledMessage(tabInfo.ColorUtilsCompanion);
                }
            }
        }
        this.ColorUtilsCompanion = true;
        FragmentTransaction fragmentTransactionColorUtils = ColorUtils(currentTabTag, backStackRecord);
        if (fragmentTransactionColorUtils != null) {
            fragmentTransactionColorUtils.FlutterError();
            this.IsEnabledMessageCompanion._CREATION();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.ColorUtilsCompanion = false;
    }

    @Override // android.view.View
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.curTab = getCurrentTabTag();
        return savedState;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.curTab);
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(String str) {
        FragmentTransaction fragmentTransactionColorUtils;
        if (this.ColorUtilsCompanion && (fragmentTransactionColorUtils = ColorUtils(str, null)) != null) {
            fragmentTransactionColorUtils.FlutterError();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.ToggleMessageCompanion;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    private FragmentTransaction ColorUtils(String str, FragmentTransaction fragmentTransaction) {
        TabInfo tabInfo;
        int size = this.WakelockPlusApi.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                tabInfo = null;
                break;
            }
            tabInfo = this.WakelockPlusApi.get(i);
            if (tabInfo.ColorUtils.equals(str)) {
                break;
            }
            i++;
        }
        if (this.IsEnabledMessage != tabInfo) {
            if (fragmentTransaction == null) {
                fragmentTransaction = new BackStackRecord(this.IsEnabledMessageCompanion);
            }
            TabInfo tabInfo2 = this.IsEnabledMessage;
            if (tabInfo2 != null && tabInfo2.ColorUtilsCompanion != null) {
                fragmentTransaction.IsEnabledMessage(this.IsEnabledMessage.ColorUtilsCompanion);
            }
            if (tabInfo != null) {
                if (tabInfo.ColorUtilsCompanion == null) {
                    tabInfo.ColorUtilsCompanion = this.IsEnabledMessageCompanion._BOUNDARY().FlutterError(this.FlutterError.getClassLoader(), tabInfo.FlutterError.getName());
                    tabInfo.ColorUtilsCompanion.setArguments(tabInfo.IsEnabledMessage);
                    fragmentTransaction.ColorUtils(this.ColorUtils, tabInfo.ColorUtilsCompanion, tabInfo.ColorUtils, 1);
                } else {
                    fragmentTransaction.IsEnabledMessage(new FragmentTransaction.Op(7, tabInfo.ColorUtilsCompanion));
                }
            }
            this.IsEnabledMessage = tabInfo;
        }
        return fragmentTransaction;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.ToggleMessageCompanion = onTabChangeListener;
    }
}
