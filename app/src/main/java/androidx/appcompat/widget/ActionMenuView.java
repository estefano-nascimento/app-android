package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuView extends LinearLayoutCompat implements MenuBuilder.ItemInvoker, MenuView {
    boolean ColorUtils;
    ActionMenuPresenter ColorUtilsCompanion;
    MenuBuilder.Callback FlutterError;
    MenuBuilder IsEnabledMessage;
    OnMenuItemClickListener IsEnabledMessageCompanion;
    private int Messages_gKt;
    private int ToggleMessage;
    private MenuPresenter.Callback ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private int WakelockPlusApiCompanion;
    private Context WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    public interface ActionMenuChildView {
        boolean FlutterError();

        boolean IsEnabledMessage();
    }

    public interface OnMenuItemClickListener {
        boolean ColorUtilsCompanion(MenuItem menuItem);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return IsEnabledMessageCompanion(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public /* synthetic */ LinearLayoutCompat.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return IsEnabledMessageCompanion(layoutParams);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.WakelockPlusApiCompanion = (int) (56.0f * f);
        this.Messages_gKt = (int) (f * 4.0f);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = context;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    }

    public void setPopupTheme(int i) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != i) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
            if (i == 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = getContext();
            } else {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.ColorUtilsCompanion;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.updateMenuView(false);
            if (this.ColorUtilsCompanion.FlutterError()) {
                this.ColorUtilsCompanion.ColorUtils();
                this.ColorUtilsCompanion.ColorUtilsCompanion();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v19 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        boolean z2;
        int i6;
        ?? r5;
        MenuBuilder menuBuilder;
        boolean z3 = this.WakelockPlusApi;
        boolean z4 = View.MeasureSpec.getMode(i) == 1073741824;
        this.WakelockPlusApi = z4;
        if (z3 != z4) {
            this.ToggleMessage = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.WakelockPlusApi && (menuBuilder = this.IsEnabledMessage) != null && size != this.ToggleMessage) {
            this.ToggleMessage = size;
            menuBuilder.onItemsChanged(true);
        }
        int childCount = getChildCount();
        if (!this.WakelockPlusApi || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i7).getLayoutParams();
                layoutParams.rightMargin = 0;
                layoutParams.leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = getChildMeasureSpec(i2, paddingTop, -2);
        int i8 = size2 - (paddingLeft + paddingRight);
        int i9 = this.WakelockPlusApiCompanion;
        int i10 = i8 / i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i11 = i9 + ((i8 % i9) / i10);
        int childCount2 = getChildCount();
        int i12 = 0;
        int iMax = 0;
        int iMax2 = 0;
        int i13 = 0;
        boolean z5 = false;
        int i14 = 0;
        long j = 0;
        while (i13 < childCount2) {
            View childAt = getChildAt(i13);
            int i15 = size3;
            if (childAt.getVisibility() != 8) {
                boolean z6 = childAt instanceof ActionMenuItemView;
                int i16 = i12 + 1;
                if (z6) {
                    int i17 = this.Messages_gKt;
                    i6 = i16;
                    r5 = 0;
                    childAt.setPadding(i17, 0, i17, 0);
                } else {
                    i6 = i16;
                    r5 = 0;
                }
                LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                layoutParams2.IsEnabledMessageCompanion = r5;
                layoutParams2.IsEnabledMessage = r5;
                layoutParams2.ColorUtils = r5;
                layoutParams2.FlutterError = r5;
                layoutParams2.leftMargin = r5;
                layoutParams2.rightMargin = r5;
                layoutParams2.WakelockPlusApi = z6 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int iColorUtilsCompanion = ColorUtilsCompanion(childAt, i11, layoutParams2.ColorUtilsCompanion ? 1 : i10, childMeasureSpec, paddingTop);
                iMax = Math.max(iMax, iColorUtilsCompanion);
                if (layoutParams2.FlutterError) {
                    i14++;
                }
                if (layoutParams2.ColorUtilsCompanion) {
                    z5 = true;
                }
                i10 -= iColorUtilsCompanion;
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
                if (iColorUtilsCompanion == 1) {
                    j |= (long) (1 << i13);
                }
                i12 = i6;
            }
            i13++;
            size3 = i15;
        }
        int i18 = size3;
        boolean z7 = z5 && i12 == 2;
        boolean z8 = false;
        while (i14 > 0 && i10 > 0) {
            int i19 = Integer.MAX_VALUE;
            int i20 = 0;
            int i21 = 0;
            long j2 = 0;
            while (i20 < childCount2) {
                boolean z9 = z8;
                LayoutParams layoutParams3 = (LayoutParams) getChildAt(i20).getLayoutParams();
                int i22 = iMax2;
                if (layoutParams3.FlutterError) {
                    if (layoutParams3.ColorUtils < i19) {
                        i19 = layoutParams3.ColorUtils;
                        j2 = 1 << i20;
                        i21 = 1;
                    } else if (layoutParams3.ColorUtils == i19) {
                        j2 |= 1 << i20;
                        i21++;
                    }
                }
                i20++;
                iMax2 = i22;
                z8 = z9;
            }
            z = z8;
            i5 = iMax2;
            j |= j2;
            if (i21 > i10) {
                i3 = mode;
                i4 = i8;
                break;
            }
            int i23 = 0;
            while (i23 < childCount2) {
                View childAt2 = getChildAt(i23);
                LayoutParams layoutParams4 = (LayoutParams) childAt2.getLayoutParams();
                int i24 = i8;
                int i25 = mode;
                long j3 = 1 << i23;
                if ((j2 & j3) == 0) {
                    if (layoutParams4.ColorUtils == i19 + 1) {
                        j |= j3;
                    }
                    z2 = z7;
                } else {
                    if (z7 && layoutParams4.WakelockPlusApi && i10 == 1) {
                        int i26 = this.Messages_gKt;
                        z2 = z7;
                        childAt2.setPadding(i26 + i11, 0, i26, 0);
                    } else {
                        z2 = z7;
                    }
                    layoutParams4.ColorUtils++;
                    layoutParams4.IsEnabledMessageCompanion = true;
                    i10--;
                }
                i23++;
                mode = i25;
                i8 = i24;
                z7 = z2;
            }
            iMax2 = i5;
            z8 = true;
        }
        i3 = mode;
        i4 = i8;
        z = z8;
        i5 = iMax2;
        boolean z10 = !z5 && i12 == 1;
        if (i10 > 0 && j != 0 && (i10 < i12 - 1 || z10 || iMax > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z10) {
                if ((j & 1) != 0 && !((LayoutParams) getChildAt(0).getLayoutParams()).WakelockPlusApi) {
                    fBitCount -= 0.5f;
                }
                int i27 = childCount2 - 1;
                if ((j & ((long) (1 << i27))) != 0 && !((LayoutParams) getChildAt(i27).getLayoutParams()).WakelockPlusApi) {
                    fBitCount -= 0.5f;
                }
            }
            int i28 = fBitCount > 0.0f ? (int) ((i10 * i11) / fBitCount) : 0;
            for (int i29 = 0; i29 < childCount2; i29++) {
                if ((j & ((long) (1 << i29))) != 0) {
                    View childAt3 = getChildAt(i29);
                    LayoutParams layoutParams5 = (LayoutParams) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        layoutParams5.IsEnabledMessage = i28;
                        layoutParams5.IsEnabledMessageCompanion = true;
                        if (i29 == 0 && !layoutParams5.WakelockPlusApi) {
                            layoutParams5.leftMargin = (-i28) / 2;
                        }
                        z = true;
                    } else if (layoutParams5.ColorUtilsCompanion) {
                        layoutParams5.IsEnabledMessage = i28;
                        layoutParams5.IsEnabledMessageCompanion = true;
                        layoutParams5.rightMargin = (-i28) / 2;
                        z = true;
                    } else {
                        if (i29 != 0) {
                            layoutParams5.leftMargin = i28 / 2;
                        }
                        if (i29 != childCount2 - 1) {
                            layoutParams5.rightMargin = i28 / 2;
                        }
                    }
                }
            }
        }
        if (z) {
            for (int i30 = 0; i30 < childCount2; i30++) {
                View childAt4 = getChildAt(i30);
                LayoutParams layoutParams6 = (LayoutParams) childAt4.getLayoutParams();
                if (layoutParams6.IsEnabledMessageCompanion) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((layoutParams6.ColorUtils * i11) + layoutParams6.IsEnabledMessage, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i4, i3 == 1073741824 ? i18 : i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static int ColorUtilsCompanion(android.view.View r5, int r6, int r7, int r8, int r9) {
        /*
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.appcompat.widget.ActionMenuView$LayoutParams r0 = (androidx.appcompat.widget.ActionMenuView.LayoutParams) r0
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            int r8 = android.view.View.MeasureSpec.getMode(r8)
            int r1 = r1 - r9
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            boolean r9 = r5 instanceof androidx.appcompat.view.menu.ActionMenuItemView
            if (r9 == 0) goto L1b
            r9 = r5
            androidx.appcompat.view.menu.ActionMenuItemView r9 = (androidx.appcompat.view.menu.ActionMenuItemView) r9
            goto L1c
        L1b:
            r9 = 0
        L1c:
            r1 = 0
            r2 = 1
            if (r9 == 0) goto L2d
            java.lang.CharSequence r9 = r9.getText()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            r9 = r9 ^ r2
            if (r9 == 0) goto L2d
            r9 = r2
            goto L2e
        L2d:
            r9 = r1
        L2e:
            if (r7 <= 0) goto L51
            r3 = 2
            if (r9 == 0) goto L35
            if (r7 < r3) goto L51
        L35:
            int r7 = r7 * r6
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r4)
            r5.measure(r7, r8)
            int r7 = r5.getMeasuredWidth()
            int r4 = r7 / r6
            int r7 = r7 % r6
            if (r7 == 0) goto L4a
            int r4 = r4 + 1
        L4a:
            if (r9 == 0) goto L4f
            if (r4 >= r3) goto L4f
            goto L52
        L4f:
            r3 = r4
            goto L52
        L51:
            r3 = r1
        L52:
            boolean r7 = r0.ColorUtilsCompanion
            if (r7 != 0) goto L5a
            if (r9 != 0) goto L59
            goto L5a
        L59:
            r1 = r2
        L5a:
            r0.FlutterError = r1
            r0.ColorUtils = r3
            int r6 = r6 * r3
            r7 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r7)
            r5.measure(r6, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.ColorUtilsCompanion(android.view.View, int, int, int, int):int");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.WakelockPlusApi) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean zColorUtils = ViewUtils.ColorUtils(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.ColorUtilsCompanion) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (ColorUtils(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zColorUtils) {
                        paddingLeft = getPaddingLeft() + layoutParams.leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - layoutParams.rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + layoutParams.leftMargin) + layoutParams.rightMargin;
                    ColorUtils(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zColorUtils) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                LayoutParams layoutParams2 = (LayoutParams) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !layoutParams2.ColorUtilsCompanion) {
                    int i15 = width2 - layoutParams2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + layoutParams2.leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            LayoutParams layoutParams3 = (LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !layoutParams3.ColorUtilsCompanion) {
                int i18 = paddingLeft2 + layoutParams3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = i18 + measuredWidth4 + layoutParams3.rightMargin + iMax;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.ColorUtilsCompanion;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.ColorUtils();
            ActionMenuPresenter.ActionButtonSubmenu actionButtonSubmenu = actionMenuPresenter.WakelockPlusApiCompanion;
            if (actionButtonSubmenu != null) {
                actionButtonSubmenu.IsEnabledMessageCompanion();
            }
        }
    }

    public void setOverflowIcon(Drawable drawable) {
        FlutterError();
        ActionMenuPresenter actionMenuPresenter = this.ColorUtilsCompanion;
        ActionMenuPresenter.OverflowMenuButton overflowMenuButton = actionMenuPresenter.WakelockPlusApiCompanioncodec2;
        if (overflowMenuButton != null) {
            overflowMenuButton.setImageDrawable(drawable);
        } else {
            actionMenuPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            actionMenuPresenter.WakelockPlusApiCodec = drawable;
        }
    }

    protected static LayoutParams IsEnabledMessageCompanion(ViewGroup.LayoutParams layoutParams) {
        LayoutParams layoutParams2;
        if (layoutParams != null) {
            if (layoutParams instanceof LayoutParams) {
                layoutParams2 = new LayoutParams((LayoutParams) layoutParams);
            } else {
                layoutParams2 = new LayoutParams(layoutParams);
            }
            if (layoutParams2.gravity <= 0) {
                layoutParams2.gravity = 16;
            }
            return layoutParams2;
        }
        LayoutParams layoutParams3 = new LayoutParams();
        layoutParams3.gravity = 16;
        return layoutParams3;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.ItemInvoker
    public final boolean IsEnabledMessage(MenuItemImpl menuItemImpl) {
        return this.IsEnabledMessage.performItemAction(menuItemImpl, 0);
    }

    public final Menu FlutterError() {
        if (this.IsEnabledMessage == null) {
            Context context = getContext();
            MenuBuilder menuBuilder = new MenuBuilder(context);
            this.IsEnabledMessage = menuBuilder;
            menuBuilder.setCallback(new MenuBuilderCallback());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.ColorUtilsCompanion = actionMenuPresenter;
            actionMenuPresenter._CREATION = true;
            actionMenuPresenter._BOUNDARY = true;
            ActionMenuPresenter actionMenuPresenter2 = this.ColorUtilsCompanion;
            MenuPresenter.Callback actionMenuPresenterCallback = this.ToggleMessageCompanion;
            if (actionMenuPresenterCallback == null) {
                actionMenuPresenterCallback = new ActionMenuPresenterCallback();
            }
            actionMenuPresenter2.setCallback(actionMenuPresenterCallback);
            this.IsEnabledMessage.addMenuPresenter(this.ColorUtilsCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            ActionMenuPresenter actionMenuPresenter3 = this.ColorUtilsCompanion;
            actionMenuPresenter3.WakelockPlusApi = this;
            initialize(actionMenuPresenter3.IsEnabledMessageCompanion);
        }
        return this.IsEnabledMessage;
    }

    private boolean ColorUtils(int i) {
        boolean zIsEnabledMessage = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof ActionMenuChildView)) {
            zIsEnabledMessage = ((ActionMenuChildView) childAt).IsEnabledMessage();
        }
        return (i <= 0 || !(childAt2 instanceof ActionMenuChildView)) ? zIsEnabledMessage : zIsEnabledMessage | ((ActionMenuChildView) childAt2).FlutterError();
    }

    class MenuBuilderCallback implements MenuBuilder.Callback {
        MenuBuilderCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
            return ActionMenuView.this.IsEnabledMessageCompanion != null && ActionMenuView.this.IsEnabledMessageCompanion.ColorUtilsCompanion(menuItem);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void onMenuModeChange(MenuBuilder menuBuilder) {
            if (ActionMenuView.this.FlutterError != null) {
                ActionMenuView.this.FlutterError.onMenuModeChange(menuBuilder);
            }
        }
    }

    static class ActionMenuPresenterCallback implements MenuPresenter.Callback {
        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public void IsEnabledMessage(MenuBuilder menuBuilder, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public boolean IsEnabledMessage(MenuBuilder menuBuilder) {
            return false;
        }

        ActionMenuPresenterCallback() {
        }
    }

    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {

        @ViewDebug.ExportedProperty
        public int ColorUtils;

        @ViewDebug.ExportedProperty
        public boolean ColorUtilsCompanion;

        @ViewDebug.ExportedProperty
        public boolean FlutterError;

        @ViewDebug.ExportedProperty
        public int IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        @ViewDebug.ExportedProperty
        public boolean WakelockPlusApi;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.ColorUtilsCompanion = layoutParams.ColorUtilsCompanion;
        }

        public LayoutParams() {
            super(-2, -2);
            this.ColorUtilsCompanion = false;
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams();
        layoutParams.gravity = 16;
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public /* synthetic */ LinearLayoutCompat.LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams();
        layoutParams.gravity = 16;
        return layoutParams;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public /* synthetic */ LinearLayoutCompat.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static LayoutParams IsEnabledMessageCompanion() {
        LayoutParams layoutParams = new LayoutParams();
        layoutParams.gravity = 16;
        layoutParams.ColorUtilsCompanion = true;
        return layoutParams;
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.ColorUtilsCompanion.ToggleMessage = z;
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.ColorUtilsCompanion = actionMenuPresenter;
        actionMenuPresenter.WakelockPlusApi = this;
        initialize(actionMenuPresenter.IsEnabledMessageCompanion);
    }

    public void setOverflowReserved(boolean z) {
        this.ColorUtils = z;
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.IsEnabledMessageCompanion = onMenuItemClickListener;
    }

    public void setMenuCallbacks(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.ToggleMessageCompanion = callback;
        this.FlutterError = callback2;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public void initialize(MenuBuilder menuBuilder) {
        this.IsEnabledMessage = menuBuilder;
    }
}
