package br.com.xpinc.mobile.soma;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Transformation;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\u0007\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\b\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\t\u001a\u00020\n*\u00020\u000b\u001a\n\u0010\f\u001a\u00020\n*\u00020\u000b\u001a\n\u0010\r\u001a\u00020\n*\u00020\u000b\u001a\u0014\u0010\u000e\u001a\u00020\u0005*\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u0004\u001a\u0014\u0010\u0010\u001a\u00020\u0004*\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u0004\u001a\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u0004\u001a\u0012\u0010\u0013\u001a\u00020\u0014*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0004\u001a&\u0010\u0016\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0005\u001a\u001e\u0010\u001b\u001a\u00020\u001c*\u00020\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0004\u001a&\u0010\u001d\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0001\u001aV\u0010\u001e\u001a\u00020\n*\u00020\u001f2\u0006\u0010 \u001a\u00020\u00012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2%\b\u0002\u0010$\u001a\u001f\u0012\u0013\u0012\u00110&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\n\u0018\u00010%¢\u0006\u0002\u0010*\u001a\u001a\u0010+\u001a\u00020\n*\u00020\u00012\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u0001\u001a\n\u0010.\u001a\u00020\n*\u00020/\u001a\n\u00100\u001a\u00020\n*\u00020/¨\u00061"}, d2 = {"emptyString", "", "Landroid/content/Context;", "dp", "", "", "px", "sp", "toPercent", "visible", "", "Landroid/view/View;", "gone", "invisible", "dimen", "rs", "compatColor", "compatFont", "Landroid/graphics/Typeface;", "themeAttr", "Landroid/util/TypedValue;", "attrId", "getFloatThemeAttr", "attr", "attrs", "Landroid/util/AttributeSet;", "defaultValue", "getNewThemeContext", "Landroid/view/ContextThemeWrapper;", "getStringThemeAttr", "load", "Landroid/widget/ImageView;", "url", "placeholder", "transformation", "Lcom/squareup/picasso/Transformation;", "callback", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.SUCCESS, "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;Lcom/squareup/picasso/Transformation;Lkotlin/jvm/functions/Function1;)V", "copyToClipboard", Promotion.ACTION_VIEW, "successMessage", "strike", "Landroid/widget/TextView;", TtmlNode.BOLD, "xpcomponents_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ExtentionsKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = (~(i7 | i3)) | (~(i7 | i6)) | (~(i3 | i6));
        int i9 = (~(i5 | i6)) | i3;
        int i10 = (~(i6 | i5 | i3)) | (~(i7 | (~i3) | (~i6)));
        int i11 = i5 + i3 + i4 + (862446602 * i2) + (395103901 * i);
        int i12 = i11 * i11;
        int i13 = (((-1892237052) * i5) - 438566912) + ((-683246085) * i3) + (i8 * 402996989) + ((-805993978) * i9) + (402996989 * i10) + ((-1489240064) * i4) + ((-128450560) * i2) + ((-674496512) * i) + ((-1108934656) * i12);
        int i14 = (i5 * 1384179468) + 550727958 + (i3 * 1384180977) + (i8 * 503) + (i9 * (-1006)) + (i10 * 503) + (i4 * 1384179971) + (i2 * 1640285726) + (i * 120803543) + (i12 * 2025127936);
        int i15 = i13 + (i14 * i14 * (-275709952));
        if (i15 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i15 != 2) {
            return IsEnabledMessage(objArr);
        }
        Context context = (Context) objArr[0];
        AttributeSet attributeSet = (AttributeSet) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i16 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.theme});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, iIntValue);
        typedArrayObtainStyledAttributes.recycle();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
        int i17 = ColorUtilsCompanion + 33;
        ColorUtils = i17 % 128;
        int i18 = i17 % 2;
        return contextThemeWrapper;
    }

    public static final String FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullExpressionValue(context.getResources().getString(br.com.xpinc.mobile.soma.xpComponents.R.string.IsEnabledMessageCompanion), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        String string = context.getResources().getString(br.com.xpinc.mobile.soma.xpComponents.R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i3 = ColorUtilsCompanion + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public static final int IsEnabledMessageCompanion(float f) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iApplyDimension = (int) TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
        int i4 = ColorUtils + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iApplyDimension;
    }

    public static final float ColorUtils(float f) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        float fApplyDimension = TypedValue.applyDimension(0, f, Resources.getSystem().getDisplayMetrics());
        int i4 = ColorUtilsCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fApplyDimension;
    }

    public static final String IsEnabledMessage(String str) {
        String str2;
        String string;
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        double d = Double.parseDouble(str);
        if (d < 1.0d) {
            string = "<1%";
        } else {
            if (d % 1.0d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                int i4 = ColorUtilsCompanion + 65;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                str2 = "%.0f";
            } else {
                str2 = "%.1f";
                int i6 = ColorUtilsCompanion + 75;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            String str3 = String.format(str2, Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "");
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append("%");
            string = sb.toString();
        }
        int i8 = ColorUtils + 121;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        View view = (View) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(0);
        int i4 = ColorUtilsCompanion + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return null;
    }

    public static final void IsEnabledMessage(View view) {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            i = 45;
        } else {
            Intrinsics.checkNotNullParameter(view, "");
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final void IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(4);
        int i4 = ColorUtilsCompanion + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final float ColorUtilsCompanion(Context context, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        float dimension = context.getResources().getDimension(i);
        int i5 = ColorUtils + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return dimension;
    }

    public static final int FlutterError(Context context, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        int color = ContextCompat.getColor(context, i);
        int i5 = ColorUtils + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return color;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Context context = (Context) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Typeface typefaceColorUtils = ResourcesCompat.ColorUtils(context, iIntValue);
        int i4 = ColorUtils + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return typefaceColorUtils;
    }

    public static final TypedValue IsEnabledMessageCompanion(Context context, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        int i3 = ColorUtilsCompanion + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return typedValue;
    }

    public static final float IsEnabledMessageCompanion(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        float f;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            int[] iArr = new int[0];
            iArr[1] = 16843063;
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
            f = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        } else {
            Intrinsics.checkNotNullParameter(context, "");
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.progress});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
            f = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        }
        typedArrayObtainStyledAttributes.recycle();
        return f;
    }

    public static final String ColorUtilsCompanion(Context context, AttributeSet attributeSet, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.text});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        if (string == null) {
            return str;
        }
        int i4 = ColorUtilsCompanion + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public static /* synthetic */ void ColorUtils(ImageView imageView, String str, Transformation transformation, Function1 function1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(imageView, str, transformation, function1);
        int i4 = ColorUtilsCompanion + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static void FlutterError(ImageView imageView, String str, Transformation transformation, final Function1<? super Boolean, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(imageView, "");
            Intrinsics.checkNotNullParameter(str, "");
            Picasso.IsEnabledMessage().ColorUtils(str);
            throw null;
        }
        Intrinsics.checkNotNullParameter(imageView, "");
        Intrinsics.checkNotNullParameter(str, "");
        RequestCreator requestCreatorColorUtils = Picasso.IsEnabledMessage().ColorUtils(str);
        if (transformation != null) {
            requestCreatorColorUtils.ColorUtils.IsEnabledMessageCompanion(transformation);
        }
        requestCreatorColorUtils.IsEnabledMessage(imageView, new Callback() { // from class: br.com.xpinc.mobile.soma.ExtentionsKt$load$2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.squareup.picasso.Callback
            public final void ColorUtilsCompanion() {
                int i3 = 2 % 2;
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    int i4 = IsEnabledMessageCompanion + 41;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        function12.invoke(Boolean.TRUE);
                        int i5 = 6 / 0;
                    } else {
                        function12.invoke(Boolean.TRUE);
                    }
                }
                int i6 = IsEnabledMessageCompanion + 65;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }

            @Override // com.squareup.picasso.Callback
            public final void IsEnabledMessage(Exception p0) {
                int i3 = 2 % 2;
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    int i4 = ColorUtilsCompanion + 123;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    function12.invoke(Boolean.FALSE);
                    int i6 = ColorUtilsCompanion + 71;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            }
        });
        int i3 = ColorUtils + 11;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public static final void ColorUtils(String str, View view, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(str2, "");
        ClipboardManager clipboardManager = (ClipboardManager) view.getContext().getSystemService("clipboard");
        ClipData clipDataNewPlainText = ClipData.newPlainText(str2, str);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
            int i4 = ColorUtilsCompanion + 59;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        view.performHapticFeedback(1, 2);
    }

    public static final void IsEnabledMessageCompanion(TextView textView) {
        int paintFlags;
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(textView, "");
            paintFlags = textView.getPaintFlags() | 110;
        } else {
            Intrinsics.checkNotNullParameter(textView, "");
            paintFlags = textView.getPaintFlags() | 16;
        }
        textView.setPaintFlags(paintFlags);
    }

    public static final void ColorUtilsCompanion(View view) {
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{view}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
    }

    public static final ContextThemeWrapper ColorUtilsCompanion(Context context, AttributeSet attributeSet, int i) {
        Object[] objArr = {context, attributeSet, Integer.valueOf(i)};
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        return (ContextThemeWrapper) FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), objArr, DigestSignatureSpi.SHA512_256.ColorUtils(), -1501796914, DigestSignatureSpi.SHA512_256.ColorUtils(), 1501796916, iColorUtils);
    }

    public static final Typeface IsEnabledMessage(Context context, int i) {
        Object[] objArr = {context, Integer.valueOf(i)};
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        return (Typeface) FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), objArr, DigestSignatureSpi.SHA512_256.ColorUtils(), -1311098450, DigestSignatureSpi.SHA512_256.ColorUtils(), 1311098450, iColorUtils);
    }
}
