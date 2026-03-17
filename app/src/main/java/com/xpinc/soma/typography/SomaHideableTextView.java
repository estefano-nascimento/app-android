package com.xpinc.soma.typography;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 )2\u00020\u0001:\u0001)B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\"\u0010\u001e\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010$\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&\"\u0004\b'\u0010("}, d2 = {"Lcom/xpinc/soma/typography/SomaHideableTextView;", "Lcom/xpinc/soma/typography/SomaTextView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Landroid/text/SpannableString;", "", "IsEnabledMessage", "(Ljava/lang/String;Landroid/text/SpannableString;)V", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "I", "FlutterError", "value", "currentText", "getCurrentText", "()Ljava/lang/String;", "setCurrentText", "(Ljava/lang/String;)V", "prefix", "getPrefix", "setPrefix", "hideableTextViewHiddenTextColor", "getHideableTextViewHiddenTextColor", "()I", "setHideableTextViewHiddenTextColor", "(I)V", "", "isHide", "Z", "()Z", "setHide", "(Z)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaHideableTextView extends SomaTextView {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int FlutterError;
    private String currentText;
    private int hideableTextViewHiddenTextColor;
    private boolean isHide;
    private String prefix;

    public /* synthetic */ SomaHideableTextView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaHideableTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = getCurrentTextColor();
        this.currentText = getText().toString();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatTransportControlsApi24, i, i2);
        this.hideableTextViewHiddenTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, 0);
        this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsApi23);
        setPrefix(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsApi29));
        setHide(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompat, true));
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        typedArrayObtainStyledAttributes.recycle();
        this.isHide = true;
    }

    public final void setCurrentText(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.currentText = str;
        setHide(this.isHide);
    }

    public final void setPrefix(String str) {
        this.prefix = str;
        setHide(this.isHide);
    }

    private final void IsEnabledMessage(String p0, SpannableString p1) {
        String str = p0;
        if (str == null || str.length() == 0) {
            setText(p1);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StringBuilder sb = new StringBuilder();
        sb.append(p0);
        sb.append(" ");
        setText(spannableStringBuilder.append((CharSequence) sb.toString()).append((CharSequence) p1));
    }

    public final void setHide(boolean z) {
        this.isHide = z;
        if (z) {
            String string = this.ColorUtilsCompanion;
            if (string == null) {
                string = getContext().getString(R.string.IsEnabledMessageCompanion);
                Intrinsics.checkNotNullExpressionValue(string, "");
            }
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ForegroundColorSpan(this.hideableTextViewHiddenTextColor), 0, spannableString.length(), 33);
            spannableString.setSpan(new CenterScaleSpan(), 0, spannableString.length(), 33);
            IsEnabledMessage(this.prefix, spannableString);
            return;
        }
        SpannableString spannableString2 = new SpannableString(this.currentText);
        spannableString2.setSpan(new ForegroundColorSpan(this.FlutterError), 0, spannableString2.length(), 33);
        IsEnabledMessage(this.prefix, spannableString2);
    }

    public final void setHideableTextViewHiddenTextColor(int i) {
        this.hideableTextViewHiddenTextColor = i;
    }

    /* JADX INFO: renamed from: isHide, reason: from getter */
    public final boolean getIsHide() {
        return this.isHide;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final int getHideableTextViewHiddenTextColor() {
        return this.hideableTextViewHiddenTextColor;
    }

    public final String getCurrentText() {
        return this.currentText;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaHideableTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaHideableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaHideableTextView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
