package br.com.xpinc.stock.widget.input.options;

import android.content.Context;
import android.content.DialogInterface;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.BottomSheetDialogOptionsBinding;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u001b\u0010\r\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bR\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\r\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u001c\u0010\u000f\u001a\u00020\u00178\u0000@\u0001X\u0080\u000e¢\u0006\f\n\u0004\b\r\u0010\u0018\"\u0004\b\t\u0010\u0019R\"\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0000@\u0001X\u0081\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\"\u0004\b\t\u0010\u000eR*\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001d8\u0000@\u0001X\u0081\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\"\u0004\b\n\u0010 R$\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\"8\u0000@\u0001X\u0081\u000e¢\u0006\f\n\u0004\b!\u0010#\"\u0004\b\u000f\u0010$"}, d2 = {"Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "FlutterError", "()V", "IsEnabledMessage", "IsEnabledMessageCompanion", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "ColorUtilsCompanion", "(Ljava/util/List;)V", "ColorUtils", "Landroid/content/Context;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Lbr/com/xpinc/stock/widget/databinding/BottomSheetDialogOptionsBinding;", "Lbr/com/xpinc/stock/widget/databinding/BottomSheetDialogOptionsBinding;", "Lbr/com/xpinc/stock/widget/input/options/BottomSheetOptionsAdapter;", "Lbr/com/xpinc/stock/widget/input/options/BottomSheetOptionsAdapter;", "", "Ljava/lang/String;", "(Ljava/lang/String;)V", "WakelockPlusApiCompanion", "Ljava/util/List;", "Messages_gKt", "Lkotlin/Function1;", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "ToggleMessage", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionsBottomSheetDialog {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private BottomSheetOptionsAdapter ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private BottomSheetDialogOptionsBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private BottomSheetDialog IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Function0<Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Function1<? super BottomSheetOption, Unit> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private List<BottomSheetOption> Messages_gKt;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = (~(i8 | i4)) | i7;
        int i10 = (~(i7 | (~i4) | i3)) | (~(i8 | i7 | i4));
        int i11 = (~(i4 | i3)) | (~(i | i3));
        int i12 = i + i3 + i6 + ((-1520811122) * i5) + (1880343047 * i2);
        int i13 = i12 * i12;
        int i14 = (((-88056299) * i) - 1254686720) + (875799021 * i3) + ((-481927660) * i9) + (i10 * 481927660) + (481927660 * i11) + (393871360 * i6) + ((-206831616) * i5) + (408289280 * i2) + ((-683737088) * i13);
        int i15 = ((i * (-660833811)) - 1995073173) + (i3 * (-660833531)) + (i9 * (-140)) + (i10 * 140) + (i11 * 140) + (i6 * (-660833671)) + (i5 * 644061726) + (i2 * (-2012083377)) + (i13 * (-1027145728));
        return i14 + ((i15 * i15) * 814809088) != 1 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public OptionsBottomSheetDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
        this.ColorUtils = new String();
        this.Messages_gKt = CollectionsKt.emptyList();
    }

    public static final /* synthetic */ void IsEnabledMessage(OptionsBottomSheetDialog optionsBottomSheetDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        optionsBottomSheetDialog.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 121;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApi = i2 % 128;
        BottomSheetDialog bottomSheetDialog = null;
        if (i2 % 2 != 0) {
            this.FlutterError = BottomSheetDialogOptionsBinding.FlutterError(ContextExtensionKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
            bottomSheetDialog.hashCode();
            throw null;
        }
        BottomSheetDialogOptionsBinding bottomSheetDialogOptionsBindingFlutterError = BottomSheetDialogOptionsBinding.FlutterError(ContextExtensionKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
        this.FlutterError = bottomSheetDialogOptionsBindingFlutterError;
        if (bottomSheetDialogOptionsBindingFlutterError == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetDialogOptionsBindingFlutterError = null;
        }
        bottomSheetDialogOptionsBindingFlutterError.ColorUtils.setText(this.ColorUtils);
        Context context = this.IsEnabledMessageCompanion;
        BottomSheetDialog bottomSheetDialog2 = new BottomSheetDialog(context, ContextExtensionKt.ColorUtilsCompanion(context, R.attr.Messages_gKt).resourceId);
        this.IsEnabledMessage = bottomSheetDialog2;
        bottomSheetDialog2.setCancelable(true);
        BottomSheetDialog bottomSheetDialog3 = this.IsEnabledMessage;
        if (bottomSheetDialog3 == null) {
            int i3 = Messages_gKt + 31;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetDialog3 = null;
        }
        BottomSheetDialogOptionsBinding bottomSheetDialogOptionsBinding = this.FlutterError;
        if (bottomSheetDialogOptionsBinding == null) {
            int i5 = WakelockPlusApi + 77;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetDialogOptionsBinding = null;
        }
        bottomSheetDialog3.setContentView(bottomSheetDialogOptionsBinding.getRoot());
        BottomSheetDialog bottomSheetDialog4 = this.IsEnabledMessage;
        if (bottomSheetDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            bottomSheetDialog = bottomSheetDialog4;
        }
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.stock.widget.input.options.OptionsBottomSheetDialog$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 7;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    OptionsBottomSheetDialog.ColorUtils(this.IsEnabledMessageCompanion);
                    throw null;
                }
                OptionsBottomSheetDialog.ColorUtils(this.IsEnabledMessageCompanion);
                int i9 = ColorUtilsCompanion + 53;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
            }
        });
    }

    private static final void IsEnabledMessageCompanion(OptionsBottomSheetDialog optionsBottomSheetDialog) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(optionsBottomSheetDialog, "");
        Function0<Unit> function0 = optionsBottomSheetDialog.WakelockPlusApiCompanion;
        if (function0 != null) {
            int i2 = Messages_gKt + 51;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
            int i4 = WakelockPlusApi + 101;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 2;
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        OptionsBottomSheetDialog optionsBottomSheetDialog = (OptionsBottomSheetDialog) objArr[0];
        BottomSheetOption bottomSheetOption = (BottomSheetOption) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(optionsBottomSheetDialog, "");
        Intrinsics.checkNotNullParameter(bottomSheetOption, "");
        Function1<? super BottomSheetOption, Unit> function1 = optionsBottomSheetDialog.ToggleMessage;
        if (function1 != null) {
            int i2 = WakelockPlusApi + 63;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(bottomSheetOption);
            int i4 = Messages_gKt + 17;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
        BottomSheetDialog bottomSheetDialog = optionsBottomSheetDialog.IsEnabledMessage;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = WakelockPlusApi + 101;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            bottomSheetDialog = null;
        }
        bottomSheetDialog.dismiss();
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final OptionsBottomSheetDialog optionsBottomSheetDialog = (OptionsBottomSheetDialog) objArr[0];
        int i = 2 % 2;
        BottomSheetOptionsAdapter bottomSheetOptionsAdapter = new BottomSheetOptionsAdapter(optionsBottomSheetDialog.Messages_gKt);
        optionsBottomSheetDialog.ColorUtilsCompanion = bottomSheetOptionsAdapter;
        bottomSheetOptionsAdapter.FlutterError(new Function1() { // from class: br.com.xpinc.stock.widget.input.options.OptionsBottomSheetDialog$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 29;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = OptionsBottomSheetDialog.ColorUtils(this.IsEnabledMessage, (BottomSheetOption) obj);
                int i5 = ColorUtils + 71;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        BottomSheetDialogOptionsBinding bottomSheetDialogOptionsBinding = optionsBottomSheetDialog.FlutterError;
        if (bottomSheetDialogOptionsBinding == null) {
            int i2 = Messages_gKt + 55;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetDialogOptionsBinding = null;
        }
        RecyclerView recyclerView = bottomSheetDialogOptionsBinding.IsEnabledMessage;
        BottomSheetOptionsAdapter bottomSheetOptionsAdapter2 = optionsBottomSheetDialog.ColorUtilsCompanion;
        if (bottomSheetOptionsAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 9;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            bottomSheetOptionsAdapter2 = null;
        }
        recyclerView.setAdapter(bottomSheetOptionsAdapter2);
        return null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
            int iFlutterError2 = PdfViewerRepositoryImpl.FlutterError();
            ColorUtils(191221497, PdfViewerRepositoryImpl.FlutterError(), -191221497, iFlutterError, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, iFlutterError2);
            return;
        }
        FlutterError();
        int iFlutterError3 = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError4 = PdfViewerRepositoryImpl.FlutterError();
        ColorUtils(191221497, PdfViewerRepositoryImpl.FlutterError(), -191221497, iFlutterError3, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, iFlutterError4);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(List<BottomSheetOption> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        BottomSheetOptionsAdapter bottomSheetOptionsAdapter = this.ColorUtilsCompanion;
        if (bottomSheetOptionsAdapter == null) {
            int i4 = Messages_gKt + 31;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetOptionsAdapter = null;
        }
        bottomSheetOptionsAdapter.ColorUtilsCompanion(p0);
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 89;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        BottomSheetDialog bottomSheetDialog = this.IsEnabledMessage;
        if (bottomSheetDialog == null) {
            int i5 = i2 + 79;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.show();
        int i7 = WakelockPlusApi + 101;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0007\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0004\b\u0007\u0010\u0012J\r\u0010\u000b\u001a\u00020\u0013¢\u0006\u0004\b\u000b\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog$Builder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog$Builder;", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "IsEnabledMessageCompanion", "(Ljava/util/List;)Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog$Builder;", "Lkotlin/Function1;", "", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog$Builder;", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog$Builder;", "Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog;", "()Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog;", "FlutterError", "Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final OptionsBottomSheetDialog ColorUtils;

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "");
            this.ColorUtils = new OptionsBottomSheetDialog(context);
        }

        public final Builder ColorUtils(String p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.IsEnabledMessage(p0);
            int i4 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return this;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Builder IsEnabledMessageCompanion(List<BottomSheetOption> p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.IsEnabledMessage(p0);
            int i4 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public final Builder ColorUtilsCompanion(Function1<? super BottomSheetOption, Unit> p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.ColorUtils.IsEnabledMessageCompanion(p0);
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.IsEnabledMessageCompanion(p0);
            int i3 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        public final Builder ColorUtils(Function0<Unit> p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.ColorUtils(p0);
            int i4 = IsEnabledMessage + 73;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 / 0;
            }
            return this;
        }

        public final OptionsBottomSheetDialog IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            OptionsBottomSheetDialog.IsEnabledMessage(this.ColorUtils);
            OptionsBottomSheetDialog optionsBottomSheetDialog = this.ColorUtils;
            int i4 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return optionsBottomSheetDialog;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void IsEnabledMessage(List<BottomSheetOption> list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.Messages_gKt = list;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion = function0;
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
    }

    public final void IsEnabledMessageCompanion(Function1<? super BottomSheetOption, Unit> function1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.ToggleMessage = function1;
        int i5 = i3 + 89;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(OptionsBottomSheetDialog optionsBottomSheetDialog, BottomSheetOption bottomSheetOption) {
        Object[] objArr = {optionsBottomSheetDialog, bottomSheetOption};
        return (Unit) ColorUtils(-795028957, PdfViewerRepositoryImpl.FlutterError(), 795028958, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), objArr, PdfViewerRepositoryImpl.FlutterError());
    }

    private final void IsEnabledMessage() {
        int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError2 = PdfViewerRepositoryImpl.FlutterError();
        ColorUtils(191221497, PdfViewerRepositoryImpl.FlutterError(), -191221497, iFlutterError, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, iFlutterError2);
    }

    public static /* synthetic */ Unit ColorUtils(OptionsBottomSheetDialog optionsBottomSheetDialog, BottomSheetOption bottomSheetOption) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
            int iFlutterError2 = PdfViewerRepositoryImpl.FlutterError();
            throw null;
        }
        int iFlutterError3 = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError4 = PdfViewerRepositoryImpl.FlutterError();
        Unit unit = (Unit) ColorUtils(-795028957, PdfViewerRepositoryImpl.FlutterError(), 795028958, iFlutterError3, PdfViewerRepositoryImpl.FlutterError(), new Object[]{optionsBottomSheetDialog, bottomSheetOption}, iFlutterError4);
        int i3 = Messages_gKt + 107;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 84 / 0;
        }
        return unit;
    }

    public static /* synthetic */ void ColorUtils(OptionsBottomSheetDialog optionsBottomSheetDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(optionsBottomSheetDialog);
        int i4 = Messages_gKt + 75;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
    }
}
