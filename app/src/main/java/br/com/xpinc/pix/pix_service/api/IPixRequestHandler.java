package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.pix.pix_service.model.ActionResponse;
import br.com.xpinc.pix.pix_service.model.PixKeyResponse;
import br.com.xpinc.pix.pix_service.model.PixReceiptResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse;
import br.com.xpinc.pix.pix_service.model.QrCodeDataResponse;
import br.com.xpinc.pix.pix_service.model.TransferPixKeyResponse;
import br.com.xpinc.pix.pix_service.model.TwoFactorCodeValidationResponse;
import br.com.xpinc.pix.pix_service.model.UserBalanceResponse;
import br.com.xpinc.pix.pix_service.model.ValidationResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001:\u0001\u0019J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002H¦@¢\u0006\u0004\b\u0015\u0010\u0005J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00180\u00022\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u000f\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "", "", "Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p0", "Lbr/com/xpinc/pix/pix_service/model/PixReceiptResponse;", "FlutterError", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p1", "p2", "Lbr/com/xpinc/pix/pix_service/model/QrCodeDataResponse;", "IsEnabledMessage", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p3", "p4", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawPlacesResponse;", "ColorUtilsCompanion", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawStateResponse;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawCityResponse;", "PixRequestHandler"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IPixRequestHandler {
    Object ColorUtils(Continuation<? super List<PixKeyResponse>> continuation);

    Object ColorUtilsCompanion(String str, boolean z, boolean z2, String str2, String str3, Continuation<? super List<PixWithdrawPlacesResponse>> continuation);

    Object ColorUtilsCompanion(Continuation<? super List<PixWithdrawStateResponse>> continuation);

    Object FlutterError(String str, Continuation<? super PixReceiptResponse> continuation);

    Object IsEnabledMessage(Double d, String str, String str2, Continuation<? super QrCodeDataResponse> continuation);

    Object IsEnabledMessage(String str, Continuation<? super List<PixWithdrawCityResponse>> continuation);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 S2\u00020\u0001:\u0001SB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\rJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\nH\u0096@¢\u0006\u0004\b\u0012\u0010\rJ\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0014\u0010\rJ\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0017\u0010\rJ\u0018\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u0019\u0010\rJ \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\rJ\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b\u001f\u0010\rJ\u0018\u0010 \u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b \u0010\rJ\u0018\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020!H\u0096@¢\u0006\u0004\b\"\u0010\rJ\u0010\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b$\u0010\rJ\u0018\u0010&\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020%H\u0096@¢\u0006\u0004\b&\u0010\rJ\"\u0010'\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001aH\u0096@¢\u0006\u0004\b'\u0010\rJ\u0018\u0010(\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b(\u0010\rJ \u0010)\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b)\u0010\rJ\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\nH\u0096@¢\u0006\u0004\b+\u0010\rJ\u0018\u0010-\u001a\u00020,2\u0006\u0010\u0003\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b-\u0010.J*\u0010'\u001a\u0002002\b\u0010\u0003\u001a\u0004\u0018\u00010/2\u0006\u0010\u0005\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b'\u00101J\u0018\u00103\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b3\u0010\rJ\u0018\u00105\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b5\u0010\rJ\u0010\u00107\u001a\u000206H\u0096@¢\u0006\u0004\b7\u0010\rJ\u0010\u00108\u001a\u000206H\u0096@¢\u0006\u0004\b8\u0010\rJ\u0018\u0010;\u001a\u00020:2\u0006\u0010\u0003\u001a\u000209H\u0096@¢\u0006\u0004\b;\u0010\rJ \u0010-\u001a\u00020=2\u0006\u0010\u0003\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020<H\u0096@¢\u0006\u0004\b-\u0010\rJ\u0018\u0010?\u001a\u00020>2\u0006\u0010\u0003\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b?\u0010\rJ>\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\n2\u0006\u0010\u0003\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020@2\u0006\u0010\u0007\u001a\u00020@2\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001aH\u0096@¢\u0006\u0004\bD\u0010EJ\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020F0\nH\u0096@¢\u0006\u0004\bD\u0010\rJ\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020G0\n2\u0006\u0010\u0003\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b'\u0010.J\u0010\u0010I\u001a\u00020HH\u0096@¢\u0006\u0004\bI\u0010\rJ\u0018\u0010L\u001a\u00020K2\u0006\u0010\u0003\u001a\u00020JH\u0096@¢\u0006\u0004\bL\u0010\rJ\u0018\u0010O\u001a\u00020N2\u0006\u0010\u0003\u001a\u00020MH\u0096@¢\u0006\u0004\bO\u0010\rR\u0014\u0010L\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010PR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010QR\u0014\u0010D\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010R"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler$PixRequestHandler;", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "Lbr/com/xpinc/pix/pix_service/api/PixService;", "p0", "Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;", "p1", "Lkotlinx/coroutines/CoroutineDispatcher;", "p2", "<init>", "(Lbr/com/xpinc/pix/pix_service/api/PixService;Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "Lbr/com/xpinc/pix/pix_service/model/KeyOption;", "ICustomTabsCallbackStub", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/DeleteKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/ActionResponse;", "WakelockPlusApiCodec", "Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", "ColorUtils", "Lbr/com/xpinc/pix/pix_service/model/TwoFactorRequest;", "ICustomTabsServiceDefault", "Lbr/com/xpinc/pix/pix_service/model/ValidateCodeRequest;", "Lbr/com/xpinc/pix/pix_service/model/TwoFactorCodeValidationResponse;", "ICustomTabsServiceStub", "Lbr/com/xpinc/pix/pix_service/model/ClaimPixKeyRequest;", "Messages_gKt", "", "Lbr/com/xpinc/pix/pix_service/model/KeyUserDataInfoResponse;", "ArtificialStackFrames", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionValidationRequest;", "Lbr/com/xpinc/pix/pix_service/model/ValidationResponse;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionSecondValidationRequest;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/pix/pix_service/model/UserBalanceResponse;", "ICustomTabsService", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderRequest;", "ICustomTabsCallbackStubProxy", "IsEnabledMessage", "WakelockPlusApi", "WakelockPlusApiCompanion", "Lbr/com/xpinc/pix/pix_service/model/PixBankOptionResponse;", "_CREATION", "Lbr/com/xpinc/pix/pix_service/model/PixReceiptResponse;", "FlutterError", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lbr/com/xpinc/pix/pix_service/model/QrCodeDataResponse;", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionDetailResponse;", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/pix/pix_service/model/PixDevolutionDataResponse;", "ToggleMessageCompanion", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTabsResponse;", "_BOUNDARY", "ICustomTabsCallback_Parcel", "Lbr/com/xpinc/pix/pix_service/model/ChangePixLimitsRequest;", "Lbr/com/xpinc/pix/pix_service/model/LimitValidationResponse;", "ToggleMessage", "Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelRequest;", "Lbr/com/xpinc/pix/pix_service/model/base/EmptyResponse;", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionErrorResponse;", "CoroutineDebuggingKt", "", "p3", "p4", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawPlacesResponse;", "ColorUtilsCompanion", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawStateResponse;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawCityResponse;", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitCurrentOperationWindowsResponse;", "ICustomTabsCallback", "Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowRequest;", "Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowResponse;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyResponse;", "ICustomTabsService_Parcel", "Lbr/com/xpinc/pix/pix_service/api/PixService;", "Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PixRequestHandler implements IPixRequestHandler {
        private static int ColorUtilsCompanion = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static int IsEnabledMessageCompanion = 1;
        private static int ToggleMessage = 1;
        private static int WakelockPlusApi;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final CoroutineDispatcher ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final ICoroutineNetworkHelper ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final PixService IsEnabledMessageCompanion;

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00fb, code lost:
        
            if (r9 == r10) goto L31;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0175  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static /* synthetic */ java.lang.Object ColorUtilsCompanion(int r7, int r8, java.lang.Object[] r9, int r10, int r11, int r12, int r13) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 440
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(int, int, java.lang.Object[], int, int, int, int):java.lang.Object");
        }

        @Inject
        public PixRequestHandler(PixService pixService, ICoroutineNetworkHelper iCoroutineNetworkHelper, CoroutineDispatcher coroutineDispatcher) {
            Intrinsics.checkNotNullParameter(pixService, "");
            Intrinsics.checkNotNullParameter(iCoroutineNetworkHelper, "");
            Intrinsics.checkNotNullParameter(coroutineDispatcher, "");
            this.IsEnabledMessageCompanion = pixService;
            this.ColorUtils = iCoroutineNetworkHelper;
            this.ColorUtilsCompanion = coroutineDispatcher;
        }

        public static final /* synthetic */ PixService ColorUtils(PixRequestHandler pixRequestHandler) {
            int i = 2 % 2;
            int i2 = ToggleMessage + 119;
            int i3 = i2 % 128;
            WakelockPlusApi = i3;
            int i4 = i2 % 2;
            PixService pixService = pixRequestHandler.IsEnabledMessageCompanion;
            if (i4 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i3 + 101;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 92 / 0;
            }
            return pixService;
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler$PixRequestHandler$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ICustomTabsCallbackStub(kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.pix_service.model.KeyOption>> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getRegistryKeyOptions$1
                r2 = 1
                if (r1 == r2) goto L9
                goto L19
            L9:
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getRegistryKeyOptions$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getRegistryKeyOptions$1) r1
                int r3 = r1.ColorUtils
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 & r4
                if (r3 == 0) goto L19
                int r7 = r1.ColorUtils
                int r7 = r7 + r4
                r1.ColorUtils = r7
                goto L1e
            L19:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getRegistryKeyOptions$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getRegistryKeyOptions$1
                r1.<init>(r6, r7)
            L1e:
                java.lang.Object r7 = r1.ColorUtilsCompanion
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r1.ColorUtils
                if (r4 == 0) goto L50
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r3 = r1 + 29
                int r5 = r3 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r5
                int r3 = r3 % r0
                if (r4 != r2) goto L48
                int r1 = r1 + 83
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L40
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5e
            L40:
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = 0
                r7.hashCode()
                throw r7
            L48:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L50:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                r1.ColorUtils = r2
                java.lang.Object r7 = r7.Messages_gKt(r1)
                if (r7 != r3) goto L5e
                return r3
            L5e:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ICustomTabsCallbackStub(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object WakelockPlusApiCodec(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ActionResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$deletePixKey$1
                if (r1 == 0) goto L20
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$deletePixKey$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$deletePixKey$1) r1
                int r2 = r1.ColorUtilsCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r6 = r6 + 119
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r6 = r6 % r0
                int r6 = r1.ColorUtilsCompanion
                int r6 = r6 + r3
                r1.ColorUtilsCompanion = r6
                goto L25
            L20:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$deletePixKey$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$deletePixKey$1
                r1.<init>(r5, r6)
            L25:
                java.lang.Object r6 = r1.IsEnabledMessage
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtilsCompanion
                r4 = 1
                if (r3 == 0) goto L47
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 73
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r3 != r4) goto L3f
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5f
            L3f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L47:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.PixService r6 = r5.IsEnabledMessageCompanion
                r1.ColorUtilsCompanion = r4
                r3 = 0
                java.lang.Object r6 = r6.FlutterError(r3, r1)
                if (r6 != r2) goto L5f
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r6 = r6 + 83
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r1
                int r6 = r6 % r0
                return r2
            L5f:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApiCodec(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r6) throws java.lang.Exception {
            /*
                r0 = 0
                r1 = r6[r0]
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler) r1
                r2 = 1
                r6 = r6[r2]
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r3 = 2
                int r4 = r3 % r3
                int r4 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r4 = r4 + 105
                int r5 = r4 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r5
                int r4 = r4 % r3
                if (r4 == 0) goto L22
                boolean r4 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getMyPixKeys$1
                r5 = 77
                int r5 = r5 / r0
                r0 = r4 ^ 1
                if (r0 == r2) goto L3f
                goto L26
            L22:
                boolean r0 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getMyPixKeys$1
                if (r0 == 0) goto L3f
            L26:
                r0 = r6
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getMyPixKeys$1 r0 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getMyPixKeys$1) r0
                int r4 = r0.IsEnabledMessage
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r4 & r5
                if (r4 == 0) goto L3f
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r6 = r6 + 7
                int r4 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r4
                int r6 = r6 % r3
                int r6 = r0.IsEnabledMessage
                int r6 = r6 + r5
                r0.IsEnabledMessage = r6
                goto L44
            L3f:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getMyPixKeys$1 r0 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getMyPixKeys$1
                r0.<init>(r1, r6)
            L44:
                java.lang.Object r6 = r0.IsEnabledMessageCompanion
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r5 = r0.IsEnabledMessage
                if (r5 == 0) goto L65
                if (r5 != r2) goto L5d
                int r0 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r0 = r0 + 43
                int r1 = r0 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r1
                int r0 = r0 % r3
                kotlin.ResultKt.throwOnFailure(r6)
                goto L73
            L5d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L65:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.PixService r6 = r1.IsEnabledMessageCompanion
                r0.IsEnabledMessage = r2
                java.lang.Object r6 = r6.IsEnabledMessageCompanion(r0)
                if (r6 != r4) goto L73
                return r4
            L73:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.FlutterError(java.lang.Object[]):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r7) throws java.lang.Exception {
            /*
                r0 = 0
                r1 = r7[r0]
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler) r1
                r2 = 1
                r7 = r7[r2]
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r3 = 2
                int r4 = r3 % r3
                boolean r4 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestTwoFactorAuth$1
                r4 = r4 ^ r2
                if (r4 == r2) goto L2b
                r4 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestTwoFactorAuth$1 r4 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestTwoFactorAuth$1) r4
                int r5 = r4.IsEnabledMessageCompanion
                r6 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r5 & r6
                if (r5 == 0) goto L2b
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r7 = r7 + 67
                int r5 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r5
                int r7 = r7 % r3
                int r7 = r4.IsEnabledMessageCompanion
                int r7 = r7 + r6
                r4.IsEnabledMessageCompanion = r7
                goto L30
            L2b:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestTwoFactorAuth$1 r4 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestTwoFactorAuth$1
                r4.<init>(r1, r7)
            L30:
                java.lang.Object r7 = r4.ColorUtilsCompanion
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r6 = r4.IsEnabledMessageCompanion
                if (r6 == 0) goto L5a
                if (r6 != r2) goto L52
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 97
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r1 = r1 % r3
                if (r1 != 0) goto L4e
                kotlin.ResultKt.throwOnFailure(r7)
                r1 = 99
                int r1 = r1 / r0
                goto L69
            L4e:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L69
            L52:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L5a:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r1.IsEnabledMessageCompanion
                r4.IsEnabledMessageCompanion = r2
                r0 = 0
                java.lang.Object r7 = r7.IsEnabledMessage(r0, r4)
                if (r7 != r5) goto L69
                return r5
            L69:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r4
          0x0032: PHI (r4v9 br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1) = 
          (r4v8 br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1)
          (r4v11 br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1)
         binds: [B:10:0x0030, B:7:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r8) throws java.lang.Exception {
            /*
                r0 = 0
                r1 = r8[r0]
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler) r1
                r2 = 1
                r8 = r8[r2]
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r3 = 2
                int r4 = r3 % r3
                boolean r4 = r8 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1
                if (r4 == 0) goto L41
                int r4 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r4 = r4 + 89
                int r5 = r4 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r5
                int r4 = r4 % r3
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r4 == 0) goto L2a
                r4 = r8
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1 r4 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1) r4
                int r6 = r4.ColorUtilsCompanion
                r6 = r6 & r5
                r7 = 34
                int r7 = r7 / r0
                if (r6 == 0) goto L41
                goto L32
            L2a:
                r4 = r8
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1 r4 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1) r4
                int r0 = r4.ColorUtilsCompanion
                r0 = r0 & r5
                if (r0 == 0) goto L41
            L32:
                int r8 = r4.ColorUtilsCompanion
                int r8 = r8 + r5
                r4.ColorUtilsCompanion = r8
                int r8 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r8 = r8 + 7
                int r0 = r8 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r0
                int r8 = r8 % r3
                goto L46
            L41:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1 r4 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$validateTwoFactorCode$1
                r4.<init>(r1, r8)
            L46:
                java.lang.Object r8 = r4.IsEnabledMessageCompanion
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r5 = r4.ColorUtilsCompanion
                r6 = 0
                if (r5 == 0) goto L6d
                if (r5 != r2) goto L65
                int r0 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r0 = r0 + r2
                int r1 = r0 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r1
                int r0 = r0 % r3
                if (r0 == 0) goto L61
                kotlin.ResultKt.throwOnFailure(r8)
                goto L84
            L61:
                kotlin.ResultKt.throwOnFailure(r8)
                throw r6
            L65:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L6d:
                kotlin.ResultKt.throwOnFailure(r8)
                br.com.xpinc.pix.pix_service.api.PixService r8 = r1.IsEnabledMessageCompanion
                r4.ColorUtilsCompanion = r2
                java.lang.Object r8 = r8.IsEnabledMessageCompanion(r6, r4)
                if (r8 != r0) goto L84
                int r8 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r8 = r8 + 25
                int r1 = r8 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r1
                int r8 = r8 % r3
                return r0
            L84:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r8 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r8
                java.lang.Object r8 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r8)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ColorUtils(java.lang.Object[]):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object Messages_gKt(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ActionResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 125
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r1 = r1 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$claimPixKey$1
                if (r1 == 0) goto L31
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$claimPixKey$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$claimPixKey$1) r1
                int r2 = r1.ColorUtils
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L31
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r6 = r6 + 45
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r6 = r6 % r0
                if (r6 != 0) goto L2b
                int r6 = r1.ColorUtils
                int r6 = r6 >> r3
                r1.ColorUtils = r6
                goto L36
            L2b:
                int r6 = r1.ColorUtils
                int r6 = r6 + r3
                r1.ColorUtils = r6
                goto L36
            L31:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$claimPixKey$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$claimPixKey$1
                r1.<init>(r5, r6)
            L36:
                java.lang.Object r6 = r1.ColorUtilsCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtils
                r4 = 1
                if (r3 == 0) goto L58
                if (r3 != r4) goto L50
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 15
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                kotlin.ResultKt.throwOnFailure(r6)
                goto L67
            L50:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L58:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.PixService r6 = r5.IsEnabledMessageCompanion
                r1.ColorUtils = r4
                r0 = 0
                java.lang.Object r6 = r6.FlutterError(r0, r1)
                if (r6 != r2) goto L67
                return r2
            L67:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.Messages_gKt(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ArtificialStackFrames(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.KeyUserDataInfoResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getAccountInfo$1
                r2 = 1
                r1 = r1 ^ r2
                if (r1 == r2) goto L33
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 45
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r3
                int r1 = r1 % r0
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getAccountInfo$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getAccountInfo$1) r1
                int r3 = r1.IsEnabledMessageCompanion
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 & r4
                if (r3 == 0) goto L33
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r6 = r6 + 7
                int r3 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r3
                int r6 = r6 % r0
                if (r6 != 0) goto L2d
                int r6 = r1.IsEnabledMessageCompanion
                int r6 = r6 >>> r4
                r1.IsEnabledMessageCompanion = r6
                goto L41
            L2d:
                int r6 = r1.IsEnabledMessageCompanion
                int r6 = r6 + r4
                r1.IsEnabledMessageCompanion = r6
                goto L41
            L33:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getAccountInfo$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getAccountInfo$1
                r1.<init>(r5, r6)
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r6 = r6 + 93
                int r3 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r3
                int r6 = r6 % r0
            L41:
                java.lang.Object r6 = r1.IsEnabledMessage
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r1.IsEnabledMessageCompanion
                if (r4 == 0) goto L67
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 25
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r3
                int r1 = r1 % r0
                if (r1 != 0) goto L59
                if (r4 != 0) goto L5f
                goto L5b
            L59:
                if (r4 != r2) goto L5f
            L5b:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L7a
            L5f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L67:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.PixService r6 = r5.IsEnabledMessageCompanion
                r0 = 0
                java.lang.String r4 = br.com.xpinc.pix.pix_service.util.PixExtKt.IsEnabledMessageCompanion(r0)
                r1.IsEnabledMessageCompanion = r2
                java.lang.Object r6 = r6.IsEnabledMessage(r4, r0, r1)
                if (r6 != r3) goto L7a
                return r3
            L7a:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ArtificialStackFrames(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object WakelockPlusApiCompanionExternalSyntheticLambda1(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ValidationResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV4$1
                if (r1 == 0) goto L17
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV4$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV4$1) r1
                int r2 = r1.ColorUtilsCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L17
                int r6 = r1.ColorUtilsCompanion
                int r6 = r6 + r3
                r1.ColorUtilsCompanion = r6
                goto L1c
            L17:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV4$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doFirstValidationPixTransactionV4$1
                r1.<init>(r5, r6)
            L1c:
                java.lang.Object r6 = r1.IsEnabledMessageCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtilsCompanion
                r4 = 1
                if (r3 == 0) goto L39
                if (r3 != r4) goto L31
                java.lang.Object r1 = r1.IsEnabledMessage
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L54
            L31:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L39:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.PixService r6 = r5.IsEnabledMessageCompanion
                r1.IsEnabledMessage = r5
                r1.ColorUtilsCompanion = r4
                r3 = 0
                java.lang.Object r6 = r6.IsEnabledMessageCompanion(r3, r1)
                if (r6 != r2) goto L53
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r6 = r6 + 39
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r1
                int r6 = r6 % r0
                return r2
            L53:
                r1 = r5
            L54:
                br.com.xpinc.pix.pix_service.model.base.PixErrorResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixErrorResponse) r6
                br.com.xpinc.pix.pix_service.model.base.PixResponseError r2 = r6.getError()
                if (r2 != 0) goto L95
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler) r1
                java.util.List r1 = r6.getErrorMessages()
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                r1 = r1 ^ r4
                r2 = 0
                if (r1 != 0) goto L8b
                java.lang.Object r6 = r6.getResult()
                br.com.xpinc.pix.pix_service.model.ValidationResponse r6 = (br.com.xpinc.pix.pix_service.model.ValidationResponse) r6
                if (r6 == 0) goto L83
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 123
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r3
                int r1 = r1 % r0
                if (r1 != 0) goto L82
                r0 = 96
                int r0 = r0 / r2
            L82:
                return r6
            L83:
                br.com.xpinc.pix.pix_service.model.base.PixEmptyResultException r6 = new br.com.xpinc.pix.pix_service.model.base.PixEmptyResultException
                r0 = 12
                r6.<init>(r0)
                throw r6
            L8b:
                java.util.List r6 = r6.getErrorMessages()
                br.com.xpinc.pix.pix_service.model.base.PixServiceErrorException r0 = new br.com.xpinc.pix.pix_service.model.base.PixServiceErrorException
                r0.<init>(r6, r2)
                throw r0
            L95:
                java.lang.String r6 = r2.component1()
                java.lang.String r0 = r2.component2()
                java.lang.String r1 = r2.component3()
                br.com.xpinc.pix.pix_service.model.base.PixServiceWithErrorException r2 = new br.com.xpinc.pix.pix_service.model.base.PixServiceWithErrorException
                r2.<init>(r6, r0, r1)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApiCompanionExternalSyntheticLambda1(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object WakelockPlusApiCompanionExternalSyntheticLambda0(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ValidationResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r2 = r1 + 7
                int r3 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r3
                int r2 = r2 % r0
                r3 = 0
                if (r2 == 0) goto L7c
                boolean r2 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doSecondValidationPixTransaction$1
                if (r2 == 0) goto L3b
                int r1 = r1 + 63
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r1 = r1 % r0
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doSecondValidationPixTransaction$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doSecondValidationPixTransaction$1) r1
                int r2 = r1.ColorUtils
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r4
                if (r2 == 0) goto L3b
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r7 = r7 + 79
                int r2 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r7 = r7 % r0
                if (r7 != 0) goto L35
                int r7 = r1.ColorUtils
                int r7 = r7 * r4
                r1.ColorUtils = r7
                goto L40
            L35:
                int r7 = r1.ColorUtils
                int r7 = r7 + r4
                r1.ColorUtils = r7
                goto L40
            L3b:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doSecondValidationPixTransaction$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doSecondValidationPixTransaction$1
                r1.<init>(r6, r7)
            L40:
                java.lang.Object r7 = r1.FlutterError
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r1.ColorUtils
                r5 = 1
                if (r4 == 0) goto L67
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 79
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L59
                if (r4 != r5) goto L5f
                goto L5b
            L59:
                if (r4 != r5) goto L5f
            L5b:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L75
            L5f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L67:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                r1.ColorUtils = r5
                java.lang.Object r7 = r7.FlutterError(r3, r1)
                if (r7 != r2) goto L75
                return r2
            L75:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            L7c:
                boolean r7 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$doSecondValidationPixTransaction$1
                r3.hashCode()
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApiCompanionExternalSyntheticLambda0(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[PHI: r1
          0x0030: PHI (r1v8 br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestPixPaymentOrder$1) = 
          (r1v7 br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestPixPaymentOrder$1)
          (r1v10 br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestPixPaymentOrder$1)
         binds: [B:10:0x002e, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ICustomTabsCallbackStubProxy(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ValidationResponse> r5) throws java.lang.Exception {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r2 = r1 + 69
                int r3 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r3
                int r2 = r2 % r0
                boolean r2 = r5 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestPixPaymentOrder$1
                if (r2 == 0) goto L36
                int r1 = r1 + 23
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r1 == 0) goto L28
                r1 = r5
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestPixPaymentOrder$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestPixPaymentOrder$1) r1
                int r2 = r1.ColorUtils
                r2 = r2 & r0
                r3 = 16
                int r3 = r3 / 0
                if (r2 == 0) goto L36
                goto L30
            L28:
                r1 = r5
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestPixPaymentOrder$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestPixPaymentOrder$1) r1
                int r2 = r1.ColorUtils
                r2 = r2 & r0
                if (r2 == 0) goto L36
            L30:
                int r5 = r1.ColorUtils
                int r5 = r5 + r0
                r1.ColorUtils = r5
                goto L3b
            L36:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestPixPaymentOrder$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$requestPixPaymentOrder$1
                r1.<init>(r4, r5)
            L3b:
                java.lang.Object r5 = r1.FlutterError
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r1.ColorUtils
                r3 = 1
                if (r2 == 0) goto L54
                if (r2 != r3) goto L4c
                kotlin.ResultKt.throwOnFailure(r5)
                goto L63
            L4c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L54:
                kotlin.ResultKt.throwOnFailure(r5)
                br.com.xpinc.pix.pix_service.api.PixService r5 = r4.IsEnabledMessageCompanion
                r1.ColorUtils = r3
                r2 = 0
                java.lang.Object r5 = r5.IsEnabledMessage(r2, r1)
                if (r5 != r0) goto L63
                return r0
            L63:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r5 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r5
                java.lang.Object r5 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r5)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ICustomTabsCallbackStubProxy(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ActionResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$cancelKeyClaim$1
                if (r1 == 0) goto L20
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$cancelKeyClaim$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$cancelKeyClaim$1) r1
                int r2 = r1.ColorUtilsCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r7 = r1.ColorUtilsCompanion
                int r7 = r7 + r3
                r1.ColorUtilsCompanion = r7
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r7 = r7 + 63
                int r2 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r7 = r7 % r0
                goto L25
            L20:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$cancelKeyClaim$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$cancelKeyClaim$1
                r1.<init>(r6, r7)
            L25:
                java.lang.Object r7 = r1.FlutterError
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtilsCompanion
                r4 = 1
                if (r3 == 0) goto L3e
                if (r3 != r4) goto L36
                kotlin.ResultKt.throwOnFailure(r7)
                goto L61
            L36:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L3e:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest r3 = new br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest
                r5 = 0
                r3.<init>(r5, r5)
                r1.ColorUtilsCompanion = r4
                java.lang.Object r7 = r7.FlutterError(r3, r1)
                if (r7 != r2) goto L61
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r7 = r7 + 39
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r1
                int r7 = r7 % r0
                if (r7 == 0) goto L5d
                return r2
            L5d:
                r5.hashCode()
                throw r5
            L61:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 3
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r1 = r1 % r0
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object WakelockPlusApi(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ActionResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 31
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$confirmKeyClaim$1
                if (r1 == 0) goto L31
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$confirmKeyClaim$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$confirmKeyClaim$1) r1
                int r2 = r1.FlutterError
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L31
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r6 = r6 + 79
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r6 = r6 % r0
                if (r6 != 0) goto L2b
                int r6 = r1.FlutterError
                int r6 = r6 + r3
                r1.FlutterError = r6
                goto L36
            L2b:
                int r6 = r1.FlutterError
                int r6 = r6 + r3
                r1.FlutterError = r6
                goto L36
            L31:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$confirmKeyClaim$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$confirmKeyClaim$1
                r1.<init>(r5, r6)
            L36:
                java.lang.Object r6 = r1.IsEnabledMessage
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.FlutterError
                r4 = 1
                if (r3 == 0) goto L5e
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + r4
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r1 = r1 % r0
                if (r3 != r4) goto L56
                int r2 = r2 + 69
                int r1 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r1
                int r2 = r2 % r0
                kotlin.ResultKt.throwOnFailure(r6)
                goto L72
            L56:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L5e:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.PixService r6 = r5.IsEnabledMessageCompanion
                br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest r0 = new br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest
                r3 = 0
                r0.<init>(r3)
                r1.FlutterError = r4
                java.lang.Object r6 = r6.ColorUtils(r0, r1)
                if (r6 != r2) goto L72
                return r2
            L72:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object WakelockPlusApiCompanion(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ActionResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$completeKeyClaim$1
                r2 = 1
                if (r1 == r2) goto L9
                goto L22
            L9:
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 3
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r3
                int r1 = r1 % r0
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$completeKeyClaim$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$completeKeyClaim$1) r1
                int r3 = r1.IsEnabledMessage
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 & r4
                if (r3 == 0) goto L22
                int r7 = r1.IsEnabledMessage
                int r7 = r7 + r4
                r1.IsEnabledMessage = r7
                goto L27
            L22:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$completeKeyClaim$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$completeKeyClaim$1
                r1.<init>(r6, r7)
            L27:
                java.lang.Object r7 = r1.FlutterError
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r1.IsEnabledMessage
                r5 = 0
                if (r4 == 0) goto L4f
                if (r4 != r2) goto L47
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 49
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L43
                kotlin.ResultKt.throwOnFailure(r7)
                goto L62
            L43:
                kotlin.ResultKt.throwOnFailure(r7)
                throw r5
            L47:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L4f:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                br.com.xpinc.pix.pix_service.model.CompleteKeyClaimRequest r0 = new br.com.xpinc.pix.pix_service.model.CompleteKeyClaimRequest
                r0.<init>(r5, r5)
                r1.IsEnabledMessage = r2
                java.lang.Object r7 = r7.FlutterError(r0, r1)
                if (r7 != r3) goto L62
                return r3
            L62:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApiCompanion(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object _CREATION(kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.pix_service.model.PixBankOptionResponse>> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 53
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                r2 = 0
                if (r1 != 0) goto L7f
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixBankList$1
                r3 = 1
                r1 = r1 ^ r3
                if (r1 == 0) goto L16
                goto L26
            L16:
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixBankList$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixBankList$1) r1
                int r4 = r1.ColorUtils
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r4 & r5
                if (r4 == 0) goto L26
                int r7 = r1.ColorUtils
                int r7 = r7 + r5
                r1.ColorUtils = r7
                goto L2b
            L26:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixBankList$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixBankList$1
                r1.<init>(r6, r7)
            L2b:
                java.lang.Object r7 = r1.FlutterError
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r5 = r1.ColorUtils
                if (r5 == 0) goto L55
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 107
                int r4 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r4
                int r1 = r1 % r0
                if (r5 != r3) goto L4d
                kotlin.ResultKt.throwOnFailure(r7)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 41
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r3
                int r1 = r1 % r0
                goto L6c
            L4d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L55:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                r1.ColorUtils = r3
                java.lang.Object r7 = r7.ColorUtilsCompanion(r1)
                if (r7 != r4) goto L6c
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r7 = r7 + 67
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r1
                int r7 = r7 % r0
                return r4
            L6c:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 111
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r3
                int r1 = r1 % r0
                if (r1 == 0) goto L7e
                return r7
            L7e:
                throw r2
            L7f:
                boolean r7 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixBankList$1
                r2.hashCode()
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler._CREATION(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
        @Override // br.com.xpinc.pix.pix_service.api.IPixRequestHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object FlutterError(java.lang.String r6, kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.PixReceiptResponse> r7) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 55
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixReceipt$1
                if (r1 == 0) goto L2f
                int r2 = r2 + 51
                int r1 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r1
                int r2 = r2 % r0
                if (r2 == 0) goto L29
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixReceipt$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixReceipt$1) r1
                int r2 = r1.ColorUtils
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L2f
                int r7 = r1.ColorUtils
                int r7 = r7 + r3
                r1.ColorUtils = r7
                goto L34
            L29:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixReceipt$1 r7 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixReceipt$1) r7
                int r6 = r7.ColorUtils
                r6 = 0
                throw r6
            L2f:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixReceipt$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixReceipt$1
                r1.<init>(r5, r7)
            L34:
                java.lang.Object r7 = r1.IsEnabledMessageCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtils
                r4 = 1
                if (r3 == 0) goto L4d
                if (r3 != r4) goto L45
                kotlin.ResultKt.throwOnFailure(r7)
                goto L64
            L45:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L4d:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r5.IsEnabledMessageCompanion
                r1.ColorUtils = r4
                java.lang.Object r7 = r7.FlutterError(r6, r1)
                if (r7 != r2) goto L64
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r6 = r6 + 13
                int r7 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r7
                int r6 = r6 % r0
                return r2
            L64:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.FlutterError(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
        @Override // br.com.xpinc.pix.pix_service.api.IPixRequestHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object IsEnabledMessage(java.lang.Double r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.QrCodeDataResponse> r9) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 27
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L17
                boolean r1 = r9 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$generateStaticQrCode$1
                r3 = 70
                int r3 = r3 / 0
                if (r1 == 0) goto L32
                goto L1b
            L17:
                boolean r1 = r9 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$generateStaticQrCode$1
                if (r1 == 0) goto L32
            L1b:
                int r2 = r2 + 17
                int r1 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r1
                int r2 = r2 % r0
                r1 = r9
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$generateStaticQrCode$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$generateStaticQrCode$1) r1
                int r2 = r1.ColorUtils
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L32
                int r9 = r1.ColorUtils
                int r9 = r9 + r3
                r1.ColorUtils = r9
                goto L37
            L32:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$generateStaticQrCode$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$generateStaticQrCode$1
                r1.<init>(r5, r9)
            L37:
                java.lang.Object r9 = r1.IsEnabledMessageCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtils
                r4 = 1
                if (r3 == 0) goto L50
                if (r3 != r4) goto L48
                kotlin.ResultKt.throwOnFailure(r9)
                goto L70
            L48:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L50:
                kotlin.ResultKt.throwOnFailure(r9)
                br.com.xpinc.pix.pix_service.api.PixService r9 = r5.IsEnabledMessageCompanion
                br.com.xpinc.pix.pix_service.model.GenerateStaticQrCodeRequest r3 = new br.com.xpinc.pix.pix_service.model.GenerateStaticQrCodeRequest
                r3.<init>(r6, r7, r8)
                r1.ColorUtils = r4
                java.lang.Object r9 = r9.ColorUtilsCompanion(r3, r1)
                if (r9 != r2) goto L70
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r6 = r6 + 55
                int r7 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r7
                int r6 = r6 % r0
                if (r6 != 0) goto L6e
                return r2
            L6e:
                r6 = 0
                throw r6
            L70:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r9 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r9
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r9)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.IsEnabledMessage(java.lang.Double, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[PHI: r1
          0x0029: PHI (r1v9 br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionDetail$1) = 
          (r1v8 br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionDetail$1)
          (r1v11 br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionDetail$1)
         binds: [B:10:0x0027, B:7:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ICustomTabsCallbackDefault(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.PixTransactionDetailResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionDetail$1
                r2 = 1
                if (r1 == 0) goto L3f
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 73
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r3
                int r1 = r1 % r0
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r1 != 0) goto L21
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionDetail$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionDetail$1) r1
                int r4 = r1.FlutterError
                r4 = r4 & r3
                r5 = 7
                int r5 = r5 / 0
                if (r4 == 0) goto L3f
                goto L29
            L21:
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionDetail$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionDetail$1) r1
                int r4 = r1.FlutterError
                r4 = r4 & r3
                if (r4 == 0) goto L3f
            L29:
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r7 = r7 + r2
                int r4 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r4
                int r7 = r7 % r0
                if (r7 == 0) goto L39
                int r7 = r1.FlutterError
                int r7 = r7 << r3
                r1.FlutterError = r7
                goto L44
            L39:
                int r7 = r1.FlutterError
                int r7 = r7 + r3
                r1.FlutterError = r7
                goto L44
            L3f:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionDetail$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionDetail$1
                r1.<init>(r6, r7)
            L44:
                java.lang.Object r7 = r1.IsEnabledMessageCompanion
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.FlutterError
                if (r3 == 0) goto L5c
                if (r3 != r2) goto L54
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6b
            L54:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L5c:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                r1.FlutterError = r2
                r2 = 0
                java.lang.Object r7 = r7.ColorUtils(r2, r1)
                if (r7 != r0) goto L6b
                return r0
            L6b:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ICustomTabsCallbackDefault(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ToggleMessageCompanion(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.PixDevolutionDataResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                r2 = 1
                int r1 = r1 + r2
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r3
                int r1 = r1 % r0
                if (r1 == 0) goto L17
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$createPixDevolution$1
                r3 = 30
                int r3 = r3 / 0
                if (r1 == 0) goto L2c
                goto L1c
            L17:
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$createPixDevolution$1
                if (r1 == r2) goto L1c
                goto L2c
            L1c:
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$createPixDevolution$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$createPixDevolution$1) r1
                int r3 = r1.IsEnabledMessage
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 & r4
                if (r3 == 0) goto L2c
                int r7 = r1.IsEnabledMessage
                int r7 = r7 + r4
                r1.IsEnabledMessage = r7
                goto L31
            L2c:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$createPixDevolution$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$createPixDevolution$1
                r1.<init>(r6, r7)
            L31:
                java.lang.Object r7 = r1.ColorUtils
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r1.IsEnabledMessage
                if (r4 == 0) goto L49
                if (r4 != r2) goto L41
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6b
            L41:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L49:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                br.com.xpinc.pix.pix_service.model.CreatePixDevolutionRequest r4 = new br.com.xpinc.pix.pix_service.model.CreatePixDevolutionRequest
                r5 = 0
                r4.<init>(r5)
                r1.IsEnabledMessage = r2
                java.lang.Object r7 = r7.ColorUtils(r4, r1)
                if (r7 != r3) goto L6b
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r7 = r7 + r2
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r1
                int r7 = r7 % r0
                if (r7 != 0) goto L6a
                r7 = 69
                int r7 = r7 / 0
            L6a:
                return r3
            L6b:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object _BOUNDARY(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.limits.PixLimitTabsResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixV3Limits$1
                r2 = 1
                r1 = r1 ^ r2
                if (r1 == r2) goto L22
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixV3Limits$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixV3Limits$1) r1
                int r3 = r1.ColorUtils
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 & r4
                if (r3 == 0) goto L22
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r6 = r6 + 93
                int r3 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r3
                int r6 = r6 % r0
                int r6 = r1.ColorUtils
                int r6 = r6 + r4
                r1.ColorUtils = r6
                goto L27
            L22:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixV3Limits$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixV3Limits$1
                r1.<init>(r5, r6)
            L27:
                java.lang.Object r6 = r1.IsEnabledMessage
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r1.ColorUtils
                if (r4 == 0) goto L4d
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 125
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r3
                int r1 = r1 % r0
                if (r1 != 0) goto L3f
                if (r4 != r2) goto L45
                goto L41
            L3f:
                if (r4 != r2) goto L45
            L41:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L68
            L45:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L4d:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.PixService r6 = r5.IsEnabledMessageCompanion
                r1.ColorUtils = r2
                java.lang.Object r6 = r6.IsEnabledMessage(r1)
                if (r6 != r3) goto L68
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r6 = r6 + 37
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r1
                int r6 = r6 % r0
                if (r6 == 0) goto L66
                return r3
            L66:
                r6 = 0
                throw r6
            L68:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler._BOUNDARY(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ICustomTabsCallback_Parcel(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.limits.PixLimitTabsResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixV4Limits$1
                if (r1 == 0) goto L20
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixV4Limits$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixV4Limits$1) r1
                int r2 = r1.IsEnabledMessageCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r7 = r7 + 123
                int r2 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r7 = r7 % r0
                int r7 = r1.IsEnabledMessageCompanion
                int r7 = r7 + r3
                r1.IsEnabledMessageCompanion = r7
                goto L25
            L20:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixV4Limits$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixV4Limits$1
                r1.<init>(r6, r7)
            L25:
                java.lang.Object r7 = r1.IsEnabledMessage
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.IsEnabledMessageCompanion
                r4 = 1
                if (r3 == 0) goto L53
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r2 = r1 + 27
                int r5 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r5
                int r2 = r2 % r0
                if (r2 != 0) goto L3e
                if (r3 != 0) goto L4b
                goto L40
            L3e:
                if (r3 != r4) goto L4b
            L40:
                int r1 = r1 + 37
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r1 = r1 % r0
                kotlin.ResultKt.throwOnFailure(r7)
                goto L61
            L4b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L53:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                r1.IsEnabledMessageCompanion = r4
                java.lang.Object r7 = r7.WakelockPlusApi(r1)
                if (r7 != r2) goto L61
                return r2
            L61:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ICustomTabsCallback_Parcel(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ToggleMessage(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.LimitValidationResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$changePixLimits$1
                if (r1 == 0) goto L29
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$changePixLimits$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$changePixLimits$1) r1
                int r2 = r1.ColorUtilsCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L29
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r7 = r7 + 123
                int r2 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r7 = r7 % r0
                int r7 = r1.ColorUtilsCompanion
                int r7 = r7 + r3
                r1.ColorUtilsCompanion = r7
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r7 = r7 + 25
                int r2 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r7 = r7 % r0
                goto L2e
            L29:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$changePixLimits$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$changePixLimits$1
                r1.<init>(r6, r7)
            L2e:
                java.lang.Object r7 = r1.FlutterError
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtilsCompanion
                r4 = 11
                r5 = 1
                if (r3 == 0) goto L52
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 123
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r3 != r5) goto L4a
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6f
            L4a:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L52:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                r1.ColorUtilsCompanion = r5
                r3 = 0
                java.lang.Object r7 = r7.ColorUtils(r3, r1)
                if (r7 != r2) goto L6f
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r7 = r7 + r4
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r1
                int r7 = r7 % r0
                if (r7 != 0) goto L6e
                r7 = 24
                int r7 = r7 / 0
            L6e:
                return r2
            L6f:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 69
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L82
                int r4 = r4 / 0
            L82:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object FlutterError(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.base.EmptyResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$cancelPixTransaction$1
                if (r1 == 0) goto L20
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 59
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$cancelPixTransaction$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$cancelPixTransaction$1) r1
                int r2 = r1.IsEnabledMessageCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r6 = r1.IsEnabledMessageCompanion
                int r6 = r6 + r3
                r1.IsEnabledMessageCompanion = r6
                goto L2e
            L20:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$cancelPixTransaction$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$cancelPixTransaction$1
                r1.<init>(r5, r6)
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r6 = r6 + 121
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r6 = r6 % r0
            L2e:
                java.lang.Object r6 = r1.ColorUtilsCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.IsEnabledMessageCompanion
                r4 = 1
                if (r3 == 0) goto L59
                if (r3 != r4) goto L51
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + r4
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L4d
                kotlin.ResultKt.throwOnFailure(r6)
                r0 = 74
                int r0 = r0 / 0
                goto L71
            L4d:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L71
            L51:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L59:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.PixService r6 = r5.IsEnabledMessageCompanion
                r1.IsEnabledMessageCompanion = r4
                r3 = 0
                java.lang.Object r6 = r6.IsEnabledMessage(r3, r3, r1)
                if (r6 != r2) goto L71
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r6 = r6 + 109
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r1
                int r6 = r6 % r0
                return r2
            L71:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.FlutterError(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object CoroutineDebuggingKt(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.PixTransactionErrorResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 69
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionError$1
                if (r1 == 0) goto L20
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionError$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionError$1) r1
                int r2 = r1.ColorUtils
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r7 = r1.ColorUtils
                int r7 = r7 + r3
                r1.ColorUtils = r7
                goto L25
            L20:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionError$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixTransactionError$1
                r1.<init>(r6, r7)
            L25:
                java.lang.Object r7 = r1.IsEnabledMessage
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtils
                r4 = 0
                r5 = 1
                if (r3 == 0) goto L57
                if (r3 != r5) goto L4f
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 71
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L4b
                kotlin.ResultKt.throwOnFailure(r7)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 71
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                goto L65
            L4b:
                kotlin.ResultKt.throwOnFailure(r7)
                throw r4
            L4f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L57:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                r1.ColorUtils = r5
                java.lang.Object r7 = r7.ColorUtilsCompanion(r4, r1)
                if (r7 != r2) goto L65
                return r2
            L65:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.CoroutineDebuggingKt(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
        @Override // br.com.xpinc.pix.pix_service.api.IPixRequestHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ColorUtilsCompanion(java.lang.String r10, boolean r11, boolean r12, java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse>> r15) throws java.lang.Exception {
            /*
                r9 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r15 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawPlaces$1
                if (r1 == 0) goto L29
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 77
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r1 = r1 % r0
                r1 = r15
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawPlaces$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawPlaces$1) r1
                int r2 = r1.ColorUtilsCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L29
                int r15 = r1.ColorUtilsCompanion
                int r15 = r15 + r3
                r1.ColorUtilsCompanion = r15
                int r15 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r15 = r15 + 5
                int r2 = r15 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r15 = r15 % r0
                goto L2e
            L29:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawPlaces$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawPlaces$1
                r1.<init>(r9, r15)
            L2e:
                r8 = r1
                java.lang.Object r15 = r8.IsEnabledMessageCompanion
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r8.ColorUtilsCompanion
                r3 = 1
                if (r2 == 0) goto L51
                if (r2 != r3) goto L49
                kotlin.ResultKt.throwOnFailure(r15)
                int r10 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r10 = r10 + 27
                int r11 = r10 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r11
                int r10 = r10 % r0
                goto L64
            L49:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L51:
                kotlin.ResultKt.throwOnFailure(r15)
                br.com.xpinc.pix.pix_service.api.PixService r2 = r9.IsEnabledMessageCompanion
                r8.ColorUtilsCompanion = r3
                r3 = r10
                r4 = r11
                r5 = r12
                r6 = r13
                r7 = r14
                java.lang.Object r15 = r2.ColorUtils(r3, r4, r5, r6, r7, r8)
                if (r15 != r1) goto L64
                return r1
            L64:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r15 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r15
                java.lang.Object r10 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r15)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(java.lang.String, boolean, boolean, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
        @Override // br.com.xpinc.pix.pix_service.api.IPixRequestHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ColorUtilsCompanion(kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse>> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawStates$1
                if (r1 == 0) goto L29
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 125
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r1 = r1 % r0
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawStates$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawStates$1) r1
                int r2 = r1.FlutterError
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L29
                int r6 = r1.FlutterError
                int r6 = r6 + r3
                r1.FlutterError = r6
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r6 = r6 + 45
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r6 = r6 % r0
                goto L2e
            L29:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawStates$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawStates$1
                r1.<init>(r5, r6)
            L2e:
                java.lang.Object r6 = r1.IsEnabledMessageCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.FlutterError
                r4 = 1
                if (r3 == 0) goto L50
                if (r3 != r4) goto L48
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 47
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                kotlin.ResultKt.throwOnFailure(r6)
                goto L67
            L48:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L50:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.PixService r6 = r5.IsEnabledMessageCompanion
                r1.FlutterError = r4
                java.lang.Object r6 = r6.WakelockPlusApiCompanion(r1)
                if (r6 != r2) goto L67
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r6 = r6 + 121
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r1
                int r6 = r6 % r0
                return r2
            L67:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
        @Override // br.com.xpinc.pix.pix_service.api.IPixRequestHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object IsEnabledMessage(java.lang.String r6, kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse>> r7) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 17
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1
                if (r1 == 0) goto L29
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1) r1
                int r2 = r1.FlutterError
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L29
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r7 = r7 + 75
                int r2 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r7 = r7 % r0
                int r7 = r1.FlutterError
                int r7 = r7 + r3
                r1.FlutterError = r7
                goto L2e
            L29:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixWithdrawCities$1
                r1.<init>(r5, r7)
            L2e:
                java.lang.Object r7 = r1.IsEnabledMessage
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.FlutterError
                r4 = 1
                if (r3 == 0) goto L50
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r6 = r6 + 79
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r1
                int r6 = r6 % r0
                if (r3 != r4) goto L48
                kotlin.ResultKt.throwOnFailure(r7)
                goto L74
            L48:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L50:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r5.IsEnabledMessageCompanion
                r1.FlutterError = r4
                java.lang.Object r7 = r7.IsEnabledMessageCompanion(r6, r1)
                if (r7 != r2) goto L74
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r7 = r6 + 63
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r1
                int r7 = r7 % r0
                int r6 = r6 + 97
                int r7 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r7
                int r6 = r6 % r0
                if (r6 == 0) goto L73
                r6 = 74
                int r6 = r6 / 0
            L73:
                return r2
            L74:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                int r7 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r7 = r7 + 121
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r1
                int r7 = r7 % r0
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.IsEnabledMessage(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ICustomTabsCallback(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r2 = r1 + 53
                int r3 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r3
                int r2 = r2 % r0
                boolean r2 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixUserLimitOperationWindows$1
                if (r2 == 0) goto L30
                int r1 = r1 + 47
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixUserLimitOperationWindows$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixUserLimitOperationWindows$1) r1
                int r2 = r1.ColorUtilsCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L30
                int r6 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r6 = r6 + 7
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r6 = r6 % r0
                int r6 = r1.ColorUtilsCompanion
                int r6 = r6 + r3
                r1.ColorUtilsCompanion = r6
                goto L35
            L30:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixUserLimitOperationWindows$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$getPixUserLimitOperationWindows$1
                r1.<init>(r5, r6)
            L35:
                java.lang.Object r6 = r1.ColorUtils
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtilsCompanion
                r4 = 1
                if (r3 == 0) goto L57
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi
                int r1 = r1 + 45
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage = r2
                int r1 = r1 % r0
                if (r3 != r4) goto L4f
                kotlin.ResultKt.throwOnFailure(r6)
                goto L65
            L4f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L57:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.PixService r6 = r5.IsEnabledMessageCompanion
                r1.ColorUtilsCompanion = r4
                java.lang.Object r6 = r6.FlutterError(r1)
                if (r6 != r2) goto L65
                return r2
            L65:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ICustomTabsCallback(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.limits.ChangePixLimitOperationWindowResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 101
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1
                if (r1 == 0) goto L20
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1) r1
                int r2 = r1.FlutterError
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r7 = r1.FlutterError
                int r7 = r7 + r3
                r1.FlutterError = r7
                goto L25
            L20:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$changePixLimitOperationWindow$1
                r1.<init>(r6, r7)
            L25:
                java.lang.Object r7 = r1.ColorUtilsCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.FlutterError
                r4 = 1
                r5 = 0
                if (r3 == 0) goto L5e
                if (r3 != r4) goto L56
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 29
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L4f
                kotlin.ResultKt.throwOnFailure(r7)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r1 = r1 + 69
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L6c
                r0 = 4
                int r0 = r0 % r0
                goto L6c
            L4f:
                kotlin.ResultKt.throwOnFailure(r7)
                r5.hashCode()
                throw r5
            L56:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L5e:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.PixService r7 = r6.IsEnabledMessageCompanion
                r1.FlutterError = r4
                java.lang.Object r7 = r7.ColorUtils(r5, r1)
                if (r7 != r2) goto L6c
                return r2
            L6c:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r8) throws java.lang.Exception {
            /*
                r0 = 0
                r1 = r8[r0]
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler) r1
                r2 = 1
                r8 = r8[r2]
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r3 = 2
                int r4 = r3 % r3
                boolean r4 = r8 instanceof br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$transferKey$1
                r5 = 0
                if (r4 == 0) goto L35
                int r4 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r4 = r4 + 51
                int r6 = r4 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r6
                int r4 = r4 % r3
                if (r4 != 0) goto L2d
                r4 = r8
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$transferKey$1 r4 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$transferKey$1) r4
                int r6 = r4.IsEnabledMessage
                r7 = -2147483648(0xffffffff80000000, float:-0.0)
                r6 = r6 & r7
                if (r6 == 0) goto L35
                int r8 = r4.IsEnabledMessage
                int r8 = r8 + r7
                r4.IsEnabledMessage = r8
                goto L3a
            L2d:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$transferKey$1 r8 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$transferKey$1) r8
                int r8 = r8.IsEnabledMessage
                r5.hashCode()
                throw r5
            L35:
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$transferKey$1 r4 = new br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler$transferKey$1
                r4.<init>(r1, r8)
            L3a:
                java.lang.Object r8 = r4.FlutterError
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r7 = r4.IsEnabledMessage
                if (r7 == 0) goto L5f
                if (r7 != r2) goto L57
                java.lang.Object r1 = r4.IsEnabledMessageCompanion
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler) r1
                kotlin.ResultKt.throwOnFailure(r8)
                int r4 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r4 = r4 + 43
                int r6 = r4 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r6
                int r4 = r4 % r3
                goto L6f
            L57:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L5f:
                kotlin.ResultKt.throwOnFailure(r8)
                br.com.xpinc.pix.pix_service.api.PixService r8 = r1.IsEnabledMessageCompanion
                r4.IsEnabledMessageCompanion = r1
                r4.IsEnabledMessage = r2
                java.lang.Object r8 = r8.IsEnabledMessageCompanion(r5, r4)
                if (r8 != r6) goto L6f
                return r6
            L6f:
                br.com.xpinc.pix.pix_service.model.base.PixErrorResponse r8 = (br.com.xpinc.pix.pix_service.model.base.PixErrorResponse) r8
                br.com.xpinc.pix.pix_service.model.base.PixResponseError r4 = r8.getError()
                if (r4 != 0) goto Lad
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler r1 = (br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler) r1
                java.util.List r1 = r8.getErrorMessages()
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                r1 = r1 ^ r2
                if (r1 != 0) goto La3
                java.lang.Object r8 = r8.getResult()
                br.com.xpinc.pix.pix_service.model.TransferPixKeyResponse r8 = (br.com.xpinc.pix.pix_service.model.TransferPixKeyResponse) r8
                if (r8 == 0) goto L9b
                int r0 = br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ToggleMessage
                int r0 = r0 + 59
                int r1 = r0 % 128
                br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.WakelockPlusApi = r1
                int r0 = r0 % r3
                if (r0 != 0) goto L9a
                return r8
            L9a:
                throw r5
            L9b:
                br.com.xpinc.pix.pix_service.model.base.PixEmptyResultException r8 = new br.com.xpinc.pix.pix_service.model.base.PixEmptyResultException
                r0 = 12
                r8.<init>(r0)
                throw r8
            La3:
                br.com.xpinc.pix.pix_service.model.base.PixServiceErrorException r1 = new br.com.xpinc.pix.pix_service.model.base.PixServiceErrorException
                java.util.List r8 = r8.getErrorMessages()
                r1.<init>(r8, r0)
                throw r1
            Lad:
                java.lang.String r8 = r4.component1()
                java.lang.String r0 = r4.component2()
                java.lang.String r1 = r4.component3()
                br.com.xpinc.pix.pix_service.model.base.PixServiceWithErrorException r2 = new br.com.xpinc.pix.pix_service.model.base.PixServiceWithErrorException
                r2.<init>(r8, r0, r1)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixRequestHandler.PixRequestHandler.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
        }

        public final Object ICustomTabsServiceStub(Continuation<? super TwoFactorCodeValidationResponse> p0) {
            return ColorUtilsCompanion(1832230314, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this, p0}, -1832230309, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        }

        public final Object ICustomTabsService_Parcel(Continuation<? super TransferPixKeyResponse> p0) {
            return ColorUtilsCompanion(1013618508, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this, p0}, -1013618508, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        }

        public final Object ICustomTabsServiceDefault(Continuation<? super ActionResponse> p0) {
            return ColorUtilsCompanion(-1001971450, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this, p0}, 1001971452, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        }

        public final Object ICustomTabsService(Continuation<? super UserBalanceResponse> continuation) {
            return ColorUtilsCompanion(1505652612, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this, continuation}, -1505652611, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        }

        @Override // br.com.xpinc.pix.pix_service.api.IPixRequestHandler
        public final Object ColorUtils(Continuation<? super List<PixKeyResponse>> continuation) {
            return ColorUtilsCompanion(1349056263, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this, continuation}, -1349056260, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        }

        public final Object WakelockPlusApiCompanioncodec2(Continuation<? super ValidationResponse> p0) {
            return ColorUtilsCompanion(288294740, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this, p0}, -288294736, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        }

        static {
            int i = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
