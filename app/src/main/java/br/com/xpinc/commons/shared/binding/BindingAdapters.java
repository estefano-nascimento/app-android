package br.com.xpinc.commons.shared.binding;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.databinding.BindingAdapter;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.shared.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.AdkSettings;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ+\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00182\b\u0010\u0007\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\f\u0010\u001aJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u000b\u0010\u001cJ!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u0010\u0010\u001cJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\t\u0010\u001dJ!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\t\u0010\u001cJ\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u001eJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u000b\u0010 J!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u000b\u0010!J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u0016\u0010\u001cJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00122\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\"H\u0007¢\u0006\u0004\b\t\u0010#J!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u000b\u0010$J!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\f\u0010$J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00182\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u0016\u0010%"}, d2 = {"Lbr/com/xpinc/commons/shared/binding/BindingAdapters;", "", "<init>", "()V", "Landroid/view/View;", "p0", "", "p1", "", "IsEnabledMessage", "(Landroid/view/View;Z)V", "ColorUtils", "FlutterError", "Landroid/widget/ImageView;", "Landroid/graphics/drawable/Drawable;", "p2", "IsEnabledMessageCompanion", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;Ljava/lang/Boolean;)V", "Landroidx/recyclerview/widget/RecyclerView;", "(Landroidx/recyclerview/widget/RecyclerView;Z)V", "Landroid/widget/ProgressBar;", "", "ColorUtilsCompanion", "(Landroid/widget/ProgressBar;I)V", "Landroid/widget/TextView;", "", "(Landroid/widget/TextView;Ljava/lang/Double;)V", "", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "(Landroid/widget/ImageView;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "(Landroid/widget/TextView;Z)V", "Landroid/widget/ViewFlipper;", "(Landroid/widget/ViewFlipper;Ljava/lang/Integer;)V", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/graphics/drawable/Drawable;)V", "Landroidx/lifecycle/MutableLiveData;", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/MutableLiveData;)V", "(Landroid/view/View;Ljava/lang/String;)V", "(Landroid/widget/TextView;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final BindingAdapters INSTANCE = new BindingAdapters();
    private static int IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i5);
        int i9 = ~(i3 | i5);
        int i10 = ~i3;
        int i11 = ~i5;
        int i12 = i8 | i9 | (~(i10 | i11 | i2));
        int i13 = i8 | (~(i7 | i3)) | i9;
        int i14 = (~(i5 | i2)) | (~(i10 | i5)) | (~(i7 | i11 | i3));
        int i15 = i2 + i3 + i6 + (1880080305 * i4) + (458392769 * i);
        int i16 = i15 * i15;
        int i17 = ((766573918 * i2) - Integer.MIN_VALUE) + (1582236324 * i3) + (i12 * (-407831203)) + (815662406 * i13) + ((-407831203) * i14) + (1174405120 * i6) + (1711276032 * i4) + ((-973078528) * i) + (68288512 * i16);
        int i18 = ((i2 * 319678698) - 2002258816) + (i3 * 319678284) + (i12 * 207) + (i13 * (-414)) + (i14 * 207) + (i6 * 319678491) + (i4 * (-161570901)) + (i * (-1160779685)) + (i16 * (-1109000192));
        int i19 = i17 + (i18 * i18 * (-1432485888));
        if (i19 != 1) {
            return i19 != 2 ? i19 != 3 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
        }
        int i20 = 0;
        View view = (View) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i21 = 2 % 2;
        int i22 = ColorUtils + 37;
        ColorUtilsCompanion = i22 % 128;
        int i23 = i22 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        if (!zBooleanValue) {
            int i24 = ColorUtils + 67;
            ColorUtilsCompanion = i24 % 128;
            int i25 = i24 % 2;
            i20 = 8;
        }
        view.setVisibility(i20);
        return null;
    }

    private BindingAdapters() {
    }

    @BindingAdapter({"hidden"})
    @JvmStatic
    public static final void ColorUtils(View p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 4;
        if (p1) {
            int i4 = ColorUtilsCompanion + 81;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = ColorUtils + 63;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 3 / 4;
            }
            i3 = 0;
        }
        p0.setVisibility(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @androidx.databinding.BindingAdapter({"gone"})
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(android.view.View r4, boolean r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtilsCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            r1 = 83
            int r1 = r1 / r2
            if (r5 == 0) goto L22
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            if (r5 == 0) goto L22
        L1f:
            r2 = 8
            goto L2b
        L22:
            int r5 = br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtilsCompanion
            int r5 = r5 + 119
            int r1 = r5 % 128
            br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils = r1
            int r5 = r5 % r0
        L2b:
            r4.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.shared.binding.BindingAdapters.FlutterError(android.view.View, boolean):void");
    }

    @BindingAdapter(requireAll = false, value = {"imageDrawable", "startImageAnimation"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(ImageView p0, Drawable p1, Boolean p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int i3 = 59 / 0;
            if (p1 == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null) {
                return;
            }
        }
        p0.setImageDrawable(p1);
        if (p1 instanceof AnimatedVectorDrawable) {
            int i4 = ColorUtils + 37;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.areEqual(p2, Boolean.TRUE);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!Intrinsics.areEqual(p2, Boolean.TRUE)) {
                ((AnimatedVectorDrawable) p1).reset();
                return;
            }
            ((AnimatedVectorDrawable) p1).start();
            int i5 = ColorUtilsCompanion + 89;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        r4.removeItemDecorationAt(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
    
        if (r5 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (r5 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r4.addItemDecoration(new androidx.recyclerview.widget.DividerItemDecoration(r4.getContext(), 1), 0);
        r4 = br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils + 87;
        br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtilsCompanion = r4 % 128;
        r4 = r4 % 2;
     */
    @androidx.databinding.BindingAdapter({"dividerVisible"})
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessage(androidx.recyclerview.widget.RecyclerView r4, boolean r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtilsCompanion
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r1 = 74
            int r1 = r1 / r3
            if (r5 == 0) goto L38
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            if (r5 == 0) goto L38
        L1f:
            android.content.Context r5 = r4.getContext()
            androidx.recyclerview.widget.DividerItemDecoration r1 = new androidx.recyclerview.widget.DividerItemDecoration
            r2 = 1
            r1.<init>(r5, r2)
            androidx.recyclerview.widget.RecyclerView$ItemDecoration r1 = (androidx.recyclerview.widget.RecyclerView.ItemDecoration) r1
            r4.addItemDecoration(r1, r3)
            int r4 = br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils
            int r4 = r4 + 87
            int r5 = r4 % 128
            br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtilsCompanion = r5
            int r4 = r4 % r0
            return
        L38:
            r4.removeItemDecorationAt(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.shared.binding.BindingAdapters.IsEnabledMessage(androidx.recyclerview.widget.RecyclerView, boolean):void");
    }

    private static final void ColorUtils(ProgressBar progressBar, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(progressBar, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "");
        progressBar.setProgress(((Integer) animatedValue).intValue());
        int i4 = ColorUtils + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
    }

    @BindingAdapter({"progressAnimationValue"})
    @JvmStatic
    public static final void ColorUtilsCompanion(final ProgressBar p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(p0.getProgress(), p1);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xpinc.commons.shared.binding.BindingAdapters$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 720887244, new Object[]{p0, valueAnimator}, -720887242, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                int i5 = FlutterError + 23;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.start();
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    @BindingAdapter({"textToPercentageFormat"})
    @JvmStatic
    public static final void FlutterError(TextView p0, Double p1) {
        String strIsEnabledMessage;
        String string;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == null || (strIsEnabledMessage = KotlinExtensionsKt.IsEnabledMessage(p1)) == null) {
            strIsEnabledMessage = AdkSettings.PLATFORM_TYPE_MOBILE;
            int i3 = ColorUtilsCompanion + 105;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        p0.setText(strIsEnabledMessage);
        if ((p1 != null ? p1.doubleValue() : 0.0d) >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            string = p0.getContext().getString(R.string.FlutterError);
            int i5 = ColorUtilsCompanion + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            string = p0.getContext().getString(R.string.ColorUtils);
        }
        Intrinsics.checkNotNull(string);
        String string2 = p0.getContext().getString(R.string.IsEnabledMessage);
        CharSequence text = p0.getText();
        StringBuilder sb = new StringBuilder();
        sb.append(string2);
        sb.append(" ");
        sb.append((Object) text);
        sb.append(" ");
        sb.append(string);
        p0.setContentDescription(sb.toString());
    }

    @BindingAdapter({"imageName"})
    @JvmStatic
    public static final void ColorUtils(ImageView p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.setImageResource(p0.getResources().getIdentifier(p1, "drawable", p0.getContext().getPackageName()));
        int i4 = ColorUtils + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
    }

    @BindingAdapter({"imageUrl"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(ImageView p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object[] objArr = {p1};
        if (((Boolean) KotlinExtensionsKt.ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue()) {
            Picasso.IsEnabledMessage().ColorUtils(p1).IsEnabledMessage(p0, new Callback() { // from class: br.com.xpinc.commons.shared.binding.BindingAdapters$setImageUrl$1
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // com.squareup.picasso.Callback
                public final void IsEnabledMessage(Exception p02) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage;
                    int i6 = i5 + 69;
                    FlutterError = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 1 / 0;
                    }
                    int i8 = i5 + 27;
                    FlutterError = i8 % 128;
                    int i9 = i8 % 2;
                }

                @Override // com.squareup.picasso.Callback
                public final void ColorUtilsCompanion() {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 77;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            return;
        }
        p0.setImageDrawable(null);
        int i4 = ColorUtils + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter(requireAll = true, value = {"imagePath", "placeholder"})
    @JvmStatic
    public static final void IsEnabledMessage(ImageView p0, String p1, Drawable p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Picasso.IsEnabledMessage().ColorUtils(p1).FlutterError(p2).ColorUtilsCompanion(p2).IsEnabledMessage(p0, null);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Picasso.IsEnabledMessage().ColorUtils(p1).FlutterError(p2).ColorUtilsCompanion(p2).IsEnabledMessage(p0, null);
        int i3 = ColorUtilsCompanion + 39;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ImageView imageView = (ImageView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(imageView, "");
        Object[] objArr2 = {str};
        if (!((Boolean) KotlinExtensionsKt.ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, objArr2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue()) {
            imageView.setImageDrawable(null);
            int i4 = ColorUtils + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }
        RequestCreator requestCreatorColorUtils = Picasso.IsEnabledMessage().ColorUtils(str);
        requestCreatorColorUtils.ColorUtilsCompanion = true;
        requestCreatorColorUtils.IsEnabledMessage(imageView, new Callback() { // from class: br.com.xpinc.commons.shared.binding.BindingAdapters$setImageUrlResize$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // com.squareup.picasso.Callback
            public final void IsEnabledMessage(Exception p0) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage;
                int i8 = i7 + 117;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                int i10 = i7 + 83;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
            }

            @Override // com.squareup.picasso.Callback
            public final void ColorUtilsCompanion() {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i6 = ColorUtilsCompanion + 5;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    @BindingAdapter({"textColor"})
    @JvmStatic
    public static final void ColorUtilsCompanion(TextView p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!p1) {
            Context context = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            p0.setTextColor(ContextExtensionKt.ColorUtils(context, R.color.FlutterError));
        } else {
            Context context2 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            p0.setTextColor(ContextExtensionKt.ColorUtils(context2, R.color.IsEnabledMessage));
            int i4 = ColorUtilsCompanion + 93;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @BindingAdapter({"viewFlipperPosition"})
    @JvmStatic
    public static final void ColorUtils(ViewFlipper p0, Integer p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            int i3 = ColorUtils + 23;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                p0.setDisplayedChild(p1.intValue());
            } else {
                p0.setDisplayedChild(p1.intValue());
                int i4 = 99 / 0;
            }
        }
    }

    @BindingAdapter({"recyclerDivider"})
    @JvmStatic
    public static final void ColorUtils(RecyclerView p0, Drawable p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(p0.getContext(), 1);
            if (p1 == null) {
                throw new IllegalArgumentException("Drawable cannot be null.");
            }
            int i2 = ColorUtils + 61;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                dividerItemDecoration.IsEnabledMessageCompanion = p1;
                obj.hashCode();
                throw null;
            }
            dividerItemDecoration.IsEnabledMessageCompanion = p1;
            int i3 = ColorUtilsCompanion + 65;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                Drawable drawable = dividerItemDecoration.IsEnabledMessageCompanion;
                Intrinsics.checkNotNull(drawable);
                Context context = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                DrawableCompat.ColorUtils(drawable, ViewExtensionsKt.FlutterError(context, R.attr.ColorUtilsCompanion));
                p0.addItemDecoration(dividerItemDecoration);
                return;
            }
            Drawable drawable2 = dividerItemDecoration.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(drawable2);
            Context context2 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            DrawableCompat.ColorUtils(drawable2, ViewExtensionsKt.FlutterError(context2, R.attr.ColorUtilsCompanion));
            p0.addItemDecoration(dividerItemDecoration);
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r2 = 1
            r8 = r8[r2]
            java.lang.String r8 = (java.lang.String) r8
            r3 = 2
            int r4 = r3 % r3
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            r5 = 0
            if (r8 == 0) goto L78
            int r6 = br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils
            int r6 = r6 + 53
            int r7 = r6 % 128
            br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtilsCompanion = r7
            int r6 = r6 % r3
            if (r6 == 0) goto L2a
            r2 = r8
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            if (r2 != 0) goto L3e
            goto L34
        L2a:
            r6 = r8
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            boolean r6 = kotlin.text.StringsKt.isBlank(r6)
            if (r6 == r2) goto L34
            goto L3e
        L34:
            int r8 = br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtilsCompanion
            int r8 = r8 + 23
            int r2 = r8 % 128
            br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils = r2
            int r8 = r8 % r3
            r8 = r5
        L3e:
            if (r8 == 0) goto L78
            int r2 = br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtilsCompanion
            int r2 = r2 + 89
            int r6 = r2 % 128
            br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils = r6
            int r2 = r2 % r3
            android.content.Context r2 = r1.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            android.content.Context r4 = r1.getContext()
            android.content.res.Resources r4 = r4.getResources()
            android.content.Context r6 = r1.getContext()
            java.lang.String r6 = r6.getPackageName()
            java.lang.String r7 = "drawable"
            int r8 = r4.getIdentifier(r8, r7, r6)
            android.graphics.drawable.Drawable r8 = br.com.xpinc.stock.commons.extensions.ContextExtensionKt.FlutterError(r2, r8)
            if (r8 == 0) goto L75
            r1.setVisibility(r0)
            r1.setImageDrawable(r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            goto L76
        L75:
            r8 = r5
        L76:
            if (r8 != 0) goto L8a
        L78:
            r8 = 8
            r1.setVisibility(r8)
            int r8 = br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtilsCompanion
            int r8 = r8 + 19
            int r0 = r8 % 128
            br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils = r0
            int r8 = r8 % r3
            if (r8 != 0) goto L8a
            r8 = 4
            int r8 = r8 / r8
        L8a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.shared.binding.BindingAdapters.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    @BindingAdapter({"scrollStateChange"})
    @JvmStatic
    public static final void IsEnabledMessage(RecyclerView p0, final MutableLiveData<Integer> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: br.com.xpinc.commons.shared.binding.BindingAdapters$setRecyclerScrollStateChange$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView p02, int p12) {
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                super.onScrollStateChanged(p02, p12);
                MutableLiveData<Integer> mutableLiveData = p1;
                if (mutableLiveData != null) {
                    int i3 = ColorUtilsCompanion + 13;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    mutableLiveData.setValue(Integer.valueOf(p12));
                    if (i4 == 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    int i5 = IsEnabledMessageCompanion + 109;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            }
        });
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    @BindingAdapter({TtmlNode.ATTR_TTS_BACKGROUND_COLOR})
    @JvmStatic
    public static final void ColorUtils(View p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        String str = p1;
        if (str != null && !StringsKt.isBlank(str)) {
            int i3 = ColorUtils + 91;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            p0.setBackgroundColor(Color.parseColor(p1));
        }
        int i5 = ColorUtils + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 72 / 0;
        }
    }

    @BindingAdapter({"backgroundTint"})
    @JvmStatic
    public static final void FlutterError(View p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = p1;
        if (str != null) {
            int i4 = ColorUtilsCompanion + 43;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                boolean zIsBlank = StringsKt.isBlank(str);
                int i5 = 86 / 0;
                if (zIsBlank) {
                    return;
                }
            } else if (StringsKt.isBlank(str)) {
                return;
            }
            p0.getBackground().setColorFilter(Color.parseColor(p1), PorterDuff.Mode.SRC_ATOP);
        }
    }

    @BindingAdapter({"textColor"})
    @JvmStatic
    public static final void ColorUtilsCompanion(TextView p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = p1;
        if (str != null) {
            int i2 = ColorUtilsCompanion + 119;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                StringsKt.isBlank(str);
                throw null;
            }
            if (!StringsKt.isBlank(str)) {
                p0.setTextColor(Color.parseColor(p1));
            }
        }
        int i3 = ColorUtils + 37;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtils(EditText editText, MutableLiveData mutableLiveData) {
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(editText, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        editText.getRootView().getWindowVisibleDisplayFrame(new Rect());
        if (r7 - r1.bottom > ((double) editText.getRootView().getHeight()) * 0.15d) {
            int i2 = ColorUtils;
            int i3 = i2 + 19;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 89;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            z = true;
        } else {
            int i7 = ColorUtils + 73;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            z = false;
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ProgressBar progressBar = (ProgressBar) objArr[0];
        ValueAnimator valueAnimator = (ValueAnimator) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(progressBar, valueAnimator);
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"visible"})
    @JvmStatic
    public static final void IsEnabledMessage(View p0, boolean p1) {
        FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1058059904, new Object[]{p0, Boolean.valueOf(p1)}, 1058059905, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    @BindingAdapter({"imageUrlResize"})
    @JvmStatic
    public static final void IsEnabledMessage(ImageView p0, String p1) {
        FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -735238863, new Object[]{p0, p1}, 735238866, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    @BindingAdapter({"iconByName"})
    @JvmStatic
    public static final void ColorUtilsCompanion(ImageView p0, String p1) {
        FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -74378619, new Object[]{p0, p1}, 74378619, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    static {
        int i = FlutterError + 37;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(EditText editText, MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(editText, mutableLiveData);
        int i4 = ColorUtils + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
    }
}
