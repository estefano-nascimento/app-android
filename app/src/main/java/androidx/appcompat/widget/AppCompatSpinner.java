package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.TintableBackgroundView;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes2.dex */
public class AppCompatSpinner extends Spinner implements TintableBackgroundView {
    private static final int[] IsEnabledMessage = {R.attr.spinnerMode};
    final Rect ColorUtils;
    int ColorUtilsCompanion;
    private ForwardingListener FlutterError;
    private final AppCompatBackgroundHelper IsEnabledMessageCompanion;
    private SpinnerAdapter ToggleMessage;
    private final boolean ToggleMessageCompanion;
    private SpinnerPopup WakelockPlusApi;
    private final Context WakelockPlusApiCompanion;

    interface SpinnerPopup {
        void ColorUtils();

        Drawable ColorUtilsCompanion();

        void ColorUtilsCompanion(int i);

        void ColorUtilsCompanion(Drawable drawable);

        void FlutterError(int i);

        boolean FlutterError();

        CharSequence IsEnabledMessage();

        void IsEnabledMessage(int i, int i2);

        int IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(int i);

        void IsEnabledMessageCompanion(ListAdapter listAdapter);

        void IsEnabledMessageCompanion(CharSequence charSequence);

        int WakelockPlusApi();
    }

    /* JADX INFO: loaded from: classes6.dex */
    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<AppCompatSpinner> {
        private boolean ColorUtils = false;
        private int ColorUtilsCompanion;
        private int IsEnabledMessage;

        public final void mapProperties(PropertyMapper propertyMapper) {
            this.IsEnabledMessage = propertyMapper.mapObject("backgroundTint", androidx.appcompat.R.attr.ICustomTabsService);
            this.ColorUtilsCompanion = propertyMapper.mapObject("backgroundTintMode", androidx.appcompat.R.attr.ICustomTabsCallbackStubProxy);
            this.ColorUtils = true;
        }

        /* JADX INFO: renamed from: bN_ */
        public final void readProperties(AppCompatSpinner appCompatSpinner, PropertyReader propertyReader) {
            if (!this.ColorUtils) {
                throw ComponentDialog$$ExternalSyntheticApiModelOutline0.az_();
            }
            propertyReader.readObject(this.IsEnabledMessage, appCompatSpinner.getBackgroundTintList());
            propertyReader.readObject(this.ColorUtilsCompanion, appCompatSpinner.getBackgroundTintMode());
        }
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter adapter) {
        setAdapter((SpinnerAdapter) adapter);
    }

