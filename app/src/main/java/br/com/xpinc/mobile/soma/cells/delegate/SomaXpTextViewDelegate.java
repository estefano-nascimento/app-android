package br.com.xpinc.mobile.soma.cells.delegate;

import android.view.View;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ&\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ.\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00022\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/delegate/SomaXpTextViewDelegate;", "Lkotlin/properties/ReadWriteProperty;", "Landroid/view/View;", "", "Lcom/xpinc/soma/typography/SomaTextView;", "p0", "Lkotlin/Function0;", "", "p1", "<init>", "(Lcom/xpinc/soma/typography/SomaTextView;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/reflect/KProperty;", "ColorUtils", "(Landroid/view/View;Lkotlin/reflect/KProperty;)Ljava/lang/String;", "p2", "", "(Landroid/view/View;Lkotlin/reflect/KProperty;Ljava/lang/String;)V", "Lcom/xpinc/soma/typography/SomaTextView;", "FlutterError", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpTextViewDelegate implements ReadWriteProperty<View, String> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaTextView FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<Boolean> ColorUtils;

    private SomaXpTextViewDelegate(SomaTextView somaTextView, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(somaTextView, "");
        this.FlutterError = somaTextView;
        this.ColorUtils = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpTextViewDelegate(SomaTextView somaTextView, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 65;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 3;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            function0 = null;
        }
        this(somaTextView, function0);
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils((View) obj, kProperty);
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtils;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final /* synthetic */ void setValue(View view, KProperty kProperty, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        View view2 = view;
        String str2 = str;
        if (i2 % 2 != 0) {
            ColorUtils(view2, kProperty, str2);
            int i3 = 23 / 0;
        } else {
            ColorUtils(view2, kProperty, str2);
        }
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066 A[PHI: r6 r8
      0x0066: PHI (r6v8 com.xpinc.soma.typography.SomaTextView) = (r6v3 com.xpinc.soma.typography.SomaTextView), (r6v11 com.xpinc.soma.typography.SomaTextView) binds: [B:8:0x003f, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r8v3 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:8:0x003f, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[PHI: r6
      0x006e: PHI (r6v6 com.xpinc.soma.typography.SomaTextView) = 
      (r6v4 com.xpinc.soma.typography.SomaTextView)
      (r6v4 com.xpinc.soma.typography.SomaTextView)
      (r6v4 com.xpinc.soma.typography.SomaTextView)
      (r6v8 com.xpinc.soma.typography.SomaTextView)
      (r6v8 com.xpinc.soma.typography.SomaTextView)
     binds: [B:10:0x004b, B:13:0x0058, B:15:0x005e, B:19:0x0066, B:21:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041 A[PHI: r6 r7 r8
      0x0041: PHI (r6v4 com.xpinc.soma.typography.SomaTextView) = (r6v3 com.xpinc.soma.typography.SomaTextView), (r6v11 com.xpinc.soma.typography.SomaTextView) binds: [B:8:0x003f, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r7v2 kotlin.jvm.functions.Function0<java.lang.Boolean>) = (r7v1 kotlin.jvm.functions.Function0<java.lang.Boolean>), (r7v11 kotlin.jvm.functions.Function0<java.lang.Boolean>) binds: [B:8:0x003f, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:8:0x003f, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(android.view.View r6, kotlin.reflect.KProperty<?> r7, java.lang.String r8) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cells.delegate.SomaXpTextViewDelegate.IsEnabledMessage
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.delegate.SomaXpTextViewDelegate.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            java.lang.String r4 = ""
            if (r1 == 0) goto L2a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            r5.IsEnabledMessageCompanion = r8
            com.xpinc.soma.typography.SomaTextView r6 = r5.FlutterError
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r6.setText(r8)
            com.xpinc.soma.typography.SomaTextView r6 = r5.FlutterError
            android.view.View r6 = (android.view.View) r6
            kotlin.jvm.functions.Function0<java.lang.Boolean> r7 = r5.ColorUtils
            if (r7 == 0) goto L66
            goto L41
        L2a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            r5.IsEnabledMessageCompanion = r8
            com.xpinc.soma.typography.SomaTextView r6 = r5.FlutterError
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r6.setText(r8)
            com.xpinc.soma.typography.SomaTextView r6 = r5.FlutterError
            android.view.View r6 = (android.view.View) r6
            kotlin.jvm.functions.Function0<java.lang.Boolean> r7 = r5.ColorUtils
            if (r7 == 0) goto L66
        L41:
            java.lang.Object r7 = r7.invoke()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L6e
            int r7 = br.com.xpinc.mobile.soma.cells.delegate.SomaXpTextViewDelegate.ColorUtilsCompanion
            int r7 = r7 + 11
            int r1 = r7 % 128
            br.com.xpinc.mobile.soma.cells.delegate.SomaXpTextViewDelegate.IsEnabledMessage = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L61
            if (r8 == 0) goto L6e
            int r7 = r8.length()
            if (r7 != 0) goto L6f
            goto L6e
        L61:
            r6 = 0
            r6.hashCode()
            throw r6
        L66:
            if (r8 == 0) goto L6e
            int r7 = r8.length()
            if (r7 != 0) goto L6f
        L6e:
            r3 = r2
        L6f:
            if (r3 == 0) goto L72
            goto L74
        L72:
            r2 = 8
        L74:
            r6.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.delegate.SomaXpTextViewDelegate.ColorUtils(android.view.View, kotlin.reflect.KProperty, java.lang.String):void");
    }

    private String ColorUtils(View p0, KProperty<?> p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.IsEnabledMessageCompanion;
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
