package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.MultiAutoCompleteTextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableCompoundDrawablesView;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes2.dex */
public class AppCompatMultiAutoCompleteTextView extends MultiAutoCompleteTextView implements TintableBackgroundView, EmojiCompatConfigurationView, TintableCompoundDrawablesView {
    private static final int[] IsEnabledMessageCompanion = {R.attr.popupBackground};
    private final AppCompatBackgroundHelper ColorUtils;
    private final AppCompatTextHelper ColorUtilsCompanion;
    private final AppCompatEmojiEditTextHelper FlutterError;

    /* JADX INFO: loaded from: classes6.dex */
    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<AppCompatMultiAutoCompleteTextView> {
        private int ColorUtils;
        private int ColorUtilsCompanion;
        private int FlutterError;
        private int IsEnabledMessage;
        private boolean IsEnabledMessageCompanion = false;

        public final void mapProperties(PropertyMapper propertyMapper) {
            this.IsEnabledMessage = propertyMapper.mapObject("backgroundTint", androidx.appcompat.R.attr.ICustomTabsService);
            this.ColorUtilsCompanion = propertyMapper.mapObject("backgroundTintMode", androidx.appcompat.R.attr.ICustomTabsCallbackStubProxy);
            this.ColorUtils = propertyMapper.mapObject("drawableTint", androidx.appcompat.R.attr.INotificationSideChannelStub);
            this.FlutterError = propertyMapper.mapObject("drawableTintMode", androidx.appcompat.R.attr.read);
            this.IsEnabledMessageCompanion = true;
        }

        /* JADX INFO: renamed from: bL_, reason: merged with bridge method [inline-methods] */
        public final void readProperties(AppCompatMultiAutoCompleteTextView appCompatMultiAutoCompleteTextView, PropertyReader propertyReader) {
            if (!this.IsEnabledMessageCompanion) {
                throw ComponentDialog$$ExternalSyntheticApiModelOutline0.az_();
            }
            propertyReader.readObject(this.IsEnabledMessage, appCompatMultiAutoCompleteTextView.getBackgroundTintList());
            propertyReader.readObject(this.ColorUtilsCompanion, appCompatMultiAutoCompleteTextView.getBackgroundTintMode());
            propertyReader.readObject(this.ColorUtils, appCompatMultiAutoCompleteTextView.getCompoundDrawableTintList());
            propertyReader.readObject(this.FlutterError, appCompatMultiAutoCompleteTextView.getCompoundDrawableTintMode());
        }
    }

    public AppCompatMultiAutoCompleteTextView(Context context) {
        this(context, null);
    }

    public AppCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr._CREATION);
    }

    public AppCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.IsEnabledMessage(context), attributeSet, i);
        ThemeUtils.ColorUtilsCompanion(this, getContext());
        TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(getContext(), attributeSet, IsEnabledMessageCompanion, i, 0);
        if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(0)) {
            setDropDownBackgroundDrawable(tintTypedArrayColorUtils.ColorUtilsCompanion(0));
        }
        tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.ColorUtils = appCompatBackgroundHelper;
        appCompatBackgroundHelper.IsEnabledMessageCompanion(attributeSet, i);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.ColorUtilsCompanion = appCompatTextHelper;
        appCompatTextHelper.IsEnabledMessage(attributeSet, i);
        appCompatTextHelper.IsEnabledMessage();
        AppCompatEmojiEditTextHelper appCompatEmojiEditTextHelper = new AppCompatEmojiEditTextHelper(this);
        this.FlutterError = appCompatEmojiEditTextHelper;
        appCompatEmojiEditTextHelper.IsEnabledMessage(attributeSet, i);
        IsEnabledMessage(appCompatEmojiEditTextHelper);
    }

    void IsEnabledMessage(AppCompatEmojiEditTextHelper appCompatEmojiEditTextHelper) {
        KeyListener keyListener = getKeyListener();
        if (appCompatEmojiEditTextHelper.FlutterError(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerColorUtilsCompanion = appCompatEmojiEditTextHelper.ColorUtilsCompanion(keyListener);
            if (keyListenerColorUtilsCompanion == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerColorUtilsCompanion);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(AppCompatResources.ColorUtilsCompanion(getContext(), i));
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.ColorUtils;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.ColorUtilsCompanion(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.ColorUtils;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.IsEnabledMessageCompanion(drawable);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.ColorUtils;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.ColorUtils(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.ColorUtils;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.ColorUtilsCompanion(mode);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.ColorUtils;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.IsEnabledMessageCompanion();
        }
        AppCompatTextHelper appCompatTextHelper = this.ColorUtilsCompanion;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.IsEnabledMessage();
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper appCompatTextHelper = this.ColorUtilsCompanion;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.IsEnabledMessage(context, i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.FlutterError.IsEnabledMessage(AppCompatHintHelper.IsEnabledMessage(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.FlutterError.ColorUtilsCompanion(keyListener));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.FlutterError.IsEnabledMessage(z);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.ColorUtilsCompanion;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.WakelockPlusApiCodec();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.ColorUtilsCompanion;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.WakelockPlusApiCodec();
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.ColorUtilsCompanion.IsEnabledMessage(colorStateList);
        this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(mode);
        this.ColorUtilsCompanion.IsEnabledMessage();
    }
}
