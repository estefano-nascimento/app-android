package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopup;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ActionProvider;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class ActionMenuPresenter extends BaseMenuPresenter implements ActionProvider.SubUiVisibilityListener {
    OverflowPopup ArtificialStackFrames;
    private final SparseBooleanArray CoroutineDebuggingKt;
    OpenOverflowRunnable ICustomTabsCallback;
    final PopupPresenterCallback ICustomTabsCallbackDefault;
    private boolean ICustomTabsCallbackStub;
    private ActionMenuPopupCallback ICustomTabsCallbackStubProxy;
    private int ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private int ICustomTabsServiceDefault;
    private boolean ICustomTabsServiceStub;
    private int ICustomTabsService_Parcel;
    private boolean IEngagementSignalsCallbackDefault;
    boolean ToggleMessage;
    Drawable WakelockPlusApiCodec;
    ActionButtonSubmenu WakelockPlusApiCompanion;
    int WakelockPlusApiCompanionExternalSyntheticLambda0;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    OverflowMenuButton WakelockPlusApiCompanioncodec2;
    boolean _BOUNDARY;
    boolean _CREATION;

    public ActionMenuPresenter(Context context) {
        super(context, R.layout.ColorUtilsCompanion, R.layout.FlutterError);
        this.CoroutineDebuggingKt = new SparseBooleanArray();
        this.ICustomTabsCallbackDefault = new PopupPresenterCallback();
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public void initForMenu(Context context, MenuBuilder menuBuilder) {
        super.initForMenu(context, menuBuilder);
        Resources resources = context.getResources();
        ActionBarPolicy actionBarPolicyFlutterError = ActionBarPolicy.FlutterError(context);
        if (!this._BOUNDARY) {
            this._CREATION = ActionBarPolicy.IsEnabledMessage();
        }
        if (!this.IEngagementSignalsCallbackDefault) {
            this.ICustomTabsService_Parcel = actionBarPolicyFlutterError.ColorUtilsCompanion.getResources().getDisplayMetrics().widthPixels / 2;
        }
        if (!this.ICustomTabsCallbackStub) {
            this.ICustomTabsServiceDefault = actionBarPolicyFlutterError.ColorUtilsCompanion();
        }
        int measuredWidth = this.ICustomTabsService_Parcel;
        if (this._CREATION) {
            if (this.WakelockPlusApiCompanioncodec2 == null) {
                OverflowMenuButton overflowMenuButton = new OverflowMenuButton(this.Messages_gKt);
                this.WakelockPlusApiCompanioncodec2 = overflowMenuButton;
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    overflowMenuButton.setImageDrawable(this.WakelockPlusApiCodec);
                    this.WakelockPlusApiCodec = null;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.WakelockPlusApiCompanioncodec2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.WakelockPlusApiCompanioncodec2.getMeasuredWidth();
        } else {
            this.WakelockPlusApiCompanioncodec2 = null;
        }
        this.ICustomTabsCallback_Parcel = measuredWidth;
        this.ICustomTabsService = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    public final void IsEnabledMessage() {
        if (!this.ICustomTabsCallbackStub) {
            this.ICustomTabsServiceDefault = ActionBarPolicy.FlutterError(this.ColorUtilsCompanion).ColorUtilsCompanion();
        }
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.onItemsChanged(true);
        }
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    public final MenuView ColorUtilsCompanion(ViewGroup viewGroup) {
        MenuView menuView = this.WakelockPlusApi;
        MenuView menuViewColorUtilsCompanion = super.ColorUtilsCompanion(viewGroup);
        if (menuView != menuViewColorUtilsCompanion) {
            ((ActionMenuView) menuViewColorUtilsCompanion).setPresenter(this);
        }
        return menuViewColorUtilsCompanion;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    public final View ColorUtilsCompanion(MenuItemImpl menuItemImpl, View view, ViewGroup viewGroup) {
        View actionView = menuItemImpl.getActionView();
        if (actionView == null || menuItemImpl.ColorUtilsCompanion()) {
            actionView = super.ColorUtilsCompanion(menuItemImpl, view, viewGroup);
        }
        actionView.setVisibility(menuItemImpl.isActionViewExpanded() ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!((ActionMenuView) viewGroup).checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(ActionMenuView.IsEnabledMessageCompanion(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    public final void IsEnabledMessageCompanion(MenuItemImpl menuItemImpl, MenuView.ItemView itemView) {
        itemView.initialize(menuItemImpl, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) itemView;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.WakelockPlusApi);
        if (this.ICustomTabsCallbackStubProxy == null) {
            this.ICustomTabsCallbackStubProxy = new ActionMenuPopupCallback();
        }
        actionMenuItemView.setPopupCallback(this.ICustomTabsCallbackStubProxy);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public void updateMenuView(boolean z) {
        int size;
        super.updateMenuView(z);
        ((View) this.WakelockPlusApi).requestLayout();
        if (this.IsEnabledMessageCompanion != null) {
            ArrayList<MenuItemImpl> actionItems = this.IsEnabledMessageCompanion.getActionItems();
            int size2 = actionItems.size();
            for (int i = 0; i < size2; i++) {
                ActionProvider actionProvider = actionItems.get(i).ColorUtils;
                if (actionProvider != null) {
                    actionProvider.IsEnabledMessage = this;
                }
            }
        }
        ArrayList<MenuItemImpl> nonActionItems = this.IsEnabledMessageCompanion != null ? this.IsEnabledMessageCompanion.getNonActionItems() : null;
        if (this._CREATION && nonActionItems != null && ((size = nonActionItems.size()) != 1 ? size > 0 : (!nonActionItems.get(0).isActionViewExpanded()))) {
            if (this.WakelockPlusApiCompanioncodec2 == null) {
                this.WakelockPlusApiCompanioncodec2 = new OverflowMenuButton(this.Messages_gKt);
            }
            ViewGroup viewGroup = (ViewGroup) this.WakelockPlusApiCompanioncodec2.getParent();
            if (viewGroup != this.WakelockPlusApi) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.WakelockPlusApiCompanioncodec2);
                }
                ((ActionMenuView) this.WakelockPlusApi).addView(this.WakelockPlusApiCompanioncodec2, ActionMenuView.IsEnabledMessageCompanion());
            }
        } else {
            OverflowMenuButton overflowMenuButton = this.WakelockPlusApiCompanioncodec2;
            if (overflowMenuButton != null && overflowMenuButton.getParent() == this.WakelockPlusApi) {
                ((ViewGroup) this.WakelockPlusApi).removeView(this.WakelockPlusApiCompanioncodec2);
            }
        }
        ((ActionMenuView) this.WakelockPlusApi).setOverflowReserved(this._CREATION);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    public final boolean ColorUtilsCompanion(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.WakelockPlusApiCompanioncodec2) {
            return false;
        }
        return super.ColorUtilsCompanion(viewGroup, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        View childAt;
        boolean z = false;
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        SubMenuBuilder subMenuBuilder2 = subMenuBuilder;
        while (subMenuBuilder2.getParentMenu() != this.IsEnabledMessageCompanion) {
            subMenuBuilder2 = (SubMenuBuilder) subMenuBuilder2.getParentMenu();
        }
        MenuItem item = subMenuBuilder2.getItem();
        ViewGroup viewGroup = (ViewGroup) this.WakelockPlusApi;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof MenuView.ItemView) && ((MenuView.ItemView) childAt).getItemData() == item) {
                    break;
                }
            }
            childAt = 0;
        } else {
            childAt = 0;
        }
        if (childAt == 0) {
            return false;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = subMenuBuilder.getItem().getItemId();
        int size = subMenuBuilder.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            MenuItem item2 = subMenuBuilder.getItem(i2);
            if (item2.isVisible() && item2.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        ActionButtonSubmenu actionButtonSubmenu = new ActionButtonSubmenu(this.ColorUtilsCompanion, subMenuBuilder, childAt);
        this.WakelockPlusApiCompanion = actionButtonSubmenu;
        actionButtonSubmenu.IsEnabledMessageCompanion = z;
        MenuPopup menuPopup = actionButtonSubmenu.ColorUtilsCompanion;
        if (menuPopup != null) {
            menuPopup.IsEnabledMessageCompanion(z);
        }
        this.WakelockPlusApiCompanion.ColorUtilsCompanion();
        super.onSubMenuSelected(subMenuBuilder);
        return true;
    }

    public final boolean ColorUtilsCompanion() {
        if (!this._CREATION || FlutterError() || this.IsEnabledMessageCompanion == null || this.WakelockPlusApi == null || this.ICustomTabsCallback != null || this.IsEnabledMessageCompanion.getNonActionItems().isEmpty()) {
            return false;
        }
        this.ICustomTabsCallback = new OpenOverflowRunnable(new OverflowPopup(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanioncodec2));
        ((View) this.WakelockPlusApi).post(this.ICustomTabsCallback);
        return true;
    }

    public final boolean ColorUtils() {
        if (this.ICustomTabsCallback != null && this.WakelockPlusApi != null) {
            ((View) this.WakelockPlusApi).removeCallbacks(this.ICustomTabsCallback);
            this.ICustomTabsCallback = null;
            return true;
        }
        OverflowPopup overflowPopup = this.ArtificialStackFrames;
        if (overflowPopup == null) {
            return false;
        }
        overflowPopup.IsEnabledMessageCompanion();
        return true;
    }

    public final boolean FlutterError() {
        MenuPopup menuPopup;
        OverflowPopup overflowPopup = this.ArtificialStackFrames;
        return (overflowPopup == null || (menuPopup = overflowPopup.ColorUtilsCompanion) == null || !menuPopup.FlutterError()) ? false : true;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public boolean flagActionItems() {
        ArrayList<MenuItemImpl> visibleItems;
        int size;
        int i;
        boolean z;
        int i2;
        int iColorUtilsCompanion;
        ArrayList<MenuItemImpl> arrayList;
        ArrayList<MenuItemImpl> arrayList2;
        ActionMenuPresenter actionMenuPresenter = this;
        View view = null;
        if (actionMenuPresenter.IsEnabledMessageCompanion != null) {
            visibleItems = actionMenuPresenter.IsEnabledMessageCompanion.getVisibleItems();
            size = visibleItems.size();
        } else {
            visibleItems = null;
            size = 0;
        }
        int i3 = actionMenuPresenter.ICustomTabsServiceDefault;
        int i4 = actionMenuPresenter.ICustomTabsCallback_Parcel;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.WakelockPlusApi;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i5 >= size) {
                break;
            }
            MenuItemImpl menuItemImpl = visibleItems.get(i5);
            if ((menuItemImpl.WakelockPlusApiCompanioncodec2 & 2) == 2) {
                i7++;
            } else if ((menuItemImpl.WakelockPlusApiCompanioncodec2 & 1) != 1) {
                z2 = true;
            } else {
                i6++;
            }
            if (actionMenuPresenter.ToggleMessage && menuItemImpl.isActionViewExpanded()) {
                i3 = 0;
            }
            i5++;
        }
        if (actionMenuPresenter._CREATION && (z2 || i6 + i7 > i3)) {
            i3--;
        }
        int i8 = i3 - i7;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.CoroutineDebuggingKt;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.ICustomTabsServiceStub) {
            int i9 = actionMenuPresenter.ICustomTabsService;
            iColorUtilsCompanion = i4 / i9;
            i2 = i9 + ((i4 % i9) / iColorUtilsCompanion);
        } else {
            i2 = 0;
            iColorUtilsCompanion = 0;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            MenuItemImpl menuItemImpl2 = visibleItems.get(i10);
            int i12 = size;
            if ((menuItemImpl2.WakelockPlusApiCompanioncodec2 & i) == i) {
                View viewColorUtilsCompanion = actionMenuPresenter.ColorUtilsCompanion(menuItemImpl2, view, viewGroup);
                if (actionMenuPresenter.ICustomTabsServiceStub) {
                    iColorUtilsCompanion -= ActionMenuView.ColorUtilsCompanion(viewColorUtilsCompanion, i2, iColorUtilsCompanion, iMakeMeasureSpec, 0);
                } else {
                    viewColorUtilsCompanion.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewColorUtilsCompanion.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                int groupId = menuItemImpl2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                menuItemImpl2.FlutterError = 32 | menuItemImpl2.FlutterError;
            } else if ((menuItemImpl2.WakelockPlusApiCompanioncodec2 & 1) == 1) {
                int groupId2 = menuItemImpl2.getGroupId();
                boolean z3 = sparseBooleanArray.get(groupId2);
                boolean z4 = (i8 > 0 || z3) && i4 > 0 && (!actionMenuPresenter.ICustomTabsServiceStub || iColorUtilsCompanion > 0);
                boolean z5 = z4;
                if (z4) {
                    View viewColorUtilsCompanion2 = actionMenuPresenter.ColorUtilsCompanion(menuItemImpl2, view, viewGroup);
                    if (actionMenuPresenter.ICustomTabsServiceStub) {
                        int iColorUtilsCompanion2 = ActionMenuView.ColorUtilsCompanion(viewColorUtilsCompanion2, i2, iColorUtilsCompanion, iMakeMeasureSpec, 0);
                        iColorUtilsCompanion -= iColorUtilsCompanion2;
                        if (iColorUtilsCompanion2 == 0) {
                            z5 = false;
                        }
                    } else {
                        viewColorUtilsCompanion2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    int measuredWidth2 = viewColorUtilsCompanion2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z4 = z5 & (!actionMenuPresenter.ICustomTabsServiceStub ? i4 + i11 <= 0 : i4 < 0);
                }
                if (z4 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z3) {
                    sparseBooleanArray.put(groupId2, false);
                    int i13 = 0;
                    while (i13 < i10) {
                        MenuItemImpl menuItemImpl3 = visibleItems.get(i13);
                        if (menuItemImpl3.getGroupId() == groupId2) {
                            arrayList = visibleItems;
                            if ((menuItemImpl3.FlutterError & 32) == 32) {
                                i8++;
                            }
                            menuItemImpl3.FlutterError &= -33;
                        } else {
                            arrayList = visibleItems;
                        }
                        i13++;
                        visibleItems = arrayList;
                    }
                }
                arrayList2 = visibleItems;
                if (z4) {
                    i8--;
                }
                int i14 = menuItemImpl2.FlutterError;
                menuItemImpl2.FlutterError = z4 ? i14 | 32 : i14 & (-33);
                i10++;
                actionMenuPresenter = this;
                visibleItems = arrayList2;
                size = i12;
                view = null;
                i = 2;
                z = true;
            } else {
                menuItemImpl2.FlutterError &= -33;
            }
            arrayList2 = visibleItems;
            i10++;
            actionMenuPresenter = this;
            visibleItems = arrayList2;
            size = i12;
            view = null;
            i = 2;
            z = true;
        }
        return z;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.openSubMenuId = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            if (savedState.openSubMenuId <= 0 || (menuItemFindItem = this.IsEnabledMessageCompanion.findItem(savedState.openSubMenuId)) == null) {
                return;
            }
            onSubMenuSelected((SubMenuBuilder) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.core.view.ActionProvider.SubUiVisibilityListener
    public final void FlutterError(boolean z) {
        if (z) {
            super.onSubMenuSelected(null);
        } else if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.close(false);
        }
    }

    static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.appcompat.widget.ActionMenuPresenter.SavedState.1
            @Override // android.os.Parcelable.Creator
            public /* synthetic */ SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        public int openSubMenuId;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.openSubMenuId = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.openSubMenuId);
        }
    }

    class OverflowMenuButton extends AppCompatImageView implements ActionMenuView.ActionMenuChildView {
        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        public final boolean FlutterError() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        public final boolean IsEnabledMessage() {
            return false;
        }

        public OverflowMenuButton(Context context) {
            super(context, null, R.attr.WakelockPlusApiCodec);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            TooltipCompat.FlutterError(this, getContentDescription());
            setOnTouchListener(new ForwardingListener(this) { // from class: androidx.appcompat.widget.ActionMenuPresenter.OverflowMenuButton.1
                @Override // androidx.appcompat.widget.ForwardingListener
                public ShowableListMenu IsEnabledMessageCompanion() {
                    if (ActionMenuPresenter.this.ArtificialStackFrames == null) {
                        return null;
                    }
                    OverflowPopup overflowPopup = ActionMenuPresenter.this.ArtificialStackFrames;
                    if (overflowPopup.ColorUtilsCompanion == null) {
                        overflowPopup.ColorUtilsCompanion = overflowPopup.ColorUtils();
                    }
                    return overflowPopup.ColorUtilsCompanion;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                public boolean FlutterError() {
                    ActionMenuPresenter.this.ColorUtilsCompanion();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                public boolean IsEnabledMessage() {
                    if (ActionMenuPresenter.this.ICustomTabsCallback != null) {
                        return false;
                    }
                    ActionMenuPresenter.this.ColorUtils();
                    return true;
                }
            });
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.ColorUtilsCompanion();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                DrawableCompat.ColorUtils(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    class OverflowPopup extends MenuPopupHelper {
        public OverflowPopup(Context context, MenuBuilder menuBuilder, View view) {
            super(context, menuBuilder, view, true, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda1);
            FlutterError();
            PopupPresenterCallback popupPresenterCallback = ActionMenuPresenter.this.ICustomTabsCallbackDefault;
            this.FlutterError = popupPresenterCallback;
            MenuPopup menuPopup = this.ColorUtilsCompanion;
            if (menuPopup != null) {
                menuPopup.setCallback(popupPresenterCallback);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        public final void IsEnabledMessage() {
            if (ActionMenuPresenter.this.IsEnabledMessageCompanion != null) {
                ActionMenuPresenter.this.IsEnabledMessageCompanion.close();
            }
            ActionMenuPresenter.this.ArtificialStackFrames = null;
            super.IsEnabledMessage();
        }
    }

    class ActionButtonSubmenu extends MenuPopupHelper {
        public ActionButtonSubmenu(Context context, SubMenuBuilder subMenuBuilder, View view) {
            super(context, subMenuBuilder, view, false, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda1);
            if ((((MenuItemImpl) subMenuBuilder.getItem()).FlutterError & 32) != 32) {
                this.ColorUtils = ActionMenuPresenter.this.WakelockPlusApiCompanioncodec2 == null ? (View) ActionMenuPresenter.this.WakelockPlusApi : ActionMenuPresenter.this.WakelockPlusApiCompanioncodec2;
            }
            PopupPresenterCallback popupPresenterCallback = ActionMenuPresenter.this.ICustomTabsCallbackDefault;
            this.FlutterError = popupPresenterCallback;
            MenuPopup menuPopup = this.ColorUtilsCompanion;
            if (menuPopup != null) {
                menuPopup.setCallback(popupPresenterCallback);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        public final void IsEnabledMessage() {
            ActionMenuPresenter.this.WakelockPlusApiCompanion = null;
            ActionMenuPresenter.this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
            super.IsEnabledMessage();
        }
    }

    class PopupPresenterCallback implements MenuPresenter.Callback {
        PopupPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public boolean IsEnabledMessage(MenuBuilder menuBuilder) {
            if (menuBuilder == ActionMenuPresenter.this.IsEnabledMessageCompanion) {
                return false;
            }
            ActionMenuPresenter.this.WakelockPlusApiCompanionExternalSyntheticLambda0 = ((SubMenuBuilder) menuBuilder).getItem().getItemId();
            MenuPresenter.Callback callback = ActionMenuPresenter.this.ColorUtils;
            if (callback != null) {
                return callback.IsEnabledMessage(menuBuilder);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public void IsEnabledMessage(MenuBuilder menuBuilder, boolean z) {
            if (menuBuilder instanceof SubMenuBuilder) {
                menuBuilder.getRootMenu().close(false);
            }
            MenuPresenter.Callback callback = ActionMenuPresenter.this.ColorUtils;
            if (callback != null) {
                callback.IsEnabledMessage(menuBuilder, z);
            }
        }
    }

    class OpenOverflowRunnable implements Runnable {
        private OverflowPopup ColorUtilsCompanion;

        public OpenOverflowRunnable(OverflowPopup overflowPopup) {
            this.ColorUtilsCompanion = overflowPopup;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.IsEnabledMessageCompanion != null) {
                ActionMenuPresenter.this.IsEnabledMessageCompanion.changeMenuMode();
            }
            View view = (View) ActionMenuPresenter.this.WakelockPlusApi;
            if (view != null && view.getWindowToken() != null) {
                OverflowPopup overflowPopup = this.ColorUtilsCompanion;
                MenuPopup menuPopup = overflowPopup.ColorUtilsCompanion;
                if (menuPopup != null && menuPopup.FlutterError()) {
                    ActionMenuPresenter.this.ArtificialStackFrames = this.ColorUtilsCompanion;
                } else if (overflowPopup.ColorUtils != null) {
                    overflowPopup.ColorUtils(0, 0, false, false);
                    ActionMenuPresenter.this.ArtificialStackFrames = this.ColorUtilsCompanion;
                }
            }
            ActionMenuPresenter.this.ICustomTabsCallback = null;
        }
    }

    class ActionMenuPopupCallback extends ActionMenuItemView.PopupCallback {
        ActionMenuPopupCallback() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.PopupCallback
        public final ShowableListMenu IsEnabledMessageCompanion() {
            if (ActionMenuPresenter.this.WakelockPlusApiCompanion == null) {
                return null;
            }
            ActionButtonSubmenu actionButtonSubmenu = ActionMenuPresenter.this.WakelockPlusApiCompanion;
            if (actionButtonSubmenu.ColorUtilsCompanion == null) {
                actionButtonSubmenu.ColorUtilsCompanion = actionButtonSubmenu.ColorUtils();
            }
            return actionButtonSubmenu.ColorUtilsCompanion;
        }
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
        ColorUtils();
        ActionButtonSubmenu actionButtonSubmenu = this.WakelockPlusApiCompanion;
        if (actionButtonSubmenu != null) {
            actionButtonSubmenu.IsEnabledMessageCompanion();
        }
        super.onCloseMenu(menuBuilder, z);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    public final boolean ColorUtilsCompanion(MenuItemImpl menuItemImpl) {
        return (menuItemImpl.FlutterError & 32) == 32;
    }
}
