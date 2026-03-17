package br.com.xp.components;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.Toast;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.flutter.plugins.webviewflutter.ResultCompat;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0018\u0010\u001dR&\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR&\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010 \u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0018\u0010\u0013\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010\u001e\u001a\u00020'8\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u0010(\u001a\u0004\b\u0013\u0010)\"\u0004\b\u0016\u0010*R\"\u0010%\u001a\u00020'8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010(\u001a\u0004\b\u0018\u0010)\"\u0004\b\u0013\u0010*R\u001c\u0010.\u001a\u00020+8\u0006@\u0007X\u0087.¢\u0006\f\n\u0004\b\u0018\u0010,\"\u0004\b\u0016\u0010-R&\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u0010\u001f"}, d2 = {"Lbr/com/xp/components/XPFilterInvestment;", "Landroid/app/Dialog;", "Landroid/content/Context;", "p0", "Ljava/util/ArrayList;", "Lbr/com/xp/components/FilterItem;", "Lkotlin/collections/ColorUtilsCompanion;", "p1", "Lbr/com/xp/components/XPFilterButton;", "p2", "", "p3", "Landroid/content/DialogInterface$OnCancelListener;", "p4", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;Ljava/util/ArrayList;ZLandroid/content/DialogInterface$OnCancelListener;)V", "", "show", "()V", "IsEnabledMessage", "(Lbr/com/xp/components/XPFilterButton;)V", "Lbr/com/xp/components/XPTagsFilterButton;", "ColorUtilsCompanion", "(Lbr/com/xp/components/XPTagsFilterButton;)V", "ColorUtils", "(Lbr/com/xp/components/XPFilterButton;)Lbr/com/xp/components/XPTagsFilterButton;", "IsEnabledMessageCompanion", "(Lbr/com/xp/components/FilterItem;)Lbr/com/xp/components/XPFilterButton;", "Lbr/com/xp/components/FilterType;", "(Lbr/com/xp/components/FilterType;)Z", "ToggleMessage", "Ljava/util/ArrayList;", "FlutterError", "WakelockPlusApi", "Z", "Landroid/content/DialogInterface$OnCancelListener;", "Landroid/view/View;", "WakelockPlusApiCompanion", "Landroid/view/View;", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "()Landroid/widget/LinearLayout;", "(Landroid/widget/LinearLayout;)V", "Landroid/widget/HorizontalScrollView;", "Landroid/widget/HorizontalScrollView;", "(Landroid/widget/HorizontalScrollView;)V", "Messages_gKt", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XPFilterInvestment extends Dialog {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public HorizontalScrollView Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public LinearLayout ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ArrayList<XPFilterButton> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public LinearLayout WakelockPlusApiCompanion;
    private final DialogInterface.OnCancelListener IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private ArrayList<FilterItem> ColorUtils;
    private ArrayList<XPFilterButton> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final boolean FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private View IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~(i2 | i6);
        int i8 = ~(i6 | i5);
        int i9 = i7 | i8;
        int i10 = ~i2;
        int i11 = ~i6;
        int i12 = (~(i10 | i5)) | (~(i10 | i11)) | (~(i11 | i5));
        int i13 = ~i5;
        int i14 = i12 | (~(i13 | i2 | i6));
        int i15 = (~(i13 | i11)) | i2 | i8;
        int i16 = i2 + i6 + i + (1962400304 * i3) + (1167700406 * i4);
        int i17 = i16 * i16;
        int i18 = ((i2 * (-1019457937)) - 559939584) + ((-1019457937) * i6) + (2001489518 * i9) + (i14 * (-2001489518)) + ((-2001489518) * i15) + (1274019840 * i) + ((-1660944384) * i3) + ((-325058560) * i4) + (867827712 * i17);
        int i19 = ((i2 * (-1629562239)) - 1134582380) + (i6 * (-1629562239)) + (i9 * (-910)) + (i14 * 910) + (i15 * 910) + (i * (-1629561329)) + (i3 * (-1621399344)) + (i4 * (-873382486)) + (i17 * 1407582208);
        if (i18 + (i19 * i19 * (-1895432192)) == 1) {
            return IsEnabledMessage(objArr);
        }
        XPFilterInvestment xPFilterInvestment = (XPFilterInvestment) objArr[0];
        XPFilterButton xPFilterButton = (XPFilterButton) objArr[1];
        int i20 = 2 % 2;
        Context context = xPFilterInvestment.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        XPTagsFilterButton xPTagsFilterButton = new XPTagsFilterButton(context, xPFilterInvestment);
        xPTagsFilterButton.setId(new Random().nextInt());
        Object tag = xPFilterButton.getTag();
        StringBuilder sb = new StringBuilder("tag_");
        sb.append(tag);
        xPTagsFilterButton.setTag(sb.toString());
        xPTagsFilterButton.setButtonText(xPFilterButton.FlutterError());
        xPTagsFilterButton.setButtonValue(xPFilterButton.ColorUtils());
        Context context2 = xPFilterInvestment.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        xPTagsFilterButton.setUnderbarColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        xPTagsFilterButton.setPadding(16, 0, 16, 0);
        int i21 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        Messages_gKt = i21 % 128;
        int i22 = i21 % 2;
        return xPTagsFilterButton;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPFilterInvestment(Context context, ArrayList arrayList, ArrayList arrayList2, boolean z, DialogInterface.OnCancelListener onCancelListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ArrayList arrayList3 = (i & 2) != 0 ? new ArrayList() : arrayList;
        if ((i & 8) != 0) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
            int i5 = i4 % 128;
            Messages_gKt = i5;
            onCancelListener = null;
            if (i4 % 2 != 0) {
                throw null;
            }
            int i6 = i5 + 109;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
        }
        this(context, arrayList3, arrayList2, z2, onCancelListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private XPFilterInvestment(Context context, ArrayList<FilterItem> arrayList, ArrayList<XPFilterButton> arrayList2, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(arrayList2, "");
        this.ColorUtils = arrayList;
        this.ColorUtilsCompanion = arrayList2;
        this.FlutterError = z;
        this.IsEnabledMessageCompanion = onCancelListener;
        this.ToggleMessageCompanion = new ArrayList<>();
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.ToggleMessage;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }

    private LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.WakelockPlusApiCompanion;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }

    private static final void IsEnabledMessageCompanion(XPFilterInvestment xPFilterInvestment, XPFilterButton xPFilterButton) {
        Context context;
        String strFlutterError;
        int i;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPFilterInvestment, "");
            Intrinsics.checkNotNullParameter(xPFilterButton, "");
            context = xPFilterInvestment.getContext();
            strFlutterError = xPFilterButton.FlutterError();
            i = 0;
        } else {
            Intrinsics.checkNotNullParameter(xPFilterInvestment, "");
            Intrinsics.checkNotNullParameter(xPFilterButton, "");
            context = xPFilterInvestment.getContext();
            strFlutterError = xPFilterButton.FlutterError();
            i = 1;
        }
        Toast.makeText(context, strFlutterError, i).show();
        int i4 = Messages_gKt + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(XPFilterInvestment xPFilterInvestment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPFilterInvestment, "");
            xPFilterInvestment.onBackPressed();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPFilterInvestment, "");
        xPFilterInvestment.onBackPressed();
        int i3 = Messages_gKt + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0152  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void show() {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPFilterInvestment.show():void");
    }

    public final void IsEnabledMessage(XPFilterButton p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        View viewFindViewWithTag = null;
        if (p0.ColorUtilsCompanion()) {
            int i4 = Messages_gKt + 63;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 != 0) {
                ColorUtils().addView((XPTagsFilterButton) ColorUtils(ResultCompat.Companion.IsEnabledMessage(), new Object[]{this, p0}, 1350503247, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1350503247));
                return;
            } else {
                ColorUtils().addView((XPTagsFilterButton) ColorUtils(ResultCompat.Companion.IsEnabledMessage(), new Object[]{this, p0}, 1350503247, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1350503247));
                viewFindViewWithTag.hashCode();
                throw null;
            }
        }
        LinearLayout linearLayoutColorUtils = ColorUtils();
        View view = this.IsEnabledMessage;
        if (view != null) {
            Object tag = p0.getTag();
            StringBuilder sb = new StringBuilder("tag_");
            sb.append(tag);
            viewFindViewWithTag = view.findViewWithTag(sb.toString());
        }
        linearLayoutColorUtils.removeView(viewFindViewWithTag);
    }

    public final void ColorUtilsCompanion(XPTagsFilterButton p0) {
        View viewFindViewWithTag;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        LinearLayout linearLayoutColorUtils = ColorUtils();
        View view = this.IsEnabledMessage;
        XPFilterButton xPFilterButton = null;
        if (view != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                view.findViewWithTag(p0.getTag());
                throw null;
            }
            viewFindViewWithTag = view.findViewWithTag(p0.getTag());
        } else {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            viewFindViewWithTag = null;
        }
        linearLayoutColorUtils.removeView(viewFindViewWithTag);
        View view2 = this.IsEnabledMessage;
        if (view2 != null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            xPFilterButton = (XPFilterButton) view2.findViewWithTag(StringsKt.removePrefix(p0.getTag().toString(), (CharSequence) "tag_"));
        }
        Intrinsics.checkNotNull(xPFilterButton, "");
        xPFilterButton.setButtonSelected(false);
    }

    private final XPFilterButton IsEnabledMessageCompanion(FilterItem p0) {
        int i = 2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        XPFilterButton xPFilterButton = new XPFilterButton(context, this);
        xPFilterButton.setId(new Random().nextInt());
        int size = this.ToggleMessageCompanion.size();
        StringBuilder sb = new StringBuilder("el_");
        sb.append(size);
        sb.append("1");
        xPFilterButton.setTag(sb.toString());
        xPFilterButton.setButtonText(p0.IsEnabledMessageCompanion());
        xPFilterButton.setValue(p0.WakelockPlusApi());
        xPFilterButton.setButtonTextColor(p0.FlutterError());
        xPFilterButton.setButtonSelectedColor(p0.ColorUtils());
        xPFilterButton.setButtonSelected(p0.IsEnabledMessage());
        xPFilterButton.IsEnabledMessage();
        xPFilterButton.setButtonGroup(p0.ColorUtilsCompanion());
        xPFilterButton.setButtonType(XPFilterButton.ColorUtilsCompanion(p0.ToggleMessage()));
        xPFilterButton.setClickable(ColorUtils(p0.ToggleMessage()));
        this.ToggleMessageCompanion.add(xPFilterButton);
        int i2 = Messages_gKt + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return xPFilterButton;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean ColorUtils(br.com.xp.components.FilterType r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPFilterInvestment.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xp.components.XPFilterInvestment.Messages_gKt = r2
            int r1 = r1 % r0
            br.com.xp.components.FilterType r1 = br.com.xp.components.FilterType.ColorUtilsCompanion
            r2 = 1
            if (r3 == r1) goto L27
            br.com.xp.components.FilterType r1 = br.com.xp.components.FilterType.WakelockPlusApi
            if (r3 == r1) goto L27
            br.com.xp.components.FilterType r1 = br.com.xp.components.FilterType.ColorUtils
            if (r3 == r1) goto L27
            int r3 = br.com.xp.components.XPFilterInvestment.Messages_gKt
            int r3 = r3 + 31
            int r1 = r3 % 128
            br.com.xp.components.XPFilterInvestment.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
            int r3 = r3 % r0
            if (r3 != 0) goto L25
            goto L27
        L25:
            r3 = 0
            goto L28
        L27:
            r3 = r2
        L28:
            r3 = r3 ^ r2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPFilterInvestment.ColorUtils(br.com.xp.components.FilterType):boolean");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPFilterInvestment xPFilterInvestment = (XPFilterInvestment) objArr[0];
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(linearLayout, "");
        xPFilterInvestment.WakelockPlusApiCompanion = linearLayout;
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private void ColorUtilsCompanion(HorizontalScrollView horizontalScrollView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(horizontalScrollView, "");
        this.Messages_gKt = horizontalScrollView;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessage(LinearLayout linearLayout) {
        ColorUtils(ResultCompat.Companion.IsEnabledMessage(), new Object[]{this, linearLayout}, 1687024982, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1687024981);
    }

    private void ColorUtilsCompanion(LinearLayout linearLayout) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(linearLayout, "");
        this.ToggleMessage = linearLayout;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final XPTagsFilterButton ColorUtils(XPFilterButton p0) {
        return (XPTagsFilterButton) ColorUtils(ResultCompat.Companion.IsEnabledMessage(), new Object[]{this, p0}, 1350503247, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1350503247);
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void FlutterError(XPFilterInvestment xPFilterInvestment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(xPFilterInvestment);
                Callback.onClick_exit();
                throw null;
            }
            ColorUtilsCompanion(xPFilterInvestment);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 3;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 84 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(XPFilterInvestment xPFilterInvestment, XPFilterButton xPFilterButton, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(xPFilterInvestment, xPFilterButton);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$r1Ex21UHp8B6wHACH4oIVflIjB0(XPFilterInvestment xPFilterInvestment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPFilterInvestment, view);
        int i4 = Messages_gKt + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$-FAWC9AE_RM82VSLfuq5Ea8JfdM, reason: not valid java name */
    public static /* synthetic */ void m112$r8$lambda$FAWC9AE_RM82VSLfuq5Ea8JfdM(XPFilterInvestment xPFilterInvestment, XPFilterButton xPFilterButton, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPFilterInvestment, xPFilterButton, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
