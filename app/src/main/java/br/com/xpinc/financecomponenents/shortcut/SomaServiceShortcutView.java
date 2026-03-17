package br.com.xpinc.financecomponenents.shortcut;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.SomaServiceShortcutBinding;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR.\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R.\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%"}, d2 = {"Lbr/com/xpinc/financecomponenents/shortcut/SomaServiceShortcutView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/financecomponenents/databinding/SomaServiceShortcutBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/databinding/SomaServiceShortcutBinding;", "IsEnabledMessageCompanion", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "description", "getDescription", "setDescription", "iconRes", "Ljava/lang/Integer;", "getIconRes", "()Ljava/lang/Integer;", "setIconRes", "(Ljava/lang/Integer;)V", "", "hasNewIndicator", "Z", "getHasNewIndicator", "()Z", "setHasNewIndicator", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaServiceShortcutView extends LinearLayout {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaServiceShortcutBinding IsEnabledMessageCompanion;
    private String description;
    private boolean hasNewIndicator;
    private Integer iconRes;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaServiceShortcutView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = FlutterError + 7;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i6 = IsEnabledMessage + 93;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaServiceShortcutView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaServiceShortcutBinding somaServiceShortcutBindingFlutterError = SomaServiceShortcutBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaServiceShortcutBindingFlutterError, "");
        this.IsEnabledMessageCompanion = somaServiceShortcutBindingFlutterError;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.removeOnContextAvailableListener);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.removeOnUserLeaveHintListener);
        if (string != null) {
            setTitle(string);
            int i2 = 2 % 2;
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.removeOnNewIntentListener, -1);
        if (resourceId != -1) {
            int i3 = FlutterError + 29;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            somaServiceShortcutBindingFlutterError.IsEnabledMessage.setTextColor(resourceId);
            int i5 = FlutterError + 125;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.removeMenuProvider);
        if (string2 != null) {
            setDescription(string2);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.registerForActivityResult, -1);
        if (resourceId2 != -1) {
            somaServiceShortcutBindingFlutterError.IsEnabledMessageCompanion.setTextColor(resourceId2);
            int i7 = 2 % 2;
        }
        setHasNewIndicator(typedArrayObtainStyledAttributes.getBoolean(R.styleable.removeOnConfigurationChangedListener, false));
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.removeOnMultiWindowModeChangedListener, -1);
        if (resourceId3 != -1) {
            setIconRes(Integer.valueOf(resourceId3));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.title = "";
        this.description = "";
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.title = str;
        this.IsEnabledMessageCompanion.IsEnabledMessage.setText(str);
        int i4 = IsEnabledMessage + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(str);
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setIconRes(java.lang.Integer r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.shortcut.SomaServiceShortcutView.IsEnabledMessage
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.shortcut.SomaServiceShortcutView.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L14
            r4.iconRes = r5
            if (r5 != 0) goto L22
            goto L18
        L14:
            r4.iconRes = r5
            if (r5 != 0) goto L22
        L18:
            br.com.xpinc.financecomponenents.databinding.SomaServiceShortcutBinding r1 = r4.IsEnabledMessageCompanion
            androidx.appcompat.widget.AppCompatImageView r1 = r1.ColorUtils
            r3 = 8
            r1.setVisibility(r3)
            goto L29
        L22:
            br.com.xpinc.financecomponenents.databinding.SomaServiceShortcutBinding r1 = r4.IsEnabledMessageCompanion
            androidx.appcompat.widget.AppCompatImageView r1 = r1.ColorUtils
            r1.setVisibility(r2)
        L29:
            br.com.xpinc.financecomponenents.databinding.SomaServiceShortcutBinding r1 = r4.IsEnabledMessageCompanion
            androidx.appcompat.widget.AppCompatImageView r1 = r1.ColorUtils
            if (r5 == 0) goto L3c
            int r2 = br.com.xpinc.financecomponenents.shortcut.SomaServiceShortcutView.FlutterError
            int r2 = r2 + 125
            int r3 = r2 % 128
            br.com.xpinc.financecomponenents.shortcut.SomaServiceShortcutView.IsEnabledMessage = r3
            int r2 = r2 % r0
            int r2 = r5.intValue()
        L3c:
            r1.setImageResource(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.shortcut.SomaServiceShortcutView.setIconRes(java.lang.Integer):void");
    }

    public final void setHasNewIndicator(boolean z) {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.hasNewIndicator = z;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.WakelockPlusApi;
        if (this.hasNewIndicator) {
            int i5 = FlutterError + 41;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        } else {
            i = 8;
        }
        somaTextView.setVisibility(i);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getIconRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.iconRes;
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final boolean getHasNewIndicator() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.hasNewIndicator;
        int i4 = i3 + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.description;
            int i4 = 53 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaServiceShortcutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaServiceShortcutView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
