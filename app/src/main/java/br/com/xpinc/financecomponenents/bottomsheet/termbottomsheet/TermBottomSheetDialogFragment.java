package br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentManager;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment;
import br.com.xpinc.financecomponenents.databinding.BottomSheetTermBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserContentController;
import com.xpinc.soma.buttons.SomaButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J!\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\t0\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020 ¢\u0006\u0004\b\u001e\u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\t\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u0018\u0010#\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b(\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0014\u0010,\u001a\u00020)8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010+"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/termbottomsheet/TermBottomSheetDialogFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/RoundedBottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroy", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "onCancel", "(Landroid/content/DialogInterface;)V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/financecomponenents/bottomsheet/termbottomsheet/TermBottomSheetDialogFragment;", "Landroidx/fragment/app/FragmentManager;", "(Landroidx/fragment/app/FragmentManager;)V", "", "FlutterError", "I", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/databinding/BottomSheetTermBinding;", "Lbr/com/xpinc/financecomponenents/databinding/BottomSheetTermBinding;", "()Lbr/com/xpinc/financecomponenents/databinding/BottomSheetTermBinding;", "WakelockPlusApiCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermBottomSheetDialogFragment extends RoundedBottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private BottomSheetTermBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function1<? super Boolean, Unit> IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = i9 | (~(i10 | i));
        int i12 = (~(i | i7)) | (~(i8 | i10));
        int i13 = ~(i4 | i5);
        int i14 = i12 | i13;
        int i15 = i13 | i11;
        int i16 = i4 + i5 + i3 + ((-1585779005) * i6) + (640148872 * i2);
        int i17 = i16 * i16;
        int i18 = (i4 * 308833806) + 153878528 + (308833806 * i5) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i3) + (1159200768 * i6) + ((-734003200) * i2) + (2089549824 * i17);
        int i19 = (i4 * (-1291220770)) + 263398195 + (i5 * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i3 * (-1291221671)) + (i6 * (-1079815989)) + (i2 * 669414472) + (i17 * 145489920);
        int i20 = i18 + (i19 * i19 * (-1699479552));
        return i20 != 1 ? i20 != 2 ? i20 != 3 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public static final /* synthetic */ int IsEnabledMessageCompanion(TermBottomSheetDialogFragment termBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = termBottomSheetDialogFragment.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i5 = 56 / 0;
        }
        return i4;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/termbottomsheet/TermBottomSheetDialogFragment$Companion;", "", "<init>", "()V", "MIME_TYPE", "", "TAG", "BUNDLE_HTML", "BUNDLE_ID", "SHOW_BUTTON", "newInstance", "Lbr/com/xpinc/financecomponenents/bottomsheet/termbottomsheet/TermBottomSheetDialogFragment;", PendingItemContent.TYPE_HTML, "id", "showButton", "", "financecomponents_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static /* synthetic */ TermBottomSheetDialogFragment IsEnabledMessage(String str, String str2) {
            int i = 2 % 2;
            int i2 = FlutterError + 95;
            ColorUtilsCompanion = i2 % 128;
            return IsEnabledMessage(str, str2, i2 % 2 == 0);
        }

        public static TermBottomSheetDialogFragment IsEnabledMessage(String str, String str2, boolean z) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            TermBottomSheetDialogFragment termBottomSheetDialogFragment = new TermBottomSheetDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("BUNDLE_HTML", str);
            bundle.putString("BUNDLE_ID", str2);
            bundle.putBoolean("SHOW_BUTTON", z);
            termBottomSheetDialogFragment.setArguments(bundle);
            int i2 = FlutterError + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return termBottomSheetDialogFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final BottomSheetTermBinding FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetTermBinding bottomSheetTermBinding = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(bottomSheetTermBinding);
        int i4 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bottomSheetTermBinding;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final TermBottomSheetDialogFragment termBottomSheetDialogFragment = (TermBottomSheetDialogFragment) objArr[0];
        DialogInterface dialogInterface = (DialogInterface) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(termBottomSheetDialogFragment, "");
            Intrinsics.checkNotNull(dialogInterface, "");
            ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
            throw null;
        }
        Intrinsics.checkNotNullParameter(termBottomSheetDialogFragment, "");
        Intrinsics.checkNotNull(dialogInterface, "");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment$onCreateDialog$1$1$1$1
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int p1) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 125;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    if (p1 == 1 && TermBottomSheetDialogFragment.IsEnabledMessageCompanion(this.ColorUtilsCompanion) > 0) {
                        bottomSheetBehaviorFrom.setState(3);
                    } else if (p1 == 5) {
                        this.ColorUtilsCompanion.dismiss();
                        int i6 = ColorUtils + 83;
                        IsEnabledMessage = i6 % 128;
                        int i7 = i6 % 2;
                    }
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float p1) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtils + 83;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    int i6 = ColorUtils + 15;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 == 0) {
                        throw null;
                    }
                }
            });
        }
        int i3 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TermBottomSheetDialogFragment.FlutterError(this.FlutterError, dialogInterface);
                int i5 = ColorUtils + 5;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = WakelockPlusApi + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bottomSheetDialog2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCreate(p0);
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.ColorUtils = arguments.getString("BUNDLE_HTML");
                this.FlutterError = arguments.getString("BUNDLE_ID");
                int i3 = WakelockPlusApi + 117;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            return;
        }
        super.onCreate(p0);
        getArguments();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = BottomSheetTermBinding.IsEnabledMessage(p0, p1);
            Intrinsics.checkNotNullExpressionValue(FlutterError().getRoot(), "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = BottomSheetTermBinding.IsEnabledMessage(p0, p1);
        View root = FlutterError().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i3 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        this.ColorUtilsCompanion = null;
        if (i3 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(TermBottomSheetDialogFragment termBottomSheetDialogFragment, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 25;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(termBottomSheetDialogFragment, "");
        termBottomSheetDialogFragment.IsEnabledMessageCompanion = i;
        Unit unit = Unit.INSTANCE;
        int i5 = WakelockPlusApi + 49;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(TermBottomSheetDialogFragment termBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termBottomSheetDialogFragment, "");
        Function1<? super Boolean, Unit> function1 = termBottomSheetDialogFragment.IsEnabledMessage;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
            int i4 = WakelockPlusApiCompanion + 117;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
        termBottomSheetDialogFragment.dismiss();
    }

    private static final void IsEnabledMessage(TermBottomSheetDialogFragment termBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termBottomSheetDialogFragment, "");
        termBottomSheetDialogFragment.dismiss();
        Function1<? super Boolean, Unit> function1 = termBottomSheetDialogFragment.IsEnabledMessage;
        if (function1 != null) {
            int i4 = WakelockPlusApiCompanion + 19;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(Boolean.TRUE);
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 0;
        final TermBottomSheetDialogFragment termBottomSheetDialogFragment = (TermBottomSheetDialogFragment) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        Dialog dialog = termBottomSheetDialogFragment.getDialog();
        Object obj = null;
        if (dialog != null) {
            int i3 = WakelockPlusApi + 19;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            Window window = dialog.getWindow();
            if (window != null) {
                int i5 = WakelockPlusApi + 41;
                WakelockPlusApiCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    window.getAttributes();
                    obj.hashCode();
                    throw null;
                }
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.windowAnimations = br.com.xpinc.financecomponenents.R.style.FlutterError;
                }
            }
        }
        termBottomSheetDialogFragment.FlutterError().ColorUtils.setScrollChangeListener(new Function4() { // from class: br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                Unit unitFlutterError;
                int i6 = 2 % 2;
                int i7 = FlutterError + 3;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    unitFlutterError = TermBottomSheetDialogFragment.FlutterError(this.ColorUtilsCompanion, ((Integer) obj3).intValue());
                    int i8 = 27 / 0;
                } else {
                    unitFlutterError = TermBottomSheetDialogFragment.FlutterError(this.ColorUtilsCompanion, ((Integer) obj3).intValue());
                }
                int i9 = FlutterError + 89;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                return unitFlutterError;
            }
        });
        SomaButton somaButton = termBottomSheetDialogFragment.FlutterError().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        SomaButton somaButton2 = somaButton;
        Bundle arguments = termBottomSheetDialogFragment.getArguments();
        if (arguments != null) {
            int i6 = WakelockPlusApi + 83;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (!arguments.getBoolean("SHOW_BUTTON", true)) {
                int i8 = WakelockPlusApi + 103;
                WakelockPlusApiCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 3 % 2;
                }
                i = 8;
            }
        }
        somaButton2.setVisibility(i);
        termBottomSheetDialogFragment.FlutterError().FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i10 = 2 % 2;
                int i11 = ColorUtilsCompanion + 123;
                FlutterError = i11 % 128;
                if (i11 % 2 == 0) {
                    TermBottomSheetDialogFragment.ColorUtilsCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 898867886, new Object[]{this.ColorUtils, view2}, -898867885, UserContentController.AnonymousClass2.ColorUtilsCompanion());
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                TermBottomSheetDialogFragment.ColorUtilsCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 898867886, new Object[]{this.ColorUtils, view2}, -898867885, UserContentController.AnonymousClass2.ColorUtilsCompanion());
                int i12 = ColorUtilsCompanion + 87;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
            }
        });
        termBottomSheetDialogFragment.FlutterError().ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i10 = 2 % 2;
                int i11 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
                TermBottomSheetDialogFragment.ColorUtils(this.ColorUtilsCompanion, view2);
                if (i12 == 0) {
                    throw null;
                }
            }
        });
        String str = termBottomSheetDialogFragment.ColorUtils;
        if (str != null) {
            termBottomSheetDialogFragment.IsEnabledMessage(str);
            return null;
        }
        termBottomSheetDialogFragment.dismiss();
        Function1<? super Boolean, Unit> function1 = termBottomSheetDialogFragment.IsEnabledMessage;
        if (function1 != null) {
            int i10 = WakelockPlusApiCompanion + 81;
            WakelockPlusApi = i10 % 128;
            if (i10 % 2 != 0) {
                function1.invoke(Boolean.FALSE);
                obj.hashCode();
                throw null;
            }
            function1.invoke(Boolean.FALSE);
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TermBottomSheetDialogFragment termBottomSheetDialogFragment = (TermBottomSheetDialogFragment) objArr[0];
        DialogInterface dialogInterface = (DialogInterface) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(dialogInterface, "");
            super.onCancel(dialogInterface);
            Function1<? super Boolean, Unit> function1 = termBottomSheetDialogFragment.IsEnabledMessage;
            throw null;
        }
        Intrinsics.checkNotNullParameter(dialogInterface, "");
        super.onCancel(dialogInterface);
        Function1<? super Boolean, Unit> function12 = termBottomSheetDialogFragment.IsEnabledMessage;
        if (function12 != null) {
            function12.invoke(Boolean.FALSE);
            int i3 = WakelockPlusApi + 59;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        return null;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError().ColorUtils.loadDataWithBaseURL(null, p0, "text/html", "UTF-8", null);
            int i3 = 46 / 0;
        } else {
            FlutterError().ColorUtils.loadDataWithBaseURL(null, p0, "text/html", "UTF-8", null);
        }
        int i4 = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils(FragmentManager p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            isAdded();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (isAdded()) {
            return;
        }
        int i3 = WakelockPlusApi + 17;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        super.show(p0, "TermBottomSheetDialog");
        int i5 = WakelockPlusApiCompanion + 3;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TermBottomSheetDialogFragment termBottomSheetDialogFragment = (TermBottomSheetDialogFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessageCompanion(termBottomSheetDialogFragment, view);
        if (i3 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        ColorUtilsCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1679835402, new Object[]{this, p0, p1}, 1679835402, UserContentController.AnonymousClass2.ColorUtilsCompanion());
    }

    public final TermBottomSheetDialogFragment ColorUtils(Function1<? super Boolean, Unit> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage = p0;
        int i4 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return this;
        }
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface p0) {
        ColorUtilsCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1232446564, new Object[]{this, p0}, 1232446566, UserContentController.AnonymousClass2.ColorUtilsCompanion());
    }

    private static final void ColorUtils(TermBottomSheetDialogFragment termBottomSheetDialogFragment, DialogInterface dialogInterface) {
        ColorUtilsCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 1529095553, new Object[]{termBottomSheetDialogFragment, dialogInterface}, -1529095550, UserContentController.AnonymousClass2.ColorUtilsCompanion());
    }

    private static /* synthetic */ void FlutterError(TermBottomSheetDialogFragment termBottomSheetDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(termBottomSheetDialogFragment);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(termBottomSheetDialogFragment);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(TermBottomSheetDialogFragment termBottomSheetDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(termBottomSheetDialogFragment);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 23;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = Messages_gKt + 83;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit FlutterError(TermBottomSheetDialogFragment termBottomSheetDialogFragment, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 15;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return ColorUtils(termBottomSheetDialogFragment, i);
        }
        ColorUtils(termBottomSheetDialogFragment, i);
        throw null;
    }

    public static /* synthetic */ void ColorUtils(TermBottomSheetDialogFragment termBottomSheetDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(termBottomSheetDialogFragment, view);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(TermBottomSheetDialogFragment termBottomSheetDialogFragment, DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 1529095553, new Object[]{termBottomSheetDialogFragment, dialogInterface}, -1529095550, UserContentController.AnonymousClass2.ColorUtilsCompanion());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ColorUtilsCompanion(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 1529095553, new Object[]{termBottomSheetDialogFragment, dialogInterface}, -1529095550, UserContentController.AnonymousClass2.ColorUtilsCompanion());
        int i3 = WakelockPlusApiCompanion + 91;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }
}
