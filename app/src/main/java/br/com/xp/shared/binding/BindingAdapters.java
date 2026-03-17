package br.com.xp.shared.binding;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Html;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.databinding.BindingAdapter;
import androidx.view.MutableLiveData;
import br.com.xp.carteira.CustomApplication$$ExternalSyntheticApiModelOutline0;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.credit.servicecore.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\t\u0010\fJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\t\u0010\u0017J!\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u0017J!\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u0018\u0010\u001dJ!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0013\u0010\u0017J!\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u001eJ!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\t\u0010\u001eJ!\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u001fJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0013\u0010\u001f"}, d2 = {"Lbr/com/xp/shared/binding/BindingAdapters;", "", "<init>", "()V", "Landroid/view/View;", "p0", "", "p1", "", "ColorUtilsCompanion", "(Landroid/view/View;J)V", "", "(Landroid/view/View;Z)V", "Landroid/widget/ViewFlipper;", "", "ColorUtils", "(Landroid/widget/ViewFlipper;Ljava/lang/Integer;)V", "Landroid/widget/TextView;", "", "IsEnabledMessageCompanion", "(Landroid/widget/TextView;Ljava/lang/Double;)V", "Landroid/widget/ImageView;", "", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "FlutterError", "(Landroid/widget/TextView;Ljava/lang/Integer;)V", "IsEnabledMessage", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/graphics/drawable/Drawable;", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/graphics/drawable/Drawable;)V", "(Landroid/view/View;Ljava/lang/String;)V", "(Landroid/widget/TextView;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    public static final BindingAdapters INSTANCE = new BindingAdapters();
    private static int IsEnabledMessage = 1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = (~((~i5) | i)) | (~(i5 | i6));
        int i8 = ~i;
        int i9 = (~(i8 | i6)) | i5;
        int i10 = (~(i6 | i)) | (~(i8 | (~i6))) | i5;
        int i11 = i + i5 + i4 + ((-737137436) * i3) + ((-1840598144) * i2);
        int i12 = i11 * i11;
        int i13 = (((-699670985) * i) - 818937856) + (24099949 * i5) + (723770934 * i7) + ((-1447541868) * i9) + ((-723770934) * i10) + ((-1423441920) * i4) + (1335885824 * i3) + ((-1946157056) * i2) + ((-1593638912) * i12);
        int i14 = (i * 1252406331) + 1981669868 + (i5 * 1252405337) + (i7 * (-994)) + (i9 * 1988) + (i10 * 994) + (i4 * 1252407325) + (i3 * (-1820396076)) + (i2 * 1320834432) + (i12 * (-447283200));
        int i15 = i13 + (i14 * i14 * 1511325696);
        return i15 != 1 ? i15 != 2 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    private BindingAdapters() {
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @androidx.databinding.BindingAdapter({"visibleDynamic"})
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtilsCompanion(android.view.View r3, long r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.binding.BindingAdapters.IsEnabledMessage
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xp.shared.binding.BindingAdapters.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 1
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 > 0) goto L26
            goto L23
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 0
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 > 0) goto L26
        L23:
            r4 = 8
            goto L30
        L26:
            int r4 = br.com.xp.shared.binding.BindingAdapters.IsEnabledMessage
            int r4 = r4 + 83
            int r5 = r4 % 128
            br.com.xp.shared.binding.BindingAdapters.FlutterError = r5
            int r4 = r4 % r0
            r4 = 0
        L30:
            r3.setVisibility(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.binding.BindingAdapters.ColorUtilsCompanion(android.view.View, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @androidx.databinding.BindingAdapter({"gone"})
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtilsCompanion(android.view.View r4, boolean r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.binding.BindingAdapters.IsEnabledMessage
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xp.shared.binding.BindingAdapters.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            r1 = 14
            int r1 = r1 / r2
            r5 = r5 ^ 1
            if (r5 == 0) goto L21
            goto L31
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            if (r5 == 0) goto L31
        L21:
            int r5 = br.com.xp.shared.binding.BindingAdapters.FlutterError
            int r5 = r5 + 43
            int r1 = r5 % 128
            br.com.xp.shared.binding.BindingAdapters.IsEnabledMessage = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L2f
            r5 = 4
            int r5 = r5 % 3
        L2f:
            r2 = 8
        L31:
            r4.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.binding.BindingAdapters.ColorUtilsCompanion(android.view.View, boolean):void");
    }

    @BindingAdapter({"displayedBindChild"})
    @JvmStatic
    public static final void ColorUtils(ViewFlipper p0, Integer p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            int i2 = IsEnabledMessage + 99;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                p0.setDisplayedChild(p1.intValue());
                int i3 = 72 / 0;
            } else {
                p0.setDisplayedChild(p1.intValue());
            }
        }
        int i4 = IsEnabledMessage + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
    }

    @BindingAdapter({"textToMoneyFormat"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(TextView p0, Double p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strColorUtilsCompanion = null;
        if (p1 != null) {
            int i4 = FlutterError + 57;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                KotlinExtensionsKt.ColorUtilsCompanion(p1);
                throw null;
            }
            strColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(p1);
        }
        p0.setText(strColorUtilsCompanion);
    }

    private static final void FlutterError(ProgressBar progressBar, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(progressBar, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "");
        progressBar.setProgress(((Integer) animatedValue).intValue());
        int i4 = IsEnabledMessage + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"imageName"})
    @JvmStatic
    public static final void ColorUtilsCompanion(ImageView p0, String p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setImageResource(p0.getResources().getIdentifier(p1, "drawable", p0.getContext().getPackageName()));
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setImageResource(p0.getResources().getIdentifier(p1, "drawable", p0.getContext().getPackageName()));
            throw null;
        }
    }

    @BindingAdapter({"riskValue"})
    @JvmStatic
    public static final void FlutterError(TextView p0, Integer p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setText(KotlinExtensionsKt.ColorUtils(p1));
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.setText(KotlinExtensionsKt.ColorUtils(p1));
        int i3 = FlutterError + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @BindingAdapter({"imageUrl"})
    @JvmStatic
    public static final void IsEnabledMessage(ImageView p0, String p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (KotlinExtensionsKt.ColorUtilsCompanion(p1)) {
            Picasso.IsEnabledMessage().ColorUtils(p1).IsEnabledMessage(p0, new Callback() { // from class: br.com.xp.shared.binding.BindingAdapters$setImageUrl$1
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // com.squareup.picasso.Callback
                public final void IsEnabledMessage(Exception p02) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 85;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        throw null;
                    }
                }

                @Override // com.squareup.picasso.Callback
                public final void ColorUtilsCompanion() {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 35;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            return;
        }
        p0.setImageDrawable(null);
        int i4 = FlutterError + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @androidx.databinding.BindingAdapter({"recyclerDividerHorizontal"})
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(androidx.recyclerview.widget.RecyclerView r4, android.graphics.drawable.Drawable r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.binding.BindingAdapters.FlutterError
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xp.shared.binding.BindingAdapters.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            r1 = 30
            int r1 = r1 / r2
            if (r5 == 0) goto L34
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            if (r5 == 0) goto L34
        L1f:
            android.content.Context r1 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            br.com.xp.shared.util.DividerItemDecoration r3 = new br.com.xp.shared.util.DividerItemDecoration
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.<init>(r1, r2, r5)
            androidx.recyclerview.widget.RecyclerView$ItemDecoration r3 = (androidx.recyclerview.widget.RecyclerView.ItemDecoration) r3
            r4.addItemDecoration(r3)
        L34:
            int r4 = br.com.xp.shared.binding.BindingAdapters.FlutterError
            int r4 = r4 + 51
            int r5 = r4 % 128
            br.com.xp.shared.binding.BindingAdapters.IsEnabledMessage = r5
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.binding.BindingAdapters.FlutterError(androidx.recyclerview.widget.RecyclerView, android.graphics.drawable.Drawable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    @androidx.databinding.BindingAdapter({"iconByName"})
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessageCompanion(android.widget.ImageView r6, java.lang.String r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            if (r7 == 0) goto L5e
            int r2 = br.com.xp.shared.binding.BindingAdapters.IsEnabledMessage
            int r2 = r2 + 13
            int r3 = r2 % 128
            br.com.xp.shared.binding.BindingAdapters.FlutterError = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L22
            r2 = r7
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            r2 = r2 ^ 1
            if (r2 != 0) goto L2e
            goto L2d
        L22:
            r2 = r7
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            r2 = r2 ^ 1
            if (r2 != 0) goto L2e
        L2d:
            r7 = r3
        L2e:
            if (r7 == 0) goto L5e
            android.content.Context r2 = r6.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            android.content.Context r1 = r6.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.content.Context r4 = r6.getContext()
            java.lang.String r4 = r4.getPackageName()
            java.lang.String r5 = "drawable"
            int r7 = r1.getIdentifier(r7, r5, r4)
            android.graphics.drawable.Drawable r7 = br.com.xp.shared.extensions.ContextExtensionKt.IsEnabledMessageCompanion(r2, r7)
            if (r7 == 0) goto L5c
            r1 = 0
            r6.setVisibility(r1)
            r6.setImageDrawable(r7)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        L5c:
            if (r3 != 0) goto L6c
        L5e:
            r7 = 8
            r6.setVisibility(r7)
            int r6 = br.com.xp.shared.binding.BindingAdapters.IsEnabledMessage
            int r6 = r6 + 111
            int r7 = r6 % 128
            br.com.xp.shared.binding.BindingAdapters.FlutterError = r7
            int r6 = r6 % r0
        L6c:
            int r6 = br.com.xp.shared.binding.BindingAdapters.IsEnabledMessage
            int r6 = r6 + 123
            int r7 = r6 % 128
            br.com.xp.shared.binding.BindingAdapters.FlutterError = r7
            int r6 = r6 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.binding.BindingAdapters.IsEnabledMessageCompanion(android.widget.ImageView, java.lang.String):void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        View view = (View) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        String str2 = str;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            view.setBackgroundColor(Color.parseColor(str));
        }
        int i3 = FlutterError + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @BindingAdapter({"backgroundTint"})
    @JvmStatic
    public static final void ColorUtilsCompanion(View p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = p1;
        if (str != null && !StringsKt.isBlank(str)) {
            int i2 = FlutterError + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Drawable background = p0.getBackground();
            int color = Color.parseColor(p1);
            if (i3 == 0) {
                background.setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            background.setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
            int i4 = FlutterError + 35;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = IsEnabledMessage + 123;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    @BindingAdapter({"textColor"})
    @JvmStatic
    public static final void FlutterError(TextView p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = p1;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        int i4 = IsEnabledMessage + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        p0.setTextColor(Color.parseColor(p1));
        if (i5 != 0) {
            int i6 = 57 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TextView textView = (TextView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(textView, "");
        Intrinsics.checkNotNullParameter(str, "");
        Object obj = null;
        if (Build.VERSION.SDK_INT < 24) {
            textView.setText(Html.fromHtml(str));
            return null;
        }
        textView.setText(CustomApplication$$ExternalSyntheticApiModelOutline0.m(str, 63));
        int i4 = FlutterError + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        EditText editText = (EditText) objArr[0];
        boolean z = true;
        MutableLiveData mutableLiveData = (MutableLiveData) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(editText, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        editText.getRootView().getWindowVisibleDisplayFrame(new Rect());
        if (r1 - r4.bottom <= ((double) editText.getRootView().getHeight()) * 0.15d) {
            int i2 = IsEnabledMessage + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            z = false;
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
        int i4 = FlutterError + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return null;
    }

    @BindingAdapter({"textHtml"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(TextView p0, String p1) {
        int iIsEnabledMessage = R.raw.IsEnabledMessage();
        IsEnabledMessageCompanion(-1428731257, R.raw.IsEnabledMessage(), new Object[]{p0, p1}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1428731257, iIsEnabledMessage);
    }

    @BindingAdapter({TtmlNode.ATTR_TTS_BACKGROUND_COLOR})
    @JvmStatic
    public static final void IsEnabledMessage(View p0, String p1) {
        int iIsEnabledMessage = R.raw.IsEnabledMessage();
        IsEnabledMessageCompanion(1905144204, R.raw.IsEnabledMessage(), new Object[]{p0, p1}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -1905144202, iIsEnabledMessage);
    }

    private static final void IsEnabledMessageCompanion(EditText editText, MutableLiveData mutableLiveData) {
        int iIsEnabledMessage = R.raw.IsEnabledMessage();
        IsEnabledMessageCompanion(557310082, R.raw.IsEnabledMessage(), new Object[]{editText, mutableLiveData}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -557310081, iIsEnabledMessage);
    }

    static {
        int i = ColorUtils + 15;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$aVbQ4kXUyrI7kK2BL7LtSrb7_9I(EditText editText, MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = R.raw.IsEnabledMessage();
            IsEnabledMessageCompanion(557310082, R.raw.IsEnabledMessage(), new Object[]{editText, mutableLiveData}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -557310081, iIsEnabledMessage);
        } else {
            int iIsEnabledMessage2 = R.raw.IsEnabledMessage();
            IsEnabledMessageCompanion(557310082, R.raw.IsEnabledMessage(), new Object[]{editText, mutableLiveData}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -557310081, iIsEnabledMessage2);
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$JnWnI7ugEPm_JcTxA_cySFrdkuU(ProgressBar progressBar, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(progressBar, valueAnimator);
        int i4 = IsEnabledMessage + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
