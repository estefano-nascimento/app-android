package br.com.xpinc.mobile.soma.cells.delegate;

import android.view.View;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ&\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00022\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/delegate/SomaXpImageViewDelegate;", "Lkotlin/properties/ReadWriteProperty;", "Landroid/view/View;", "", "Landroid/widget/ImageView;", "p0", "Lkotlin/Function0;", "", "p1", "<init>", "(Landroid/widget/ImageView;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/reflect/KProperty;", "IsEnabledMessage", "(Landroid/view/View;Lkotlin/reflect/KProperty;)Ljava/lang/Integer;", "p2", "", "IsEnabledMessageCompanion", "(Landroid/view/View;Lkotlin/reflect/KProperty;Ljava/lang/Integer;)V", "FlutterError", "Landroid/widget/ImageView;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;", "ColorUtils", "Ljava/lang/Integer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpImageViewDelegate implements ReadWriteProperty<View, Integer> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Integer IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ImageView ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<Boolean> ColorUtils;

    private SomaXpImageViewDelegate(ImageView imageView, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(imageView, "");
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpImageViewDelegate(ImageView imageView, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 113;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 23;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            function0 = null;
        }
        this(imageView, function0);
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessage = IsEnabledMessage((View) obj, kProperty);
        int i4 = IsEnabledMessage + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return numIsEnabledMessage;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final /* synthetic */ void setValue(View view, KProperty kProperty, Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(view, kProperty, num);
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0053 A[PHI: r6 r7
      0x0053: PHI (r6v11 kotlin.jvm.functions.Function0<java.lang.Boolean>) = (r6v10 kotlin.jvm.functions.Function0<java.lang.Boolean>), (r6v20 kotlin.jvm.functions.Function0<java.lang.Boolean>) binds: [B:10:0x0051, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r7v4 android.widget.ImageView) = (r7v3 android.widget.ImageView), (r7v9 android.widget.ImageView) binds: [B:10:0x0051, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005e A[PHI: r7
      0x005e: PHI (r7v6 android.widget.ImageView) = (r7v3 android.widget.ImageView), (r7v9 android.widget.ImageView) binds: [B:10:0x0051, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(android.view.View r5, kotlin.reflect.KProperty<?> r6, java.lang.Integer r7) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            r4.IsEnabledMessageCompanion = r7
            r5 = 8
            if (r7 == 0) goto L6e
            int r6 = br.com.xpinc.mobile.soma.cells.delegate.SomaXpImageViewDelegate.ColorUtils
            r1 = 1
            int r6 = r6 + r1
            int r2 = r6 % 128
            br.com.xpinc.mobile.soma.cells.delegate.SomaXpImageViewDelegate.IsEnabledMessage = r2
            int r6 = r6 % r0
            r2 = 0
            if (r6 != 0) goto L3a
            java.lang.Number r7 = (java.lang.Number) r7
            int r6 = r7.intValue()
            android.widget.ImageView r7 = r4.ColorUtilsCompanion
            android.content.Context r3 = r7.getContext()
            android.graphics.drawable.Drawable r6 = androidx.core.content.ContextCompat.getDrawable(r3, r6)
            r7.setImageDrawable(r6)
            android.view.View r7 = (android.view.View) r7
            kotlin.jvm.functions.Function0<java.lang.Boolean> r6 = r4.ColorUtils
            r3 = 64
            int r3 = r3 / r2
            if (r6 == 0) goto L5e
            goto L53
        L3a:
            java.lang.Number r7 = (java.lang.Number) r7
            int r6 = r7.intValue()
            android.widget.ImageView r7 = r4.ColorUtilsCompanion
            android.content.Context r3 = r7.getContext()
            android.graphics.drawable.Drawable r6 = androidx.core.content.ContextCompat.getDrawable(r3, r6)
            r7.setImageDrawable(r6)
            android.view.View r7 = (android.view.View) r7
            kotlin.jvm.functions.Function0<java.lang.Boolean> r6 = r4.ColorUtils
            if (r6 == 0) goto L5e
        L53:
            java.lang.Object r6 = r6.invoke()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            goto L5f
        L5e:
            r6 = r1
        L5f:
            if (r6 == 0) goto L6a
            int r5 = br.com.xpinc.mobile.soma.cells.delegate.SomaXpImageViewDelegate.IsEnabledMessage
            int r5 = r5 + r1
            int r6 = r5 % 128
            br.com.xpinc.mobile.soma.cells.delegate.SomaXpImageViewDelegate.ColorUtils = r6
            int r5 = r5 % r0
            r5 = r2
        L6a:
            r7.setVisibility(r5)
            return
        L6e:
            r6 = r4
            br.com.xpinc.mobile.soma.cells.delegate.SomaXpImageViewDelegate r6 = (br.com.xpinc.mobile.soma.cells.delegate.SomaXpImageViewDelegate) r6
            android.widget.ImageView r6 = r4.ColorUtilsCompanion
            android.view.View r6 = (android.view.View) r6
            r6.setVisibility(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.delegate.SomaXpImageViewDelegate.IsEnabledMessageCompanion(android.view.View, kotlin.reflect.KProperty, java.lang.Integer):void");
    }

    private Integer IsEnabledMessage(View p0, KProperty<?> p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Integer num = this.IsEnabledMessageCompanion;
        int i4 = IsEnabledMessage + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }
}
