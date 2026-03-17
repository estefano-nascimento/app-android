package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TintTypedArray;

/* JADX INFO: loaded from: classes2.dex */
public class ListMenuItemView extends LinearLayout implements MenuView.ItemView, AbsListView.SelectionBoundsAdjuster {
    private Drawable ArtificialStackFrames;
    private CheckBox ColorUtils;
    private boolean ColorUtilsCompanion;
    private TextView CoroutineDebuggingKt;
    private ImageView FlutterError;
    private LinearLayout IsEnabledMessage;
    private Drawable IsEnabledMessageCompanion;
    private ImageView Messages_gKt;
    private MenuItemImpl ToggleMessage;
    private boolean ToggleMessageCompanion;
    private LayoutInflater WakelockPlusApi;
    private RadioButton WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private TextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private ImageView WakelockPlusApiCompanioncodec2;
    private Context _BOUNDARY;

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean prefersCondensedTitle() {
        return false;
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.write);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(getContext(), attributeSet, R.styleable.MediaSessionCompatMediaSessionImplApi29, i, 0);
        this.IsEnabledMessageCompanion = tintTypedArrayColorUtils.ColorUtilsCompanion(R.styleable.MediaSessionCompatMediaSessionImplBaseCommand);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = tintTypedArrayColorUtils.ColorUtilsCompanion.getResourceId(R.styleable.MediaSessionCompatMediaSessionImplBase1, -1);
        this.WakelockPlusApiCompanion = tintTypedArrayColorUtils.ColorUtilsCompanion.getBoolean(R.styleable.MediaSessionCompatMediaSessionImplBaseMessageHandler, false);
        this._BOUNDARY = context;
        this.ArtificialStackFrames = tintTypedArrayColorUtils.ColorUtilsCompanion(R.styleable.MediaSessionCompatOnActiveChangeListener);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.INotificationSideChannelStubProxy, 0);
        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.hasValue(0);
        tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.IsEnabledMessageCompanion);
        TextView textView = (TextView) findViewById(R.id.ITrustedWebActivityService);
        this.CoroutineDebuggingKt = textView;
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i != -1) {
            textView.setTextAppearance(this._BOUNDARY, i);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (TextView) findViewById(R.id.IPostMessageServiceStubProxy);
        ImageView imageView = (ImageView) findViewById(R.id.ITrustedWebActivityServiceDefault);
        this.WakelockPlusApiCompanioncodec2 = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.ArtificialStackFrames);
        }
        this.FlutterError = (ImageView) findViewById(R.id.ICustomTabsCallbackStubProxy);
        this.IsEnabledMessage = (LinearLayout) findViewById(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initialize(androidx.appcompat.view.menu.MenuItemImpl r4, int r5) {
        /*
            r3 = this;
            r3.ToggleMessage = r4
            boolean r5 = r4.isVisible()
            r0 = 8
            r1 = 0
            if (r5 == 0) goto Ld
            r5 = r1
            goto Le
        Ld:
            r5 = r0
        Le:
            r3.setVisibility(r5)
            boolean r5 = r3.prefersCondensedTitle()
            if (r5 == 0) goto L1c
            java.lang.CharSequence r5 = r4.getTitleCondensed()
            goto L20
        L1c:
            java.lang.CharSequence r5 = r4.getTitle()
        L20:
            r3.setTitle(r5)
            boolean r5 = r4.isCheckable()
            r3.setCheckable(r5)
            androidx.appcompat.view.menu.MenuBuilder r5 = r4.IsEnabledMessage
            boolean r5 = r5.isShortcutsVisible()
            if (r5 == 0) goto L43
            androidx.appcompat.view.menu.MenuBuilder r5 = r4.IsEnabledMessage
            boolean r5 = r5.isQwertyMode()
            if (r5 == 0) goto L3d
            char r5 = r4.Messages_gKt
            goto L3f
        L3d:
            char r5 = r4.WakelockPlusApi
        L3f:
            if (r5 == 0) goto L43
            r5 = 1
            goto L44
        L43:
            r5 = r1
        L44:
            androidx.appcompat.view.menu.MenuBuilder r2 = r4.IsEnabledMessage
            boolean r2 = r2.isQwertyMode()
            if (r2 == 0) goto L4f
            char r2 = r4.Messages_gKt
            goto L51
        L4f:
            char r2 = r4.WakelockPlusApi
        L51:
            r3.setShortcut(r5, r2)
            android.graphics.drawable.Drawable r5 = r4.getIcon()
            r3.setIcon(r5)
            boolean r5 = r4.isEnabled()
            r3.setEnabled(r5)
            boolean r5 = r4.hasSubMenu()
            android.widget.ImageView r2 = r3.WakelockPlusApiCompanioncodec2
            if (r2 == 0) goto L70
            if (r5 == 0) goto L6d
            r0 = r1
        L6d:
            r2.setVisibility(r0)
        L70:
            java.lang.CharSequence r4 = r4.getContentDescription()
            r3.setContentDescription(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.initialize(androidx.appcompat.view.menu.MenuItemImpl, int):void");
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.CoroutineDebuggingKt.setText(charSequence);
            if (this.CoroutineDebuggingKt.getVisibility() != 0) {
                this.CoroutineDebuggingKt.setVisibility(0);
                return;
            }
            return;
        }
        if (this.CoroutineDebuggingKt.getVisibility() != 8) {
            this.CoroutineDebuggingKt.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setShortcut(boolean r8, char r9) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.setShortcut(boolean, char):void");
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.ToggleMessage.IsEnabledMessage.getOptionalIconsVisible() || this.ColorUtilsCompanion;
        if (z || this.WakelockPlusApiCompanion) {
            ImageView imageView = this.Messages_gKt;
            if (imageView == null && drawable == null && !this.WakelockPlusApiCompanion) {
                return;
            }
            if (imageView == null) {
                if (this.WakelockPlusApi == null) {
                    this.WakelockPlusApi = LayoutInflater.from(getContext());
                }
                ImageView imageView2 = (ImageView) this.WakelockPlusApi.inflate(R.layout.WakelockPlusApiCompanioncodec2, (ViewGroup) this, false);
                this.Messages_gKt = imageView2;
                LinearLayout linearLayout = this.IsEnabledMessage;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable != null || this.WakelockPlusApiCompanion) {
                ImageView imageView3 = this.Messages_gKt;
                if (!z) {
                    drawable = null;
                }
                imageView3.setImageDrawable(drawable);
                if (this.Messages_gKt.getVisibility() != 0) {
                    this.Messages_gKt.setVisibility(0);
                    return;
                }
                return;
            }
            this.Messages_gKt.setVisibility(8);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.Messages_gKt != null && this.WakelockPlusApiCompanion) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.Messages_gKt.getLayoutParams();
            if (layoutParams.height > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = layoutParams.height;
            }
        }
        super.onMeasure(i, i2);
    }

    private void IsEnabledMessageCompanion() {
        if (this.WakelockPlusApi == null) {
            this.WakelockPlusApi = LayoutInflater.from(getContext());
        }
        RadioButton radioButton = (RadioButton) this.WakelockPlusApi.inflate(R.layout.WakelockPlusApiCodec, (ViewGroup) this, false);
        this.WakelockPlusApiCodec = radioButton;
        LinearLayout linearLayout = this.IsEnabledMessage;
        if (linearLayout != null) {
            linearLayout.addView(radioButton, -1);
        } else {
            addView(radioButton, -1);
        }
    }

    private void IsEnabledMessage() {
        if (this.WakelockPlusApi == null) {
            this.WakelockPlusApi = LayoutInflater.from(getContext());
        }
        CheckBox checkBox = (CheckBox) this.WakelockPlusApi.inflate(R.layout.WakelockPlusApiCompanion, (ViewGroup) this, false);
        this.ColorUtils = checkBox;
        LinearLayout linearLayout = this.IsEnabledMessage;
        if (linearLayout != null) {
            linearLayout.addView(checkBox, -1);
        } else {
            addView(checkBox, -1);
        }
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.FlutterError;
        if (imageView != null) {
            imageView.setVisibility((this.ToggleMessageCompanion || !z) ? 8 : 0);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.FlutterError;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.FlutterError.getLayoutParams();
        rect.top += this.FlutterError.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.WakelockPlusApiCodec == null && this.ColorUtils == null) {
            return;
        }
        if ((this.ToggleMessage.FlutterError & 4) != 0) {
            if (this.WakelockPlusApiCodec == null) {
                IsEnabledMessageCompanion();
            }
            compoundButton = this.WakelockPlusApiCodec;
            view = this.ColorUtils;
        } else {
            if (this.ColorUtils == null) {
                IsEnabledMessage();
            }
            compoundButton = this.ColorUtils;
            view = this.WakelockPlusApiCodec;
        }
        if (z) {
            compoundButton.setChecked(this.ToggleMessage.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.ColorUtils;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.WakelockPlusApiCodec;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.ToggleMessage.FlutterError & 4) != 0) {
            if (this.WakelockPlusApiCodec == null) {
                IsEnabledMessageCompanion();
            }
            compoundButton = this.WakelockPlusApiCodec;
        } else {
            if (this.ColorUtils == null) {
                IsEnabledMessage();
            }
            compoundButton = this.ColorUtils;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.ColorUtilsCompanion = z;
        this.WakelockPlusApiCompanion = z;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.ToggleMessage;
    }
}
