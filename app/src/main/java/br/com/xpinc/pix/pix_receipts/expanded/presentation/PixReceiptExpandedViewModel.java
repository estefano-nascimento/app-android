package br.com.xpinc.pix.pix_receipts.expanded.presentation;

import androidx.view.ViewModelKt;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptState;
import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractor;
import br.com.xpinc.pix.pix_receipts.base.domain.model.ReceiptInformation;
import br.com.xpinc.pix.pix_receipts.base.presentation.IPixReceiptUIModel;
import br.com.xpinc.pix.pix_receipts.expanded.domain.IPixReceiptExpandedAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0010\u0018\u0000 '2\u00020\u0001:\u0001'BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0016\u0010!\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010$R\u0016\u0010&\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedViewModel;", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptViewModel;", "Lbr/com/xpinc/pix/pix_receipts/base/domain/IPixReceiptInteractor;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "p2", "Lbr/com/xpinc/pix/pix_receipts/base/presentation/IPixReceiptUIModel;", "p3", "Lbr/com/xpinc/pix/pix_receipts/expanded/domain/IPixReceiptExpandedAnalytics;", "p4", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/ReceiptInformation;", "p5", "", "p6", "<init>", "(Lbr/com/xpinc/pix/pix_receipts/base/domain/IPixReceiptInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;Lbr/com/xpinc/pix/pix_receipts/base/presentation/IPixReceiptUIModel;Lbr/com/xpinc/pix/pix_receipts/expanded/domain/IPixReceiptExpandedAnalytics;Lbr/com/xpinc/pix/pix_receipts/base/domain/model/ReceiptInformation;Ljava/lang/String;)V", "", "onCreate", "()V", "IsEnabledMessage", "WakelockPlusApiCompanion", "", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)V", "FlutterError", "Lbr/com/xpinc/pix/pix_receipts/base/domain/IPixReceiptInteractor;", "ColorUtilsCompanion", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "ColorUtils", "ToggleMessage", "Lbr/com/xpinc/pix/pix_receipts/base/presentation/IPixReceiptUIModel;", "Lbr/com/xpinc/pix/pix_receipts/expanded/domain/IPixReceiptExpandedAnalytics;", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/ReceiptInformation;", "Ljava/lang/String;", "ToggleMessageCompanion", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixReceiptExpandedViewModel extends BaseExpandedReceiptViewModel {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IPixReceiptExpandedAnalytics FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IPixReceiptInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ReceiptInformation ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final DispatcherFacade ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IPixReceiptUIModel IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    public static final /* synthetic */ IPixReceiptInteractor ColorUtils(PixReceiptExpandedViewModel pixReceiptExpandedViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 37;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        IPixReceiptInteractor iPixReceiptInteractor = pixReceiptExpandedViewModel.ColorUtilsCompanion;
        int i5 = i3 + 75;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return iPixReceiptInteractor;
    }

    public static final /* synthetic */ IReporter ColorUtilsCompanion(PixReceiptExpandedViewModel pixReceiptExpandedViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        IReporter iReporter = pixReceiptExpandedViewModel.IsEnabledMessageCompanion;
        int i5 = i3 + 105;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return iReporter;
    }

    public static final /* synthetic */ String FlutterError(PixReceiptExpandedViewModel pixReceiptExpandedViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = pixReceiptExpandedViewModel.ToggleMessageCompanion;
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        return str;
    }

    public static final /* synthetic */ DispatcherFacade IsEnabledMessage(PixReceiptExpandedViewModel pixReceiptExpandedViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 49;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        DispatcherFacade dispatcherFacade = pixReceiptExpandedViewModel.ColorUtils;
        int i5 = i2 + 37;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return dispatcherFacade;
    }

    public static final /* synthetic */ IPixReceiptUIModel IsEnabledMessageCompanion(PixReceiptExpandedViewModel pixReceiptExpandedViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IPixReceiptUIModel iPixReceiptUIModel = pixReceiptExpandedViewModel.IsEnabledMessage;
        if (i3 != 0) {
            return iPixReceiptUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Inject
    public PixReceiptExpandedViewModel(IPixReceiptInteractor iPixReceiptInteractor, IReporter iReporter, DispatcherFacade dispatcherFacade, IPixReceiptUIModel iPixReceiptUIModel, IPixReceiptExpandedAnalytics iPixReceiptExpandedAnalytics, ReceiptInformation receiptInformation, String str) {
        Intrinsics.checkNotNullParameter(iPixReceiptInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(dispatcherFacade, "");
        Intrinsics.checkNotNullParameter(iPixReceiptUIModel, "");
        Intrinsics.checkNotNullParameter(iPixReceiptExpandedAnalytics, "");
        this.ColorUtilsCompanion = iPixReceiptInteractor;
        this.IsEnabledMessageCompanion = iReporter;
        this.ColorUtils = dispatcherFacade;
        this.IsEnabledMessage = iPixReceiptUIModel;
        this.FlutterError = iPixReceiptExpandedAnalytics;
        this.ToggleMessage = receiptInformation;
        this.ToggleMessageCompanion = str;
    }

    /* JADX INFO: renamed from: br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedViewModel$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedViewModel$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.IsEnabledMessageCompanion();
        if (this.ToggleMessage == null) {
            IsEnabledMessage();
            return;
        }
        ToggleMessage().setValue(new BaseExpandedReceiptState.PopulateView(this.ToggleMessage.getPixReceipt()));
        WakelockPlusApi().setValue(0);
        if (!(!this.ToggleMessage.getStartsReceiptShared())) {
            WakelockPlusApiCompanion();
            int i4 = Messages_gKt + 97;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(ViewModelKt.getViewModelScope(this), null, null, new PixReceiptExpandedViewModel$getPixPaymentReceipt$1(this, null), 3, null);
        int i2 = Messages_gKt + 41;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 79 / 0;
        }
    }

    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        this.FlutterError.FlutterError();
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(ViewModelKt.getViewModelScope(this), null, null, new PixReceiptExpandedViewModel$onShareClicked$1(this, null), 3, null);
        int i2 = Messages_gKt + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptViewModel
    public final void IsEnabledMessageCompanion(Throwable p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.FlutterError(p0);
        ToggleMessage().setValue(BaseExpandedReceiptState.ShowShareReceiptError.INSTANCE);
        int i4 = Messages_gKt + 89;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }
}
