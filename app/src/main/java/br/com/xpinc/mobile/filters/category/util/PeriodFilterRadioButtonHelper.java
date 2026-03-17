package br.com.xpinc.mobile.filters.category.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.filters.R;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\t\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\t\u0010\u0012J)\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0010\u0010\u0016J)\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\r\u0010\u0018J\u0017\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0010\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010 "}, d2 = {"Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterRadioButtonHelper;", "", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "p1", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;)V", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterRadioButtonHelper;", "Lkotlin/Function1;", "", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterRadioButtonHelper;", "Lcom/xpinc/soma/toggles/SomaRadioButton;", "ColorUtilsCompanion", "(Lcom/xpinc/soma/toggles/SomaRadioButton;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterRadioButtonHelper;", "(Lcom/xpinc/soma/toggles/SomaRadioButton;)V", "", "", "p2", "(Lcom/xpinc/soma/toggles/SomaRadioButton;Ljava/lang/String;Z)V", "Landroid/graphics/drawable/Drawable;", "(Landroid/graphics/drawable/Drawable;Landroid/content/Context;Z)V", "", "(Z)I", "Landroid/content/Context;", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "FlutterError", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "ColorUtils", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PeriodFilterRadioButtonHelper {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function1<? super SomaXpCategoryFilterVO, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaXpCategoryFilterItemVO ColorUtils;
    private final SomaXpCategoryFilterVO IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    public PeriodFilterRadioButtonHelper(Context context, SomaXpCategoryFilterVO somaXpCategoryFilterVO) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterVO, "");
        this.ColorUtilsCompanion = context;
        this.IsEnabledMessage = somaXpCategoryFilterVO;
    }

    public final PeriodFilterRadioButtonHelper ColorUtilsCompanion(SomaRadioButton p0) {
        String label;
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = this.ColorUtils;
        boolean zIsSelected = false;
        if (somaXpCategoryFilterItemVO != null) {
            int i4 = ColorUtils + 85;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                label = somaXpCategoryFilterItemVO.getLabel();
                int i5 = 9 / 0;
            } else {
                label = somaXpCategoryFilterItemVO.getLabel();
            }
        } else {
            label = null;
        }
        p0.setText(label);
        p0.setOnCheckedChangeListener(null);
        SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO2 = this.ColorUtils;
        if (somaXpCategoryFilterItemVO2 != null) {
            int i6 = ColorUtils + 29;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            zIsSelected = somaXpCategoryFilterItemVO2.isSelected();
        }
        p0.setChecked(zIsSelected);
        return this;
    }

    public final void IsEnabledMessageCompanion(final SomaRadioButton p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.mobile.filters.category.util.PeriodFilterRadioButtonHelper$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                PeriodFilterRadioButtonHelper periodFilterRadioButtonHelper = this.ColorUtils;
                if (i4 == 0) {
                    PeriodFilterRadioButtonHelper.IsEnabledMessageCompanion(periodFilterRadioButtonHelper, p0, z);
                    return;
                }
                PeriodFilterRadioButtonHelper.IsEnabledMessageCompanion(periodFilterRadioButtonHelper, p0, z);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = Messages_gKt + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(PeriodFilterRadioButtonHelper periodFilterRadioButtonHelper, SomaRadioButton somaRadioButton, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(periodFilterRadioButtonHelper, "");
        Intrinsics.checkNotNullParameter(somaRadioButton, "");
        Iterator<T> it = periodFilterRadioButtonHelper.IsEnabledMessage.getItems().iterator();
        while (!(!it.hasNext())) {
            SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) it.next();
            somaXpCategoryFilterItemVO.setSelected(false);
            somaXpCategoryFilterItemVO.setFinalDate(null);
            somaXpCategoryFilterItemVO.setInitialDate(null);
        }
        SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO2 = periodFilterRadioButtonHelper.ColorUtils;
        if (somaXpCategoryFilterItemVO2 != null) {
            int i2 = ColorUtils + 3;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            somaXpCategoryFilterItemVO2.setSelected(z);
        }
        Function1<? super SomaXpCategoryFilterVO, Unit> function1 = periodFilterRadioButtonHelper.IsEnabledMessageCompanion;
        if (function1 != null) {
            int i4 = Messages_gKt + 119;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(periodFilterRadioButtonHelper.IsEnabledMessage);
        }
        SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO3 = periodFilterRadioButtonHelper.ColorUtils;
        if (somaXpCategoryFilterItemVO3 != null) {
            periodFilterRadioButtonHelper.ColorUtilsCompanion(somaRadioButton, somaXpCategoryFilterItemVO3.getIcon(), somaXpCategoryFilterItemVO3.isSelected());
            somaRadioButton.setTextColor(periodFilterRadioButtonHelper.ColorUtilsCompanion(somaXpCategoryFilterItemVO3.isSelected()));
        }
        int i6 = ColorUtils + 81;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void ColorUtilsCompanion(SomaRadioButton p0, String p1, boolean p2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (p1 == null) {
            p0.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        Context context = this.ColorUtilsCompanion;
        Drawable drawable = ContextCompat.getDrawable(context, ExtentionsKt.IsEnabledMessage(context, p1));
        IsEnabledMessage(drawable, this.ColorUtilsCompanion, p2);
        p0.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        int i3 = Messages_gKt + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    private static void IsEnabledMessage(Drawable p0, Context p1, boolean p2) {
        int i;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 11;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0) {
            int i5 = 74 / 0;
            if (p0 == null) {
                return;
            }
        } else if (p0 == null) {
            return;
        }
        int i6 = i4 + 47;
        int i7 = i6 % 128;
        Messages_gKt = i7;
        int i8 = i6 % 2;
        if (p2) {
            int i9 = i7 + 37;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = R.attr.ColorUtilsCompanion;
                throw null;
            }
            i = R.attr.ColorUtilsCompanion;
        } else {
            i = R.attr.FlutterError;
        }
        p0.setTint(ContextExtensionKt.IsEnabledMessageCompanion(p1, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[PHI: r1
      0x0022: PHI (r1v10 android.content.Context) = (r1v4 android.content.Context), (r1v11 android.content.Context) binds: [B:8:0x001d, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[PHI: r1
      0x001f: PHI (r1v5 android.content.Context) = (r1v4 android.content.Context), (r1v11 android.content.Context) binds: [B:8:0x001d, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int ColorUtilsCompanion(boolean r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFilterRadioButtonHelper.Messages_gKt
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterRadioButtonHelper.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L19
            android.content.Context r1 = r4.ColorUtilsCompanion
            r3 = 11
            int r3 = r3 / 0
            r5 = r5 ^ 1
            if (r5 == 0) goto L22
            goto L1f
        L19:
            android.content.Context r1 = r4.ColorUtilsCompanion
            r5 = r5 ^ 1
            if (r5 == 0) goto L22
        L1f:
            int r5 = br.com.xpinc.mobile.soma.filters.R.attr.FlutterError
            goto L2d
        L22:
            int r2 = r2 + 79
            int r5 = r2 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterRadioButtonHelper.Messages_gKt = r5
            int r2 = r2 % r0
            if (r2 == 0) goto L3b
            int r5 = br.com.xpinc.mobile.soma.filters.R.attr.IsEnabledMessageCompanion
        L2d:
            int r5 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r1, r5)
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFilterRadioButtonHelper.ColorUtils
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterRadioButtonHelper.Messages_gKt = r2
            int r1 = r1 % r0
            return r5
        L3b:
            int r5 = br.com.xpinc.mobile.soma.filters.R.attr.IsEnabledMessageCompanion
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFilterRadioButtonHelper.ColorUtilsCompanion(boolean):int");
    }

    public final PeriodFilterRadioButtonHelper IsEnabledMessage(Function1<? super SomaXpCategoryFilterVO, Unit> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessageCompanion == null) {
            int i4 = ColorUtils + 11;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            this.IsEnabledMessageCompanion = p0;
            if (i5 == 0) {
                int i6 = 50 / 0;
            }
        }
        int i7 = ColorUtils + 107;
        Messages_gKt = i7 % 128;
        if (i7 % 2 != 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PeriodFilterRadioButtonHelper IsEnabledMessageCompanion(SomaXpCategoryFilterItemVO p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = p0;
        int i4 = Messages_gKt + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(PeriodFilterRadioButtonHelper periodFilterRadioButtonHelper, SomaRadioButton somaRadioButton, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(periodFilterRadioButtonHelper, somaRadioButton, z);
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
    }
}