    public AppCompatSpinner(Context context) {
        this(context, null);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.MediaBrowserCompatItemCallbackItemCallbackApi23);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, -1);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0061 A[PHI: r10 r11
      0x0061: PHI (r10v2 int) = (r10v0 int), (r10v4 int) binds: [B:68:0x005f, B:59:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x0061: PHI (r11v6 android.content.res.TypedArray) = (r11v5 android.content.res.TypedArray), (r11v8 android.content.res.TypedArray) binds: [B:68:0x005f, B:59:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatSpinner(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10, android.content.res.Resources.Theme r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$1 */
    class AnonymousClass1 extends ForwardingListener {
        final /* synthetic */ DropdownPopup FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(View view, DropdownPopup dropdownPopup) {
            super(view);
            dropdownPopup = dropdownPopup;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        public boolean FlutterError() {
            if (AppCompatSpinner.this.IsEnabledMessage().FlutterError()) {
                return true;
            }
            AppCompatSpinner.this.FlutterError();
            return true;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        public ShowableListMenu IsEnabledMessageCompanion() {
            return dropdownPopup;
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        if (spinnerPopup != null) {
            spinnerPopup.ColorUtilsCompanion(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(AppCompatResources.ColorUtilsCompanion(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        if (spinnerPopup != null) {
            return spinnerPopup.ColorUtilsCompanion();
        }
        return super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        if (spinnerPopup != null) {
            spinnerPopup.FlutterError(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        if (spinnerPopup != null) {
            return spinnerPopup.WakelockPlusApi();
        }
        return super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        if (spinnerPopup != null) {
            spinnerPopup.IsEnabledMessageCompanion(i);
            this.WakelockPlusApi.ColorUtilsCompanion(i);
        } else {
            super.setDropDownHorizontalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        if (spinnerPopup != null) {
            return spinnerPopup.IsEnabledMessageCompanion();
        }
        return super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.WakelockPlusApi != null) {
            this.ColorUtilsCompanion = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.WakelockPlusApi != null ? this.ColorUtilsCompanion : super.getDropDownWidth();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.ToggleMessageCompanion) {
            this.ToggleMessage = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.WakelockPlusApi != null) {
            Context context = this.WakelockPlusApiCompanion;
            if (context == null) {
                context = getContext();
            }
            this.WakelockPlusApi.IsEnabledMessageCompanion(new DropDownAdapter(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        if (spinnerPopup == null || !spinnerPopup.FlutterError()) {
            return;
        }
        this.WakelockPlusApi.ColorUtils();
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener forwardingListener = this.FlutterError;
        if (forwardingListener == null || !forwardingListener.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.WakelockPlusApi == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), IsEnabledMessage(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        if (spinnerPopup != null) {
            if (spinnerPopup.FlutterError()) {
                return true;
            }
            FlutterError();
            return true;
        }
        return super.performClick();
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        if (spinnerPopup != null) {
            spinnerPopup.IsEnabledMessageCompanion(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        return spinnerPopup != null ? spinnerPopup.IsEnabledMessage() : super.getPrompt();
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.IsEnabledMessageCompanion;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.ColorUtilsCompanion(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.IsEnabledMessageCompanion;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.IsEnabledMessageCompanion(drawable);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.IsEnabledMessageCompanion;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.ColorUtils(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.IsEnabledMessageCompanion;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.ColorUtilsCompanion(mode);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.IsEnabledMessageCompanion;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.IsEnabledMessageCompanion();
        }
    }

    int IsEnabledMessage(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int iMax = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax2 = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax2 + 15);
        View view = null;
        int i = 0;
        for (int iMax3 = Math.max(0, iMax2 - (15 - (iMin - iMax2))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax;
        }
        drawable.getPadding(this.ColorUtils);
        return iMax + this.ColorUtils.left + this.ColorUtils.right;
    }

    void FlutterError() {
        this.WakelockPlusApi.IsEnabledMessage(getTextDirection(), getTextAlignment());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SpinnerPopup spinnerPopup = this.WakelockPlusApi;
        savedState.mShowDropdown = spinnerPopup != null && spinnerPopup.FlutterError();
        return savedState;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.mShowDropdown || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.2
            AnonymousClass2() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (!AppCompatSpinner.this.IsEnabledMessage().FlutterError()) {
                    AppCompatSpinner.this.FlutterError();
                }
                ViewTreeObserver viewTreeObserver2 = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver2 != null) {
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$2 */
    class AnonymousClass2 implements ViewTreeObserver.OnGlobalLayoutListener {
        AnonymousClass2() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.IsEnabledMessage().FlutterError()) {
                AppCompatSpinner.this.FlutterError();
            }
            ViewTreeObserver viewTreeObserver2 = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver2 != null) {
                viewTreeObserver2.removeOnGlobalLayoutListener(this);
            }
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.appcompat.widget.AppCompatSpinner.SavedState.1
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ColorUtilsCompanion */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: FlutterError */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        boolean mShowDropdown;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.mShowDropdown = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.mShowDropdown ? (byte) 1 : (byte) 0);
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$SavedState$1 */
        class AnonymousClass1 implements Parcelable.Creator<SavedState> {
            AnonymousClass1() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ColorUtilsCompanion */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: FlutterError */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }
    }

    static class DropDownAdapter implements ListAdapter, SpinnerAdapter {
        private ListAdapter IsEnabledMessage;
        private SpinnerAdapter IsEnabledMessageCompanion;

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        public DropDownAdapter(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.IsEnabledMessageCompanion = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.IsEnabledMessage = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof android.widget.ThemedSpinnerAdapter) {
                    Api23Impl.FlutterError((android.widget.ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                }
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.IsEnabledMessageCompanion;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.IsEnabledMessageCompanion;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.IsEnabledMessageCompanion;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.IsEnabledMessageCompanion;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.IsEnabledMessageCompanion;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.IsEnabledMessageCompanion;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.IsEnabledMessageCompanion;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.IsEnabledMessage;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.IsEnabledMessage;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }
    }

    class DialogPopup implements SpinnerPopup, DialogInterface.OnClickListener {
        AlertDialog ColorUtils;
        private CharSequence ColorUtilsCompanion;
        private ListAdapter IsEnabledMessage;

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public Drawable ColorUtilsCompanion() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void ColorUtilsCompanion(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void ColorUtilsCompanion(Drawable drawable) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void FlutterError(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public int IsEnabledMessageCompanion() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void IsEnabledMessageCompanion(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public int WakelockPlusApi() {
            return 0;
        }

        DialogPopup() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void ColorUtils() {
            AlertDialog alertDialog = this.ColorUtils;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.ColorUtils = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public boolean FlutterError() {
            AlertDialog alertDialog = this.ColorUtils;
            if (alertDialog != null) {
                return alertDialog.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void IsEnabledMessage(int i, int i2) {
            if (this.IsEnabledMessage == null) {
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.ColorUtilsCompanion;
            if (charSequence != null) {
                builder.setTitle(charSequence);
            }
            AlertDialog alertDialogCreate = builder.setSingleChoiceItems(this.IsEnabledMessage, AppCompatSpinner.this.getSelectedItemPosition(), this).create();
            this.ColorUtils = alertDialogCreate;
            ListView listView = alertDialogCreate.IsEnabledMessageCompanion.IEngagementSignalsCallback;
            listView.setTextDirection(i);
            listView.setTextAlignment(i2);
            this.ColorUtils.show();
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AppCompatSpinner.this.setSelection(i);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i, this.IsEnabledMessage.getItemId(i));
            }
            ColorUtils();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void IsEnabledMessageCompanion(CharSequence charSequence) {
            this.ColorUtilsCompanion = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void IsEnabledMessageCompanion(ListAdapter listAdapter) {
            this.IsEnabledMessage = listAdapter;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public CharSequence IsEnabledMessage() {
            return this.ColorUtilsCompanion;
        }
    }

    class DropdownPopup extends ListPopupWindow implements SpinnerPopup {
        ListAdapter FlutterError;
        private final Rect ToggleMessage;
        private CharSequence WakelockPlusApi;
        private int WakelockPlusApiCompanion;

        public DropdownPopup(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.ToggleMessage = new Rect();
            IsEnabledMessageCompanion(AppCompatSpinner.this);
            ColorUtilsCompanion(true);
            WakelockPlusApiCompanion(0);
            ColorUtils(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.1
                final /* synthetic */ AppCompatSpinner IsEnabledMessage;

                AnonymousClass1(AppCompatSpinner appCompatSpinner) {
                    appCompatSpinner = appCompatSpinner;
                }

                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                    Callback.onItemClick_enter(view, i2);
                    try {
                        AppCompatSpinner.this.setSelection(i2);
                        if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                            AppCompatSpinner.this.performItemClick(view, i2, DropdownPopup.this.FlutterError.getItemId(i2));
                        }
                        DropdownPopup.this.ColorUtils();
                    } finally {
                        Callback.onItemClick_exit();
                    }
                }
            });
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$DropdownPopup$1 */
        class AnonymousClass1 implements AdapterView.OnItemClickListener {
            final /* synthetic */ AppCompatSpinner IsEnabledMessage;

            AnonymousClass1(AppCompatSpinner appCompatSpinner) {
                appCompatSpinner = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                Callback.onItemClick_enter(view, i2);
                try {
                    AppCompatSpinner.this.setSelection(i2);
                    if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                        AppCompatSpinner.this.performItemClick(view, i2, DropdownPopup.this.FlutterError.getItemId(i2));
                    }
                    DropdownPopup.this.ColorUtils();
                } finally {
                    Callback.onItemClick_exit();
                }
            }
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void IsEnabledMessageCompanion(ListAdapter listAdapter) {
            super.IsEnabledMessageCompanion(listAdapter);
            this.FlutterError = listAdapter;
        }

        void WakelockPlusApiCompanion() {
            int i;
            int iMessages_gKt;
            Drawable drawableColorUtilsCompanion = ColorUtilsCompanion();
            if (drawableColorUtilsCompanion != null) {
                drawableColorUtilsCompanion.getPadding(AppCompatSpinner.this.ColorUtils);
                i = ViewUtils.ColorUtils(AppCompatSpinner.this) ? AppCompatSpinner.this.ColorUtils.right : -AppCompatSpinner.this.ColorUtils.left;
            } else {
                Rect rect = AppCompatSpinner.this.ColorUtils;
                AppCompatSpinner.this.ColorUtils.right = 0;
                rect.left = 0;
                i = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            if (AppCompatSpinner.this.ColorUtilsCompanion == -2) {
                int iIsEnabledMessage = AppCompatSpinner.this.IsEnabledMessage((SpinnerAdapter) this.FlutterError, ColorUtilsCompanion());
                int i2 = (AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels - AppCompatSpinner.this.ColorUtils.left) - AppCompatSpinner.this.ColorUtils.right;
                if (iIsEnabledMessage > i2) {
                    iIsEnabledMessage = i2;
                }
                ColorUtils(Math.max(iIsEnabledMessage, (width - paddingLeft) - paddingRight));
            } else if (AppCompatSpinner.this.ColorUtilsCompanion == -1) {
                ColorUtils((width - paddingLeft) - paddingRight);
            } else {
                ColorUtils(AppCompatSpinner.this.ColorUtilsCompanion);
            }
            if (ViewUtils.ColorUtils(AppCompatSpinner.this)) {
                iMessages_gKt = i + (((width - paddingRight) - WakelockPlusApiCompanioncodec2()) - Messages_gKt());
            } else {
                iMessages_gKt = i + paddingLeft + Messages_gKt();
            }
            ColorUtilsCompanion(iMessages_gKt);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void IsEnabledMessage(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean zFlutterError = FlutterError();
            WakelockPlusApiCompanion();
            ToggleMessage(2);
            super.g_();
            ListView listViewF_ = f_();
            listViewF_.setChoiceMode(1);
            listViewF_.setTextDirection(i);
            listViewF_.setTextAlignment(i2);
            WakelockPlusApi(AppCompatSpinner.this.getSelectedItemPosition());
            if (zFlutterError || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            AnonymousClass2 anonymousClass2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.2
                AnonymousClass2() {
                }

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    DropdownPopup dropdownPopup = DropdownPopup.this;
                    if (!dropdownPopup.ColorUtilsCompanion(AppCompatSpinner.this)) {
                        DropdownPopup.this.ColorUtils();
                    } else {
                        DropdownPopup.this.WakelockPlusApiCompanion();
                        DropdownPopup.super.g_();
                    }
                }
            };
            viewTreeObserver.addOnGlobalLayoutListener(anonymousClass2);
            IsEnabledMessage(new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.3
                final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener IsEnabledMessageCompanion;

                AnonymousClass3(ViewTreeObserver.OnGlobalLayoutListener anonymousClass22) {
                    onGlobalLayoutListener = anonymousClass22;
                }

                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    ViewTreeObserver viewTreeObserver2 = AppCompatSpinner.this.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        viewTreeObserver2.removeGlobalOnLayoutListener(onGlobalLayoutListener);
                    }
                }
            });
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$DropdownPopup$2 */
        class AnonymousClass2 implements ViewTreeObserver.OnGlobalLayoutListener {
            AnonymousClass2() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                DropdownPopup dropdownPopup = DropdownPopup.this;
                if (!dropdownPopup.ColorUtilsCompanion(AppCompatSpinner.this)) {
                    DropdownPopup.this.ColorUtils();
                } else {
                    DropdownPopup.this.WakelockPlusApiCompanion();
                    DropdownPopup.super.g_();
                }
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$DropdownPopup$3 */
        class AnonymousClass3 implements PopupWindow.OnDismissListener {
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener IsEnabledMessageCompanion;

            AnonymousClass3(ViewTreeObserver.OnGlobalLayoutListener anonymousClass22) {
                onGlobalLayoutListener = anonymousClass22;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver2 = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver2 != null) {
                    viewTreeObserver2.removeGlobalOnLayoutListener(onGlobalLayoutListener);
                }
            }
        }

        boolean ColorUtilsCompanion(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.ToggleMessage);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void IsEnabledMessageCompanion(CharSequence charSequence) {
            this.WakelockPlusApi = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void IsEnabledMessageCompanion(int i) {
            this.WakelockPlusApiCompanion = i;
        }

        public int Messages_gKt() {
            return this.WakelockPlusApiCompanion;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public CharSequence IsEnabledMessage() {
            return this.WakelockPlusApi;
        }
    }

    static final class Api23Impl {
        private Api23Impl() {
        }

        static void FlutterError(android.widget.ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (ObjectsCompat.IsEnabledMessageCompanion(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.WakelockPlusApiCompanion;
    }

    final SpinnerPopup IsEnabledMessage() {
        return this.WakelockPlusApi;
    }
}
