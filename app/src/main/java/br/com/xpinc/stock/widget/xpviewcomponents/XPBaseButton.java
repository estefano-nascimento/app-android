package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH&¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\rH&¢\u0006\u0004\b\u0015\u0010\u0010J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\rH&¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\rH&¢\u0006\u0004\b!\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBaseButton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "buttonTextSpacing", "", "setButtonTextSpacing", "(F)V", "", "buttonIcon", "setButtonIcon", "(I)V", "setButtonIconVisible", "()V", "setEnabled", "buttonState", "setButtonState", "", "string", "setButtonText", "(Ljava/lang/String;)V", "", "bool", "setButtonTextAllCaps", "(Z)V", "buttonTextStyle", "setButtonTextStyle", TtmlNode.ATTR_TTS_COLOR, "setButtonLoadingColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class XPBaseButton extends LinearLayout {
    public abstract void setButtonIcon(int buttonIcon);

    public abstract void setButtonIconVisible();

    public abstract void setButtonLoadingColor(int color);

    public abstract void setButtonState(int buttonState);

    public abstract void setButtonText(String string);

    public abstract void setButtonTextAllCaps(boolean bool);

    public abstract void setButtonTextSpacing(float buttonTextSpacing);

    public abstract void setButtonTextStyle(int buttonTextStyle);

    public abstract void setEnabled();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPBaseButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
