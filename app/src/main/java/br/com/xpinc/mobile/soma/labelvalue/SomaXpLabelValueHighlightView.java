package br.com.xpinc.mobile.soma.labelvalue;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(level = DeprecationLevel.WARNING, message = "Use SomaXpInfoSheetView instead", replaceWith = @ReplaceWith(expression = "SomaXpInfoSheetView(context = context, infoType = INFO)", imports = {}))
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpLabelValueHighlightView;", "Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpLabelValueView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V", "attrs", "ignoreThemeAttr", "", "setupTheme", "(Landroid/util/AttributeSet;Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpLabelValueHighlightView extends SomaXpLabelValueView {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpLabelValueHighlightView(Context context, AttributeSet attributeSet, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessage + 83;
            ColorUtils = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i4 = IsEnabledMessage + 35;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            i = 0;
        }
        if ((i2 & 8) != 0) {
            int i7 = ColorUtils + 13;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            z = false;
        }
        this(context, attributeSet, i, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpLabelValueHighlightView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i, z);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Override // br.com.xpinc.mobile.soma.labelvalue.SomaXpLabelValueView
    public final void setupTheme(AttributeSet attrs, boolean ignoreThemeAttr) {
        ContextThemeWrapper context;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(!ignoreThemeAttr)) {
            int i4 = i3 + 17;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            context = getContext();
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            context = (ContextThemeWrapper) ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{context2, attrs, Integer.valueOf(R.style.WakelockPlusApiCompanion)}, DigestSignatureSpi.SHA512_256.ColorUtils(), -1501796914, DigestSignatureSpi.SHA512_256.ColorUtils(), 1501796916, DigestSignatureSpi.SHA512_256.ColorUtils());
        }
        LayoutInflater.from(context).inflate(R.layout.IPostMessageServiceStub, this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpLabelValueHighlightView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, false, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpLabelValueHighlightView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, false, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpLabelValueHighlightView(Context context) {
        this(context, null, 0, false, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
