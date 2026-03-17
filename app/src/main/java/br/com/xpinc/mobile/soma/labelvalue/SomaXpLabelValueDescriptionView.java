package br.com.xpinc.mobile.soma.labelvalue;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(level = DeprecationLevel.WARNING, message = "Use SomaXpInfoSheetView instead", replaceWith = @ReplaceWith(expression = "SomaXpInfoSheetView(context = context, infoType = SUBTITLE)", imports = {}))
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpLabelValueDescriptionView;", "Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpLabelValueView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V", "attrs", "ignoreThemeAttr", "", "setupTheme", "(Landroid/util/AttributeSet;Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpLabelValueDescriptionView extends SomaXpLabelValueView {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpLabelValueDescriptionView(Context context, AttributeSet attributeSet, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtilsCompanion + 71;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtils + 17;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            i = 0;
        }
        if ((i2 & 8) != 0) {
            int i7 = ColorUtilsCompanion + 45;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            z = false;
        }
        this(context, attributeSet, i, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpLabelValueDescriptionView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i, z);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    @Override // br.com.xpinc.mobile.soma.labelvalue.SomaXpLabelValueView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setupTheme(android.util.AttributeSet r12, boolean r13) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.labelvalue.SomaXpLabelValueDescriptionView.ColorUtils
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.labelvalue.SomaXpLabelValueDescriptionView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            r1 = 82
            int r1 = r1 / r2
            if (r13 == 0) goto L1c
            goto L17
        L15:
            if (r13 == 0) goto L1c
        L17:
            android.content.Context r12 = r11.getContext()
            goto L5c
        L1c:
            android.content.Context r13 = r11.getContext()
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r1)
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.style.ToggleMessage
            r3 = 3
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r5[r2] = r13
            r13 = 1
            r5[r13] = r12
            java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
            r5[r0] = r12
            int r10 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r8 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r6 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r4 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            r9 = 1501796916(0x59839a34, float:4.630346E15)
            r7 = -1501796914(0xffffffffa67c65ce, float:-8.7568034E-16)
            java.lang.Object r12 = br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(r4, r5, r6, r7, r8, r9, r10)
            android.view.ContextThemeWrapper r12 = (android.view.ContextThemeWrapper) r12
            android.content.Context r12 = (android.content.Context) r12
            int r13 = br.com.xpinc.mobile.soma.labelvalue.SomaXpLabelValueDescriptionView.ColorUtilsCompanion
            int r13 = r13 + 47
            int r1 = r13 % 128
            br.com.xpinc.mobile.soma.labelvalue.SomaXpLabelValueDescriptionView.ColorUtils = r1
            int r13 = r13 % r0
        L5c:
            android.view.LayoutInflater r12 = android.view.LayoutInflater.from(r12)
            int r13 = br.com.xpinc.mobile.soma.xpComponents.R.layout.IPostMessageServiceStub
            r0 = r11
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r12.inflate(r13, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.labelvalue.SomaXpLabelValueDescriptionView.setupTheme(android.util.AttributeSet, boolean):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpLabelValueDescriptionView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, false, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpLabelValueDescriptionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, false, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpLabelValueDescriptionView(Context context) {
        this(context, null, 0, false, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
