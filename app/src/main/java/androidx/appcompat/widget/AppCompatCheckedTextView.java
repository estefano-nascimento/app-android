package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.CheckedTextView;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TintableCheckedTextView;
import androidx.core.widget.TintableCompoundDrawablesView;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes2.dex */
public class AppCompatCheckedTextView extends CheckedTextView implements TintableCheckedTextView, TintableBackgroundView, EmojiCompatConfigurationView, TintableCompoundDrawablesView {
    private final AppCompatTextHelper ColorUtils;
    private final AppCompatBackgroundHelper ColorUtilsCompanion;
    private AppCompatEmojiTextHelper IsEnabledMessage;
    private final AppCompatCheckedTextViewHelper IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes6.dex */
    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<AppCompatCheckedTextView> {
        private int ColorUtils;
        private int ColorUtilsCompanion;
        private int FlutterError;
        private int IsEnabledMessage;
        private int IsEnabledMessageCompanion;
        private boolean ToggleMessageCompanion = false;
        private int WakelockPlusApiCompanion;

        public final void mapProperties(PropertyMapper propertyMapper) {
            this.ColorUtils = propertyMapper.mapObject("backgroundTint", R.attr.ICustomTabsService);
            this.ColorUtilsCompanion = propertyMapper.mapObject("backgroundTintMode", R.attr.ICustomTabsCallbackStubProxy);
            this.IsEnabledMessageCompanion = propertyMapper.mapObject("checkMarkTint", R.attr.ICustomTabsServiceStubProxy);
            this.FlutterError = propertyMapper.mapObject("checkMarkTintMode", R.attr.ICustomTabsServiceStub);
            this.IsEnabledMessage = propertyMapper.mapObject("drawableTint", R.attr.INotificationSideChannelStub);
            this.WakelockPlusApiCompanion = propertyMapper.mapObject("drawableTintMode", R.attr.read);
            this.ToggleMessageCompanion = true;
        }

        /* JADX INFO: renamed from: bF_, reason: merged with bridge method [inline-methods] */
        public final void readProperties(AppCompatCheckedTextView appCompatCheckedTextView, PropertyReader propertyReader) {
            if (!this.ToggleMessageCompanion) {
                throw ComponentDialog$$ExternalSyntheticApiModelOutline0.az_();
            }
            propertyReader.readObject(this.ColorUtils, appCompatCheckedTextView.getBackgroundTintList());
            propertyReader.readObject(this.ColorUtilsCompanion, appCompatCheckedTextView.getBackgroundTintMode());
            propertyReader.readObject(this.IsEnabledMessageCompanion, appCompatCheckedTextView.getCheckMarkTintList());
            propertyReader.readObject(this.FlutterError, appCompatCheckedTextView.getCheckMarkTintMode());
            propertyReader.readObject(this.IsEnabledMessage, appCompatCheckedTextView.getCompoundDrawableTintList());
            propertyReader.readObject(this.WakelockPlusApiCompanion, appCompatCheckedTextView.getCompoundDrawableTintMode());
        }
    }

    public AppCompatCheckedTextView(Context context) {
        this(context, null);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.IEngagementSignalsCallback_Parcel);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.IsEnabledMessage(context), attributeSet, i);
        ThemeUtils.ColorUtilsCompanion(this, getContext());
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.ColorUtils = appCompatTextHelper;
        appCompatTextHelper.IsEnabledMessage(attributeSet, i);
        appCompatTextHelper.IsEnabledMessage();
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.ColorUtilsCompanion = appCompatBackgroundHelper;
        appCompatBackgroundHelper.IsEnabledMessageCompanion(attributeSet, i);
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = new AppCompatCheckedTextViewHelper(this);
        this.IsEnabledMessageCompanion = appCompatCheckedTextViewHelper;
        appCompatCheckedTextViewHelper.IsEnabledMessageCompanion(attributeSet, i);
        IsEnabledMessageCompanion().IsEnabledMessage(attributeSet, i);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.IsEnabledMessageCompanion;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.ColorUtils();
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(AppCompatResources.ColorUtilsCompanion(getContext(), i));
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.IsEnabledMessageCompanion;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.ColorUtilsCompanion(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.IsEnabledMessageCompanion;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.ColorUtilsCompanion(mode);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.ColorUtilsCompanion;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.ColorUtils(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.ColorUtilsCompanion;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.ColorUtilsCompanion(mode);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.ColorUtilsCompanion;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.IsEnabledMessageCompanion(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.ColorUtilsCompanion;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.ColorUtilsCompanion(i);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper appCompatTextHelper = this.ColorUtils;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.IsEnabledMessage(context, i);
        }
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatTextHelper appCompatTextHelper = this.ColorUtils;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.IsEnabledMessage();
        }
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.ColorUtilsCompanion;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.IsEnabledMessageCompanion();
        }
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.IsEnabledMessageCompanion;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.IsEnabledMessageCompanion();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return AppCompatHintHelper.IsEnabledMessage(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.ColorUtils(this, callback));
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.ColorUtilsCompanion(super.getCustomSelectionActionModeCallback());
    }

    private AppCompatEmojiTextHelper IsEnabledMessageCompanion() {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = new AppCompatEmojiTextHelper(this);
        }
        return this.IsEnabledMessage;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        IsEnabledMessageCompanion().IsEnabledMessageCompanion(z);
    }

    public void setEmojiCompatEnabled(boolean z) {
        IsEnabledMessageCompanion().IsEnabledMessage(z);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.ColorUtils;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.WakelockPlusApiCodec();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.ColorUtils;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.WakelockPlusApiCodec();
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.ColorUtils.IsEnabledMessage(colorStateList);
        this.ColorUtils.IsEnabledMessage();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.ColorUtils.ColorUtilsCompanion(mode);
        this.ColorUtils.IsEnabledMessage();
    }
}
