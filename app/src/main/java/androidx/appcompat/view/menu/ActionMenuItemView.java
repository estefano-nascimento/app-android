package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.ForwardingListener;
import androidx.appcompat.widget.TooltipCompat;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuItemView extends AppCompatTextView implements MenuView.ItemView, View.OnClickListener, ActionMenuView.ActionMenuChildView {
    private int ArtificialStackFrames;
    MenuItemImpl ColorUtils;
    private boolean ColorUtilsCompanion;
    MenuBuilder.ItemInvoker IsEnabledMessage;
    PopupCallback IsEnabledMessageCompanion;
    private Drawable Messages_gKt;
    private ForwardingListener ToggleMessage;
    private boolean ToggleMessageCompanion;
    private int WakelockPlusApi;
    private int WakelockPlusApiCompanion;
    private CharSequence WakelockPlusApiCompanionExternalSyntheticLambda0;

    public static abstract class PopupCallback {
        public abstract ShowableListMenu IsEnabledMessageCompanion();
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean prefersCondensedTitle() {
        return true;
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setShortcut(boolean z, char c) {
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.ColorUtilsCompanion = ColorUtilsCompanion();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ICustomTabsServiceDefault, i, 0);
        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ICustomTabsCallback_Parcel, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.WakelockPlusApiCompanion = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.ArtificialStackFrames = -1;
        setSaveEnabled(false);
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.ColorUtilsCompanion = ColorUtilsCompanion();
        ColorUtils();
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    private boolean ColorUtilsCompanion() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.ArtificialStackFrames = i;
        super.setPadding(i, i2, i3, i4);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(MenuItemImpl menuItemImpl, int i) {
        CharSequence title;
        this.ColorUtils = menuItemImpl;
        setIcon(menuItemImpl.getIcon());
        if (prefersCondensedTitle()) {
            title = menuItemImpl.getTitleCondensed();
        } else {
            title = menuItemImpl.getTitle();
        }
        setTitle(title);
        setId(menuItemImpl.getItemId());
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        setEnabled(menuItemImpl.isEnabled());
        if (menuItemImpl.hasSubMenu() && this.ToggleMessage == null) {
            this.ToggleMessage = new ActionMenuItemForwardingListener();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener forwardingListener;
        if (this.ColorUtils.hasSubMenu() && (forwardingListener = this.ToggleMessage) != null && forwardingListener.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Callback.onClick_enter(view);
        try {
            MenuBuilder.ItemInvoker itemInvoker = this.IsEnabledMessage;
            if (itemInvoker != null) {
                itemInvoker.IsEnabledMessage(this.ColorUtils);
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public void setExpandedFormat(boolean z) {
        if (this.ToggleMessageCompanion != z) {
            this.ToggleMessageCompanion = z;
            MenuItemImpl menuItemImpl = this.ColorUtils;
            if (menuItemImpl != null) {
                menuItemImpl.IsEnabledMessage.onItemActionRequestChanged(menuItemImpl);
            }
        }
    }

    private void ColorUtils() {
        boolean z = (!TextUtils.isEmpty(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) & (this.Messages_gKt == null || ((this.ColorUtils.WakelockPlusApiCompanioncodec2 & 4) == 4 && (this.ColorUtilsCompanion || this.ToggleMessageCompanion)));
        setText(z ? this.WakelockPlusApiCompanionExternalSyntheticLambda0 : null);
        CharSequence contentDescription = this.ColorUtils.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z ? null : this.ColorUtils.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.ColorUtils.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            TooltipCompat.FlutterError(this, z ? null : this.ColorUtils.getTitle());
        } else {
            TooltipCompat.FlutterError(this, tooltipText);
        }
    }

    public void setIcon(Drawable drawable) {
        this.Messages_gKt = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.WakelockPlusApiCompanion;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        ColorUtils();
    }

    public void setTitle(CharSequence charSequence) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = charSequence;
        ColorUtils();
    }

    class ActionMenuItemForwardingListener extends ForwardingListener {
        public ActionMenuItemForwardingListener() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        public ShowableListMenu IsEnabledMessageCompanion() {
            if (ActionMenuItemView.this.IsEnabledMessageCompanion != null) {
                return ActionMenuItemView.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        public boolean FlutterError() {
            ShowableListMenu showableListMenuIsEnabledMessageCompanion;
            return ActionMenuItemView.this.IsEnabledMessage != null && ActionMenuItemView.this.IsEnabledMessage.IsEnabledMessage(ActionMenuItemView.this.ColorUtils) && (showableListMenuIsEnabledMessageCompanion = IsEnabledMessageCompanion()) != null && showableListMenuIsEnabledMessageCompanion.FlutterError();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
    public final boolean IsEnabledMessage() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
    public final boolean FlutterError() {
        return (TextUtils.isEmpty(getText()) ^ true) && this.ColorUtils.getIcon() == null;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        boolean z = !TextUtils.isEmpty(getText());
        if (z && (i3 = this.ArtificialStackFrames) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.WakelockPlusApi) : this.WakelockPlusApi;
        if (mode != 1073741824 && this.WakelockPlusApi > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (z || this.Messages_gKt == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.Messages_gKt.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    public void setPopupCallback(PopupCallback popupCallback) {
        this.IsEnabledMessageCompanion = popupCallback;
    }

    public void setItemInvoker(MenuBuilder.ItemInvoker itemInvoker) {
        this.IsEnabledMessage = itemInvoker;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.ColorUtils;
    }
}
