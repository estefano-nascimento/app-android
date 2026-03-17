package br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import br.com.xpinc.credit.servicecore.R;
import br.com.xpinc.finance.financecomponents.bottomsheet.R;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetChangeLimitWarningBinding;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ,2\u00020\u0001:\u0001,B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020#2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0019\u0010$R\u001c\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u0018\u0010%\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010(R\u0014\u0010\u0019\u001a\u00020'8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010)R\u001d\u0010!\u001a\u0004\u0018\u00010\u00188CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010*\u001a\u0004\b!\u0010+"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/WarningBottomSheetDialogFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/RoundedBottomSheetDialogFragment;", "Lkotlin/Function0;", "", "p0", "p1", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "()V", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;)V", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "", "IsEnabledMessageCompanion", "(I)V", "FlutterError", "(II)V", "Lcom/xpinc/soma/buttons/SomaButton;", "(Lcom/xpinc/soma/buttons/SomaButton;Lkotlin/jvm/functions/Function0;I)V", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetChangeLimitWarningBinding;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetChangeLimitWarningBinding;", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetChangeLimitWarningBinding;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WarningBottomSheetDialogFragment extends RoundedBottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<Unit> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private BottomSheetChangeLimitWarningBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment$$ExternalSyntheticLambda2
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            WarningBottomSheetVO warningBottomSheetVOColorUtils = WarningBottomSheetDialogFragment.ColorUtils(this.FlutterError);
            int i4 = IsEnabledMessage + 69;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return warningBottomSheetVOColorUtils;
        }
    });

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = (~(i7 | i4)) | i5;
        int i9 = ~i4;
        int i10 = ~i5;
        int i11 = (~(i9 | i10)) | i;
        int i12 = (~(i5 | i9 | i)) | (~(i7 | i9 | i10)) | (~(i10 | i4 | i));
        int i13 = i4 + i + i2 + ((-104759182) * i3) + ((-453318476) * i6);
        int i14 = i13 * i13;
        int i15 = (i4 * 1504131295) + 1805123584 + (1504131295 * i) + (179255518 * i8) + ((-358511036) * i11) + ((-179255518) * i12) + (1324875776 * i2) + (711983104 * i3) + (1180696576 * i6) + (1022754816 * i14);
        int i16 = ((i4 * (-1431886989)) - 1507491630) + (i * (-1431886989)) + (i8 * (-122)) + (i11 * 244) + (i12 * 122) + (i2 * (-1431886867)) + (i3 * 722567050) + (i6 * (-1618605404)) + (i14 * 297664512);
        int i17 = i15 + (i16 * i16 * (-277217280));
        return i17 != 1 ? i17 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    public WarningBottomSheetDialogFragment(Function0<Unit> function0, Function0<Unit> function02) {
        this.ColorUtils = function0;
        this.IsEnabledMessageCompanion = function02;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/WarningBottomSheetDialogFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "p0", "Lkotlin/Function0;", "", "p1", "p2", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/WarningBottomSheetDialogFragment;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/WarningBottomSheetDialogFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static WarningBottomSheetDialogFragment ColorUtilsCompanion(WarningBottomSheetVO p0, Function0<Unit> p1, Function0<Unit> p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            WarningBottomSheetDialogFragment warningBottomSheetDialogFragment = new WarningBottomSheetDialogFragment(p1, p2);
            Bundle bundle = new Bundle();
            bundle.putParcelable("warning_vo", p0);
            warningBottomSheetDialogFragment.setArguments(bundle);
            int i2 = ColorUtilsCompanion + 17;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return warningBottomSheetDialogFragment;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final BottomSheetChangeLimitWarningBinding ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetChangeLimitWarningBinding bottomSheetChangeLimitWarningBinding = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(bottomSheetChangeLimitWarningBinding);
        int i4 = IsEnabledMessageCompanion + 35;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return bottomSheetChangeLimitWarningBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final WarningBottomSheetVO FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        WarningBottomSheetVO warningBottomSheetVO = (WarningBottomSheetVO) this.FlutterError.getValue();
        int i4 = WakelockPlusApi + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return warningBottomSheetVO;
    }

    private static final WarningBottomSheetVO FlutterError(WarningBottomSheetDialogFragment warningBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(warningBottomSheetDialogFragment, "");
        WarningBottomSheetVO warningBottomSheetVO = (WarningBottomSheetVO) warningBottomSheetDialogFragment.requireArguments().getParcelable("warning_vo");
        int i4 = IsEnabledMessageCompanion + 61;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return warningBottomSheetVO;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033 A[PHI: r4
      0x0033: PHI (r4v5 android.view.View) = (r4v4 android.view.View), (r4v12 android.view.View) binds: [B:20:0x0031, B:17:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r4) {
        /*
            r0 = 0
            r4 = r4[r0]
            android.content.DialogInterface r4 = (android.content.DialogInterface) r4
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment.IsEnabledMessageCompanion
            int r2 = r2 + 65
            int r3 = r2 % 128
            br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment.WakelockPlusApi = r3
            int r2 = r2 % r1
            java.lang.String r3 = ""
            if (r2 != 0) goto L26
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            com.google.android.material.bottomsheet.BottomSheetDialog r4 = (com.google.android.material.bottomsheet.BottomSheetDialog) r4
            int r2 = com.google.android.material.R.id.design_bottom_sheet
            android.view.View r4 = r4.findViewById(r2)
            r2 = 47
            int r2 = r2 / r0
            if (r4 == 0) goto L42
            goto L33
        L26:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            com.google.android.material.bottomsheet.BottomSheetDialog r4 = (com.google.android.material.bottomsheet.BottomSheetDialog) r4
            int r0 = com.google.android.material.R.id.design_bottom_sheet
            android.view.View r4 = r4.findViewById(r0)
            if (r4 == 0) goto L42
        L33:
            com.google.android.material.bottomsheet.BottomSheetBehavior r4 = com.google.android.material.bottomsheet.BottomSheetBehavior.from(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            r0 = 3
            r4.setState(r0)
            r0 = 1
            r4.setSkipCollapsed(r0)
        L42:
            int r4 = br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment.IsEnabledMessageCompanion
            int r4 = r4 + 69
            int r0 = r4 % 128
            br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment.WakelockPlusApi = r0
            int r4 = r4 % r1
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WarningBottomSheetDialogFragment.ColorUtilsCompanion(dialogInterface);
                if (i4 != 0) {
                    throw null;
                }
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = IsEnabledMessageCompanion + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return bottomSheetDialog2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle p0) {
        Window window;
        int i = 2 % 2;
        super.onActivityCreated(p0);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        int i2 = IsEnabledMessageCompanion + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            int i4 = IsEnabledMessageCompanion + 107;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            attributes.windowAnimations = R.style.IsEnabledMessage;
            int i6 = IsEnabledMessageCompanion + 81;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        View root;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = BottomSheetChangeLimitWarningBinding.ColorUtilsCompanion(p0, p1);
            root = ColorUtils().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "");
            int i3 = 5 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = BottomSheetChangeLimitWarningBinding.ColorUtilsCompanion(p0, p1);
            root = ColorUtils().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "");
        }
        int i4 = WakelockPlusApi + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            FlutterError();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        WarningBottomSheetVO warningBottomSheetVOFlutterError = FlutterError();
        if (warningBottomSheetVOFlutterError != null) {
            IsEnabledMessage(warningBottomSheetVOFlutterError);
            return;
        }
        dismiss();
        int i3 = IsEnabledMessageCompanion + 21;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        WarningBottomSheetDialogFragment warningBottomSheetDialogFragment = (WarningBottomSheetDialogFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        warningBottomSheetDialogFragment.ColorUtilsCompanion = null;
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
        int i5 = WakelockPlusApi + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return null;
    }

    private final void IsEnabledMessage(WarningBottomSheetVO p0) {
        Pair pair;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(p0.getLeftButtonMessageRes(), p0.getRightButtonMessageRes());
            IsEnabledMessage(1928121187, R.raw.IsEnabledMessage(), new Object[]{this, Integer.valueOf(p0.getIconRes())}, R.raw.IsEnabledMessage(), -1928121187, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
            boolean z = p0 instanceof WarningBottomSheetVO.Res;
            throw null;
        }
        FlutterError(p0.getLeftButtonMessageRes(), p0.getRightButtonMessageRes());
        IsEnabledMessage(1928121187, R.raw.IsEnabledMessage(), new Object[]{this, Integer.valueOf(p0.getIconRes())}, R.raw.IsEnabledMessage(), -1928121187, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
        if (p0 instanceof WarningBottomSheetVO.Res) {
            int i3 = IsEnabledMessageCompanion + 31;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                WarningBottomSheetVO.Res res = (WarningBottomSheetVO.Res) p0;
                TuplesKt.to(getResources().getString(res.getTitleRes()), getResources().getString(res.getDescriptionRes()));
                obj.hashCode();
                throw null;
            }
            WarningBottomSheetVO.Res res2 = (WarningBottomSheetVO.Res) p0;
            pair = TuplesKt.to(getResources().getString(res2.getTitleRes()), getResources().getString(res2.getDescriptionRes()));
        } else {
            if (!(p0 instanceof WarningBottomSheetVO.Text)) {
                throw new NoWhenBranchMatchedException();
            }
            WarningBottomSheetVO.Text text = (WarningBottomSheetVO.Text) p0;
            pair = TuplesKt.to(text.getTitle(), text.getDescription());
        }
        Object objComponent1 = pair.component1();
        Intrinsics.checkNotNullExpressionValue(objComponent1, "");
        Object objComponent2 = pair.component2();
        Intrinsics.checkNotNullExpressionValue(objComponent2, "");
        ColorUtils((String) objComponent1, (String) objComponent2);
        int i4 = WakelockPlusApi + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(String p0, String p1) {
        SomaTextView somaTextView;
        SpannableStringBuilder spannableStringBuilderIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            BottomSheetChangeLimitWarningBinding bottomSheetChangeLimitWarningBindingColorUtils = ColorUtils();
            bottomSheetChangeLimitWarningBindingColorUtils.ToggleMessageCompanion.setText(p0);
            somaTextView = bottomSheetChangeLimitWarningBindingColorUtils.WakelockPlusApiCompanion;
            Style[] styleArr = new Style[1];
            styleArr[1] = Style.FlutterError;
            spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(p1, styleArr);
        } else {
            BottomSheetChangeLimitWarningBinding bottomSheetChangeLimitWarningBindingColorUtils2 = ColorUtils();
            bottomSheetChangeLimitWarningBindingColorUtils2.ToggleMessageCompanion.setText(p0);
            somaTextView = bottomSheetChangeLimitWarningBindingColorUtils2.WakelockPlusApiCompanion;
            spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(p1, Style.FlutterError);
        }
        somaTextView.setText(spannableStringBuilderIsEnabledMessage);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        WarningBottomSheetDialogFragment warningBottomSheetDialogFragment = (WarningBottomSheetDialogFragment) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            warningBottomSheetDialogFragment.ColorUtils().IsEnabledMessage.setBackground(ContextCompat.getDrawable(warningBottomSheetDialogFragment.requireContext(), iIntValue));
            return null;
        }
        warningBottomSheetDialogFragment.ColorUtils().IsEnabledMessage.setBackground(ContextCompat.getDrawable(warningBottomSheetDialogFragment.requireContext(), iIntValue));
        int i3 = 65 / 0;
        return null;
    }

    private final void FlutterError(int p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaLoadingButton somaLoadingButton = ColorUtils().FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        IsEnabledMessage(somaLoadingButton, this.IsEnabledMessageCompanion, p0);
        SomaLoadingButton somaLoadingButton2 = ColorUtils().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton2, "");
        IsEnabledMessage(somaLoadingButton2, this.ColorUtils, p1);
        int i4 = IsEnabledMessageCompanion + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(Function0 function0, WarningBottomSheetDialogFragment warningBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(warningBottomSheetDialogFragment, "");
        if (function0 != null) {
            int i4 = WakelockPlusApi + 121;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                function0.invoke();
                int i5 = 58 / 0;
            } else {
                function0.invoke();
            }
        }
        warningBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage(SomaButton p0, final Function0<Unit> p1, int p2) {
        int i = 2 % 2;
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        DebounceClickListener.Companion.IsEnabledMessage(p0, new Function0() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = WarningBottomSheetDialogFragment.ColorUtilsCompanion(p1, this);
                int i5 = ColorUtils + 35;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        });
        p0.setText(requireContext().getString(p2));
        int i2 = WakelockPlusApi + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        IsEnabledMessage(1561605005, R.raw.IsEnabledMessage(), new Object[]{this}, R.raw.IsEnabledMessage(), -1561605004, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
    }

    private final void IsEnabledMessageCompanion(int p0) {
        IsEnabledMessage(1928121187, R.raw.IsEnabledMessage(), new Object[]{this, Integer.valueOf(p0)}, R.raw.IsEnabledMessage(), -1928121187, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
    }

    private static final void ColorUtils(DialogInterface dialogInterface) {
        IsEnabledMessage(-105752521, R.raw.IsEnabledMessage(), new Object[]{dialogInterface}, R.raw.IsEnabledMessage(), 105752523, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
    }

    static {
        Object obj = null;
        int i = Messages_gKt + 123;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Function0 function0, WarningBottomSheetDialogFragment warningBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(function0, warningBottomSheetDialogFragment);
        int i4 = IsEnabledMessageCompanion + 35;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(-105752521, R.raw.IsEnabledMessage(), new Object[]{dialogInterface}, R.raw.IsEnabledMessage(), 105752523, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
        int i4 = IsEnabledMessageCompanion + 53;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ WarningBottomSheetVO ColorUtils(WarningBottomSheetDialogFragment warningBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WarningBottomSheetVO warningBottomSheetVOFlutterError = FlutterError(warningBottomSheetDialogFragment);
        int i4 = WakelockPlusApi + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return warningBottomSheetVOFlutterError;
    }
}
