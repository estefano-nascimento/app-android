package br.com.xpinc.stock.widget.overview;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.riskgenius.library.R;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.OverviewDialogBinding;
import br.com.xpinc.stock.widget.overview.model.OverviewInfoView;
import br.com.xpinc.stock.widget.overview.model.OverviewItem;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\rR$\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00128\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\"\u0004\b\f\u0010\u0015R$\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00128\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0014\"\u0004\b\u0011\u0010\u0015R\u001c\u0010\f\u001a\u00020\u00108\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000f\u001a\u00020\u001a8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\"\u0004\b\f\u0010\u001dR\u001c\u0010\u0018\u001a\u00020\u001a8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u001c\"\u0004\b\u000f\u0010\u001dR\u001e\u0010!\u001a\u0004\u0018\u00010\u001e8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\f\u0010\u001f\"\u0004\b\f\u0010 R\"\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010$\"\u0004\b\u000f\u0010%R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u000f\u0010'"}, d2 = {"Lbr/com/xpinc/stock/widget/overview/Overview;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Landroid/content/Context;", "p0", "", "p1", "<init>", "(Landroid/content/Context;I)V", "Landroid/os/Bundle;", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtilsCompanion", "()V", "ColorUtils", "IsEnabledMessageCompanion", "", "FlutterError", "Lkotlin/Function0;", "ToggleMessage", "Lkotlin/jvm/functions/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "WakelockPlusApi", "Z", "IsEnabledMessage", "(Z)V", "", "ToggleMessageCompanion", "Ljava/lang/String;", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "(Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;)V", "WakelockPlusApiCompanion", "", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "Ljava/util/List;", "(Ljava/util/List;)V", "Lbr/com/xpinc/stock/widget/databinding/OverviewDialogBinding;", "Lbr/com/xpinc/stock/widget/databinding/OverviewDialogBinding;", "Messages_gKt", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Overview extends BottomSheetDialog {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<OverviewItem> WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private OverviewInfoView WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;
    private String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private OverviewDialogBinding Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Function0<Unit> FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Function0<Unit> ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = (~((~i3) | i6)) | i;
        int i8 = ~i;
        int i9 = (~(i8 | i6)) | (~(i8 | i3)) | (~(i6 | i3));
        int i10 = (~(i3 | (~i6))) | i8;
        int i11 = i + i6 + i4 + ((-2137991558) * i2) + (111092868 * i5);
        int i12 = i11 * i11;
        int i13 = (((-431794203) * i) - 566755328) + (427185167 * i6) + (i7 * 1717982222) + (1717982222 * i9) + ((-1717982222) * i10) + ((-1290797056) * i4) + ((-1247805440) * i2) + ((-1807745024) * i5) + ((-591921152) * i12);
        int i14 = (i * (-1469267343)) + 1003592187 + (i6 * (-1469268429)) + (i7 * (-362)) + (i9 * (-362)) + (i10 * 362) + (i4 * (-1469268067)) + (i2 * 1951436498) + (i5 * (-746069772)) + (i12 * (-1529348096));
        int i15 = i13 + (i14 * i14 * 1762131968);
        return i15 != 1 ? i15 != 2 ? FlutterError(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Overview(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = "";
        this.IsEnabledMessage = "";
        this.WakelockPlusApi = CollectionsKt.emptyList();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        Object obj = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.IEngagementSignalsCallback, (ViewGroup) null);
        this.Messages_gKt = OverviewDialogBinding.IsEnabledMessageCompanion(viewInflate);
        setDismissWithAnimation(true);
        setCancelable(this.ColorUtilsCompanion);
        setContentView(viewInflate);
        ColorUtilsCompanion(new Object[]{this}, 1656266579, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1656266579);
        int i4 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(Overview overview) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(overview, "");
            Function0<Unit> function0 = overview.ColorUtils;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(overview, "");
        Function0<Unit> function02 = overview.ColorUtils;
        if (function02 != null) {
            function02.invoke();
            int i3 = WakelockPlusApiCompanion + 29;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final Overview overview = (Overview) objArr[0];
        int i = 2 % 2;
        OverviewDialogBinding overviewDialogBinding = overview.Messages_gKt;
        Object obj = null;
        if (overviewDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            overviewDialogBinding = null;
        }
        overviewDialogBinding.WakelockPlusApiCompanion.setText(overview.IsEnabledMessageCompanion);
        OverviewDialogBinding overviewDialogBinding2 = overview.Messages_gKt;
        if (overviewDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            overviewDialogBinding2 = null;
        }
        overviewDialogBinding2.ToggleMessage.setAdapter(new OverviewAdapter(overview.WakelockPlusApi));
        OverviewDialogBinding overviewDialogBinding3 = overview.Messages_gKt;
        if (overviewDialogBinding3 == null) {
            int i2 = WakelockPlusApiCompanion + 5;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            overviewDialogBinding3 = null;
        }
        overviewDialogBinding3.ColorUtils.setText(overview.IsEnabledMessage);
        OverviewDialogBinding overviewDialogBinding4 = overview.Messages_gKt;
        if (overviewDialogBinding4 == null) {
            int i3 = WakelockPlusApiCompanion + 47;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            overviewDialogBinding4 = null;
        }
        overviewDialogBinding4.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.overview.Overview$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 69;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Overview.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                int i7 = FlutterError + 63;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        OverviewInfoView overviewInfoView = overview.WakelockPlusApiCompanion;
        if (overviewInfoView != null) {
            int i4 = WakelockPlusApiCompanion + 61;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            OverviewDialogBinding overviewDialogBinding5 = overview.Messages_gKt;
            if (overviewDialogBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                overviewDialogBinding5 = null;
            }
            SomaDialog somaDialog = overviewDialogBinding5.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(somaDialog, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaDialog}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            OverviewDialogBinding overviewDialogBinding6 = overview.Messages_gKt;
            if (overviewDialogBinding6 == null) {
                int i6 = WakelockPlusApiCompanion + 99;
                Messages_gKt = i6 % 128;
                if (i6 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i7 = 19 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                overviewDialogBinding6 = null;
            }
            overviewDialogBinding6.IsEnabledMessage.setInfoIcon(overviewInfoView.getIconResource());
            OverviewDialogBinding overviewDialogBinding7 = overview.Messages_gKt;
            if (overviewDialogBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                overviewDialogBinding7 = null;
            }
            SomaDialog somaDialog2 = overviewDialogBinding7.IsEnabledMessage;
            Context context = overview.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            somaDialog2.setInfoIconColor(ContextExtensionKt.IsEnabledMessageCompanion(context, overviewInfoView.getIconColorResource()));
            OverviewDialogBinding overviewDialogBinding8 = overview.Messages_gKt;
            if (overviewDialogBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                overviewDialogBinding8 = null;
            }
            overviewDialogBinding8.IsEnabledMessage.setMessage(overview.getContext().getResources().getString(overviewInfoView.getMessageResource()));
            OverviewDialogBinding overviewDialogBinding9 = overview.Messages_gKt;
            if (overviewDialogBinding9 == null) {
                int i8 = WakelockPlusApiCompanion + 75;
                Messages_gKt = i8 % 128;
                if (i8 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    obj.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                overviewDialogBinding9 = null;
            }
            overviewDialogBinding9.IsEnabledMessage.setTitle(overview.getContext().getResources().getString(overviewInfoView.getTitleResource()));
        } else {
            OverviewDialogBinding overviewDialogBinding10 = overview.Messages_gKt;
            if (overviewDialogBinding10 == null) {
                int i9 = WakelockPlusApiCompanion + 99;
                Messages_gKt = i9 % 128;
                int i10 = i9 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                overviewDialogBinding10 = null;
            }
            SomaDialog somaDialog3 = overviewDialogBinding10.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(somaDialog3, "");
            ExtentionsKt.FlutterError(somaDialog3);
        }
        OverviewDialogBinding overviewDialogBinding11 = overview.Messages_gKt;
        if (overviewDialogBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            overviewDialogBinding11 = null;
        }
        overviewDialogBinding11.ColorUtilsCompanion.setHapticFeedbackEnabled(true);
        OverviewDialogBinding overviewDialogBinding12 = overview.Messages_gKt;
        if (overviewDialogBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            overviewDialogBinding12 = null;
        }
        overviewDialogBinding12.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.overview.Overview$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = 2 % 2;
                int i12 = ColorUtilsCompanion + 21;
                FlutterError = i12 % 128;
                Object obj2 = null;
                if (i12 % 2 != 0) {
                    Overview.ColorUtilsCompanion(new Object[]{this.IsEnabledMessageCompanion, view}, -903122644, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 903122645);
                    obj2.hashCode();
                    throw null;
                }
                Overview.ColorUtilsCompanion(new Object[]{this.IsEnabledMessageCompanion, view}, -903122644, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 903122645);
                int i13 = ColorUtilsCompanion + 41;
                FlutterError = i13 % 128;
                if (i13 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        });
        return null;
    }

    private static final void ColorUtils(Overview overview) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(overview, "");
            Function0<Unit> function0 = overview.FlutterError;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(overview, "");
        Function0<Unit> function02 = overview.FlutterError;
        if (function02 != null) {
            int i3 = Messages_gKt + 69;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            function02.invoke();
            int i5 = WakelockPlusApiCompanion + 29;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
        }
        overview.ColorUtils();
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        dismiss();
        if (i3 != 0) {
            throw null;
        }
        int i4 = Messages_gKt + 53;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        OverviewDialogBinding overviewDialogBinding = this.Messages_gKt;
        if (overviewDialogBinding == null) {
            int i2 = WakelockPlusApiCompanion + 5;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 7 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            int i4 = Messages_gKt + 33;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            overviewDialogBinding = null;
        }
        overviewDialogBinding.ColorUtils.setLoading(true);
        FlutterError();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void FlutterError() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.overview.Overview.WakelockPlusApiCompanion
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.overview.Overview.Messages_gKt = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L17
            br.com.xpinc.stock.widget.databinding.OverviewDialogBinding r1 = r4.Messages_gKt
            r3 = 14
            int r3 = r3 / r2
            if (r1 != 0) goto L2a
            goto L1b
        L17:
            br.com.xpinc.stock.widget.databinding.OverviewDialogBinding r1 = r4.Messages_gKt
            if (r1 != 0) goto L2a
        L1b:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.stock.widget.overview.Overview.WakelockPlusApiCompanion
            int r1 = r1 + 23
            int r3 = r1 % 128
            br.com.xpinc.stock.widget.overview.Overview.Messages_gKt = r3
            int r1 = r1 % r0
            r1 = 0
        L2a:
            com.xpinc.soma.buttons.SomaLoadingButton r0 = r1.ColorUtils
            r0.setEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.overview.Overview.FlutterError():void");
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\t\u0010\u000bJ\u001b\u0010\u0007\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0007\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\t\u001a\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\t\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/widget/overview/Overview$Builder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/stock/widget/overview/Overview$Builder;", "IsEnabledMessage", "", "()Lbr/com/xpinc/stock/widget/overview/Overview$Builder;", "", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "(Ljava/util/List;)Lbr/com/xpinc/stock/widget/overview/Overview$Builder;", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "ColorUtils", "(Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;)Lbr/com/xpinc/stock/widget/overview/Overview$Builder;", "Lkotlin/Function0;", "", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function0;)Lbr/com/xpinc/stock/widget/overview/Overview$Builder;", "Lbr/com/xpinc/stock/widget/overview/Overview;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/widget/overview/Overview;", "Lbr/com/xpinc/stock/widget/overview/Overview;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Overview ColorUtilsCompanion;

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "");
            this.ColorUtilsCompanion = new Overview(context, br.com.xpinc.stock.widget.R.style.ToggleMessage);
        }

        public final Builder FlutterError(String p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
                return this;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
            throw null;
        }

        public final Builder IsEnabledMessage(String p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
            int i4 = IsEnabledMessage + 41;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 59 / 0;
            }
            return this;
        }

        public final Builder IsEnabledMessage() {
            Overview overview;
            boolean z;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                overview = this.ColorUtilsCompanion;
                z = false;
            } else {
                overview = this.ColorUtilsCompanion;
                z = true;
            }
            overview.IsEnabledMessage(z);
            int i3 = ColorUtilsCompanion + 87;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        public final Builder FlutterError(List<OverviewItem> p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
                int i3 = 43 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
            }
            int i4 = IsEnabledMessage + 23;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return this;
            }
            throw null;
        }

        public final Builder ColorUtils(OverviewInfoView p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
            int i4 = IsEnabledMessage + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(Function0<Unit> p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Overview.ColorUtilsCompanion(new Object[]{this.ColorUtilsCompanion, p0}, 413106574, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -413106572);
            int i4 = ColorUtilsCompanion + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public final Builder IsEnabledMessage(Function0<Unit> p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                this.ColorUtilsCompanion.FlutterError(p0);
                throw null;
            }
            this.ColorUtilsCompanion.FlutterError(p0);
            int i3 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return this;
            }
            throw null;
        }

        public final Overview ColorUtilsCompanion() {
            Overview overview;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                overview = this.ColorUtilsCompanion;
                int i4 = 18 / 0;
            } else {
                overview = this.ColorUtilsCompanion;
            }
            int i5 = i3 + 61;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 65 / 0;
            }
            return overview;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Overview overview = (Overview) objArr[0];
        Function0<Unit> function0 = (Function0) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 63;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        overview.FlutterError = function0;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 47;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Overview overview = (Overview) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(overview, view);
        if (i3 == 0) {
            return null;
        }
        int i4 = 62 / 0;
        return null;
    }

    private void ColorUtilsCompanion() {
        ColorUtilsCompanion(new Object[]{this}, 1656266579, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1656266579);
    }

    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
        int i4 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 119;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtils = function0;
        int i5 = i2 + 63;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void ColorUtilsCompanion(Function0<Unit> function0) {
        ColorUtilsCompanion(new Object[]{this, function0}, 413106574, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -413106572);
    }

    public final void IsEnabledMessageCompanion(List<OverviewItem> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.WakelockPlusApi = list;
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        int i5 = Messages_gKt + 53;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void ColorUtilsCompanion(OverviewInfoView overviewInfoView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 25;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApiCompanion = overviewInfoView;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 27;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
    }

    public final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.ColorUtilsCompanion = true;
        int i5 = i3 + 49;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = str;
        int i4 = WakelockPlusApiCompanion + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void IsEnabledMessageCompanion(Overview overview, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtils(overview);
                Callback.onClick_exit();
                throw null;
            }
            ColorUtils(overview);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 59;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(Overview overview, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(overview);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 15;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Overview overview, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(overview, view);
        int i4 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
    }
}
