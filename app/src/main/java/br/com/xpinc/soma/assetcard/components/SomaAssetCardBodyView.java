package br.com.xpinc.soma.assetcard.components;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardBodyItemVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardBodyItemInfoVO;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetCardBodyItemViewBinding;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import io.grpc.SynchronizationContext;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\b\u0000\u0018\u0000 D2\u00020\u0001:\u0001DB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0011\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0011\u0010\u0015J\u001f\u0010\u000e\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u000e\u0010\u0015J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u000e\u0010\u0016J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\f\u0010\u0017J\u0019\u0010\f\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\f\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J'\u0010\u000e\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u000e\u0010\u001bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR*\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010#\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R*\u0010&\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R*\u0010)\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010 \"\u0004\b+\u0010\"R*\u0010,\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R*\u0010/\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001c\u001a\u0004\b0\u0010 \"\u0004\b1\u0010\"R*\u00102\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"RF\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000b\u0018\u0001052\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000b\u0018\u0001058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R6\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00140=2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140=8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardBodyView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "(Landroid/util/AttributeSet;)V", "ColorUtils", "()V", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardBodyItemViewBinding;", "FlutterError", "()Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardBodyItemViewBinding;", "Lcom/xpinc/soma/typography/SomaTextView;", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardBodyItemVO;", "(Lcom/xpinc/soma/typography/SomaTextView;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardBodyItemVO;)Lcom/xpinc/soma/typography/SomaTextView;", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardBodyItemVO;)I", "(Lcom/xpinc/soma/typography/SomaTextView;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardBodyItemVO;)V", "Landroid/graphics/drawable/Drawable;", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardBodyItemVO;)Landroid/graphics/drawable/Drawable;", "IsEnabledMessageCompanion", "(IILandroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "I", "value", "labelTextColorInt", "getLabelTextColorInt", "()I", "setLabelTextColorInt", "(I)V", "valueTextColorInt", "getValueTextColorInt", "setValueTextColorInt", "valueIconColor", "getValueIconColor", "setValueIconColor", "valueIconWidth", "getValueIconWidth", "setValueIconWidth", "valueIconHeight", "getValueIconHeight", "setValueIconHeight", "verticalMarginItem", "getVerticalMarginItem", "setVerticalMarginItem", "valueIconPadding", "getValueIconPadding", "setValueIconPadding", "Lkotlin/Function1;", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardBodyItemInfoVO;", "infoIconAction", "Lkotlin/jvm/functions/Function1;", "getInfoIconAction", "()Lkotlin/jvm/functions/Function1;", "setInfoIconAction", "(Lkotlin/jvm/functions/Function1;)V", "", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAssetCardBodyView extends LinearLayout {
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private final int ColorUtils;
    private final int ColorUtilsCompanion;
    private Function1<? super SomaAssetCardBodyItemInfoVO, Unit> infoIconAction;
    private List<SomaAssertCardBodyItemVO> items;
    private int labelTextColorInt;
    private int valueIconColor;
    private int valueIconHeight;
    private int valueIconPadding;
    private int valueIconWidth;
    private int valueTextColorInt;
    private int verticalMarginItem;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = i6 | i | i7;
        int i9 = ~i6;
        int i10 = (~i) | i7;
        int i11 = (~i10) | i9;
        int i12 = (~(i | i7 | i9)) | (~(i10 | i6));
        int i13 = i5 + i6 + i2 + (2053704882 * i4) + ((-167119771) * i3);
        int i14 = i13 * i13;
        int i15 = (((-385660469) * i5) - 1543503872) + (1501345335 * i6) + (1203980746 * i8) + (i11 * (-1203980746)) + ((-1203980746) * i12) + ((-1589641216) * i2) + (511705088 * i4) + ((-1639972864) * i3) + (1278279680 * i14);
        int i16 = ((i5 * (-1228230693)) - 288632672) + (i6 * (-1228230521)) + (i8 * (-86)) + (i11 * 86) + (i12 * 86) + (i2 * (-1228230607)) + (i4 * 927583762) + (i3 * (-1784727723)) + (i14 * 1163984896);
        return i15 + ((i16 * i16) * 992935936) != 1 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetCardBodyView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i;
        if ((i3 & 8) != 0) {
            i2 = R.style.IsEnabledMessageCompanion;
            int i7 = IsEnabledMessage + 57;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaAssetCardBodyView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = i;
        this.ColorUtilsCompanion = i2;
        this.items = CollectionsKt.emptyList();
        setOrientation(1);
        ColorUtilsCompanion(attributeSet);
    }

    public final void setLabelTextColorInt(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 117;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (this.labelTextColorInt != i) {
            int i6 = i4 + 61;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            this.labelTextColorInt = i;
            ColorUtils();
        }
    }

    public final void setValueTextColorInt(int i) {
        int i2 = 2 % 2;
        if (this.valueTextColorInt != i) {
            int i3 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            this.valueTextColorInt = i;
            ColorUtils();
            int i5 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    public final void setValueIconColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this.valueIconColor != i) {
            this.valueIconColor = i;
            ColorUtils();
        }
        int i5 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setValueIconWidth(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this.valueIconWidth != i) {
            this.valueIconWidth = i;
            ColorUtils();
            int i5 = IsEnabledMessageCompanion + 35;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    public final void setValueIconHeight(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 7;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.valueIconHeight != i) {
            int i5 = i4 + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            this.valueIconHeight = i;
            ColorUtils();
        }
        int i7 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    public final void setVerticalMarginItem(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this.verticalMarginItem != i) {
            this.verticalMarginItem = i;
            ColorUtils();
            int i5 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    public final void setValueIconPadding(int i) {
        int i2 = 2 % 2;
        if (this.valueIconPadding != i) {
            int i3 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            this.valueIconPadding = i;
            ColorUtils();
        }
        int i5 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setInfoIconAction(Function1<? super SomaAssetCardBodyItemInfoVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.infoIconAction = function1;
        ColorUtils();
        int i4 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
    }

    public final void setItems(List<SomaAssertCardBodyItemVO> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
        ColorUtils();
        int i4 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(SomaAssetCardBodyView somaAssetCardBodyView, SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaAssetCardBodyView, "");
        Intrinsics.checkNotNullParameter(somaAssetCardBodyItemInfoVO, "");
        Function1<? super SomaAssetCardBodyItemInfoVO, Unit> function1 = somaAssetCardBodyView.infoIconAction;
        if (function1 != null) {
            function1.invoke(somaAssetCardBodyItemInfoVO);
            int i4 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void ColorUtils() {
        int i;
        int i2 = 2 % 2;
        removeAllViews();
        Iterator<T> it = this.items.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            int i4 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                it.next();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Object next = it.next();
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SomaAssertCardBodyItemVO somaAssertCardBodyItemVO = (SomaAssertCardBodyItemVO) next;
            SomaAssetCardBodyItemViewBinding somaAssetCardBodyItemViewBindingFlutterError = FlutterError();
            SomaTextView somaTextView = somaAssetCardBodyItemViewBindingFlutterError.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            SomaTextView somaTextView2 = somaAssetCardBodyItemViewBindingFlutterError.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ColorUtils(somaTextView2, somaAssertCardBodyItemVO);
            final SomaAssetCardBodyItemInfoVO info = somaAssertCardBodyItemVO.getInfo();
            if (info != null) {
                int i5 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                AppCompatImageView appCompatImageView = somaAssetCardBodyItemViewBindingFlutterError.IsEnabledMessage;
                Intrinsics.checkNotNull(appCompatImageView);
                AppCompatImageView appCompatImageView2 = appCompatImageView;
                if (this.infoIconAction != null) {
                    int i7 = IsEnabledMessage + 119;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    i = 0;
                } else {
                    i = 8;
                }
                appCompatImageView2.setVisibility(i);
                appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardBodyView$$ExternalSyntheticLambda0
                    private static int ColorUtils = 1;
                    private static int IsEnabledMessage;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i9 = 2 % 2;
                        int i10 = IsEnabledMessage + 35;
                        ColorUtils = i10 % 128;
                        if (i10 % 2 == 0) {
                            SomaAssetCardBodyView.ColorUtilsCompanion(this.FlutterError, info, view);
                            throw null;
                        }
                        SomaAssetCardBodyView.ColorUtilsCompanion(this.FlutterError, info, view);
                        int i11 = IsEnabledMessage + 99;
                        ColorUtils = i11 % 128;
                        if (i11 % 2 == 0) {
                            int i12 = 2 / 0;
                        }
                    }
                });
            }
            if (i3 != CollectionsKt.getLastIndex(this.items)) {
                ConstraintLayout constraintLayoutIsEnabledMessageCompanion = somaAssetCardBodyItemViewBindingFlutterError.IsEnabledMessageCompanion();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(0, 0, 0, this.verticalMarginItem);
                constraintLayoutIsEnabledMessageCompanion.setLayoutParams(layoutParams);
            }
            ConstraintLayout constraintLayoutIsEnabledMessageCompanion2 = somaAssetCardBodyItemViewBindingFlutterError.IsEnabledMessageCompanion();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessageCompanion2, "");
            String label = somaAssertCardBodyItemVO.getLabel();
            String value = somaAssertCardBodyItemVO.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(label);
            sb.append(", ");
            sb.append(value);
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(constraintLayoutIsEnabledMessageCompanion2, false, false, sb.toString(), 3);
            addView(somaAssetCardBodyItemViewBindingFlutterError.IsEnabledMessageCompanion());
            i3++;
        }
    }

    private final SomaAssetCardBodyItemViewBinding FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaAssetCardBodyItemViewBinding somaAssetCardBodyItemViewBindingColorUtilsCompanion = SomaAssetCardBodyItemViewBinding.ColorUtilsCompanion(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(somaAssetCardBodyItemViewBindingColorUtilsCompanion, "");
        int i4 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetCardBodyItemViewBindingColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaAssetCardBodyView somaAssetCardBodyView = (SomaAssetCardBodyView) objArr[0];
        SomaTextView somaTextView = (SomaTextView) objArr[1];
        SomaAssertCardBodyItemVO somaAssertCardBodyItemVO = (SomaAssertCardBodyItemVO) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        somaTextView.setText(somaAssertCardBodyItemVO.getLabel());
        somaTextView.setTextColor(somaAssetCardBodyView.labelTextColorInt);
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaTextView;
    }

    private final SomaTextView ColorUtils(SomaTextView p0, SomaAssertCardBodyItemVO p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            p0.setText(p1.getValue());
            p0.setTextColor(ColorUtils(p1));
            ColorUtilsCompanion(p0, p1);
            int i3 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return p0;
        }
        p0.setText(p1.getValue());
        p0.setTextColor(ColorUtils(p1));
        ColorUtilsCompanion(p0, p1);
        throw null;
    }

    private final int ColorUtils(SomaAssertCardBodyItemVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String valueColorHex = p0.getValueColorHex();
        String str = null;
        if (valueColorHex != null) {
            int i4 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (!(!StringsKt.isBlank(valueColorHex))) {
                int i6 = IsEnabledMessage + 125;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
                valueColorHex = null;
            }
            if (valueColorHex != null) {
                return Color.parseColor(valueColorHex);
            }
        }
        String valueColorRef = p0.getValueColorRef();
        if (valueColorRef != null) {
            if (valueColorRef.length() > 0) {
                int i7 = IsEnabledMessage;
                int i8 = i7 + 33;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 28 / 0;
                }
                int i10 = i7 + 111;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                str = valueColorRef;
            }
            if (str != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                return ContextExtensionKt.ColorUtilsCompanion(context, ContextExtensionKt.ColorUtilsCompanion(context2, str));
            }
        }
        Integer valueColorInt = p0.getValueColorInt();
        return valueColorInt != null ? valueColorInt.intValue() : this.valueTextColorInt;
    }

    private final void ColorUtilsCompanion(SomaTextView p0, SomaAssertCardBodyItemVO p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Drawable drawableColorUtilsCompanion = ColorUtilsCompanion(p1);
        if (drawableColorUtilsCompanion != null) {
            p0.setCompoundDrawables(drawableColorUtilsCompanion, null, null, null);
            p0.setCompoundDrawablePadding(this.valueIconPadding);
        }
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final Drawable ColorUtilsCompanion(SomaAssertCardBodyItemVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer valueIconRes = p0.getValueIconRes();
        if (valueIconRes == null) {
            String valueIconRef = p0.getValueIconRef();
            if (valueIconRef != null) {
                int i4 = IsEnabledMessage + 105;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                valueIconRes = Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, valueIconRef));
            } else {
                valueIconRes = null;
            }
            if (valueIconRes == null) {
                return null;
            }
            int i6 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        Drawable drawable = ContextCompat.getDrawable(getContext(), valueIconRes.intValue());
        if (drawable == null) {
            return null;
        }
        DrawableCompat.ColorUtils(drawable, ColorStateList.valueOf(IsEnabledMessageCompanion(p0)));
        ColorUtils(this.valueIconWidth, this.valueIconHeight, drawable);
        return drawable;
    }

    private final int IsEnabledMessageCompanion(SomaAssertCardBodyItemVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String valueIconColorRef = p0.getValueIconColorRef();
        if (valueIconColorRef != null) {
            int i4 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                valueIconColorRef.length();
                throw null;
            }
            if (valueIconColorRef.length() <= 0) {
                valueIconColorRef = null;
            }
            if (valueIconColorRef != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                return ContextExtensionKt.ColorUtilsCompanion(context, ContextExtensionKt.ColorUtilsCompanion(context2, valueIconColorRef));
            }
        }
        Integer valueIconColorInt = p0.getValueIconColorInt();
        if (valueIconColorInt == null) {
            return this.valueIconColor;
        }
        int iIntValue = valueIconColorInt.intValue();
        int i5 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return iIntValue;
    }

    private static Drawable ColorUtils(int p0, int p1, Drawable p2) {
        Rect bounds;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            bounds = p2.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "");
            bounds.right = bounds.left + p0;
            i = bounds.top / p1;
        } else {
            bounds = p2.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "");
            bounds.right = bounds.left + p0;
            i = bounds.top + p1;
        }
        bounds.bottom = i;
        p2.setBounds(bounds);
        return p2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardBodyView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void ColorUtilsCompanion(AttributeSet p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.RatingCompatStyle, this.ColorUtils, this.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setLabelTextColorInt(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionDefault, this.labelTextColorInt));
        setValueTextColorInt(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession, this.valueTextColorInt));
        setValueIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, this.valueIconColor));
        setValueIconWidth((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0.0f));
        setValueIconHeight((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSessionStub, 0.0f));
        setVerticalMarginItem((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSession_Parcel, 0.0f));
        setValueIconPadding((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallback_Parcel, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        int i4 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaAssetCardBodyView somaAssetCardBodyView = (SomaAssetCardBodyView) objArr[0];
        SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO = (SomaAssetCardBodyItemInfoVO) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(somaAssetCardBodyView, somaAssetCardBodyItemInfoVO);
                Callback.onClick_exit();
                return null;
            }
            ColorUtilsCompanion(somaAssetCardBodyView, somaAssetCardBodyItemInfoVO);
            Callback.onClick_exit();
            int i4 = 45 / 0;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final int getVerticalMarginItem() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.verticalMarginItem;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final int getValueTextColorInt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.valueTextColorInt;
        int i6 = i3 + 99;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getValueIconWidth() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 65;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0) {
            i = this.valueIconWidth;
            int i5 = 33 / 0;
        } else {
            i = this.valueIconWidth;
        }
        int i6 = i4 + 89;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 36 / 0;
        }
        return i;
    }

    public final int getValueIconPadding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.valueIconPadding;
        int i6 = i3 + 55;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 57 / 0;
        }
        return i5;
    }

    public final int getValueIconHeight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.valueIconHeight;
        }
        throw null;
    }

    public final int getValueIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.valueIconColor;
        int i5 = i3 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getLabelTextColorInt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.labelTextColorInt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SomaAssertCardBodyItemVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<SomaAssertCardBodyItemVO> list = this.items;
        int i5 = i2 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final Function1<SomaAssetCardBodyItemInfoVO, Unit> getInfoIconAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.infoIconAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final SomaTextView FlutterError(SomaTextView p0, SomaAssertCardBodyItemVO p1) {
        return (SomaTextView) ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{this, p0, p1}, 884760368, -884760367);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardBodyView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardBodyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardBodyView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        Object obj = null;
        int i = ToggleMessage + 103;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaAssetCardBodyView somaAssetCardBodyView, SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{somaAssetCardBodyView, somaAssetCardBodyItemInfoVO, view}, -1450878695, 1450878695);
            throw null;
        }
        ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{somaAssetCardBodyView, somaAssetCardBodyItemInfoVO, view}, -1450878695, 1450878695);
        int i3 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }
}
