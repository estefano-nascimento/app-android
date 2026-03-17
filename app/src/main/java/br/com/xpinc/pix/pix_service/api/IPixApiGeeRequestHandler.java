package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.pix.pix_service.model.ActionResponse;
import br.com.xpinc.pix.pix_service.model.limits.PixLimitTabsResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001:\u0001\u0002"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/IPixApiGeeRequestHandler;", "", "PixApiGeeRequestHandler"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IPixApiGeeRequestHandler {

    @Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 <2\u00020\u0001:\u0001<B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\rJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\nH\u0096@¢\u0006\u0004\b\u0012\u0010\rJ\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0014\u0010\rJ\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0017\u0010\rJ\u0018\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u0019\u0010\rJ\"\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001aH\u0096@¢\u0006\u0004\b\u001b\u0010\rJ\u0018\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\rJ \u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001d\u0010\rJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010 \u001a\u00020\u001eH\u0096@¢\u0006\u0004\b \u0010\rJ\u0018\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020!H\u0096@¢\u0006\u0004\b#\u0010\rJ\u0010\u0010%\u001a\u00020$H\u0096@¢\u0006\u0004\b%\u0010\rJ\u0018\u0010(\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020&H\u0096@¢\u0006\u0004\b(\u0010\rJ\u0018\u0010+\u001a\u00020*2\u0006\u0010\u0003\u001a\u00020)H\u0096@¢\u0006\u0004\b+\u0010\rJ\u0018\u0010.\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020,H\u0096@¢\u0006\u0004\b.\u0010\rJ\u0018\u0010/\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020,H\u0096@¢\u0006\u0004\b/\u0010\rJ\u0018\u00101\u001a\u0002002\u0006\u0010\u0003\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b1\u0010\rJ\u0018\u00103\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b3\u0010\rJ\u0018\u00105\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b5\u0010\rJ\u0018\u00108\u001a\u0002072\u0006\u0010\u0003\u001a\u000206H\u0096@¢\u0006\u0004\b8\u0010\rR\u0014\u0010#\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00109R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010:R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010;"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/IPixApiGeeRequestHandler$PixApiGeeRequestHandler;", "Lbr/com/xpinc/pix/pix_service/api/IPixApiGeeRequestHandler;", "Lbr/com/xpinc/pix/pix_service/api/IPixApiGeeService;", "p0", "Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;", "p1", "Lkotlinx/coroutines/CoroutineDispatcher;", "p2", "<init>", "(Lbr/com/xpinc/pix/pix_service/api/IPixApiGeeService;Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "Lbr/com/xpinc/pix/pix_service/model/KeyOption;", "WakelockPlusApiCodec", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/DeleteKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/ActionResponse;", "ToggleMessage", "Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", "Messages_gKt", "Lbr/com/xpinc/pix/pix_service/model/TwoFactorRequest;", "_CREATION", "Lbr/com/xpinc/pix/pix_service/model/ValidateCodeRequest;", "Lbr/com/xpinc/pix/pix_service/model/TwoFactorCodeValidationResponse;", "CoroutineDebuggingKt", "Lbr/com/xpinc/pix/pix_service/model/ClaimPixKeyRequest;", "IsEnabledMessageCompanion", "", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "IsEnabledMessage", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTabsResponse;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "Lbr/com/xpinc/pix/pix_service/model/ChangePixLimitsRequest;", "Lbr/com/xpinc/pix/pix_service/model/LimitValidationResponse;", "FlutterError", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitCurrentOperationWindowsResponse;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowRequest;", "Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowResponse;", "ColorUtils", "Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyResponse;", "_BOUNDARY", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionValidationRequestV2;", "Lbr/com/xpinc/pix/pix_service/model/ValidationResponseV2;", "ICustomTabsCallback", "ICustomTabsCallbackStub", "Lbr/com/xpinc/pix/pix_service/model/PixStatusResponse;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/pix/pix_service/model/QrCodeDecodedDataResponse;", "WakelockPlusApi", "Lbr/com/xpinc/pix/pix_service/model/PixDevolutionDataResponse;", "ToggleMessageCompanion", "Lbr/com/xpinc/pix/pix_service/model/PixDevolutionTransactionRequest;", "Lbr/com/xpinc/pix/pix_service/model/ConfirmationResponse;", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/pix/pix_service/api/IPixApiGeeService;", "Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PixApiGeeRequestHandler implements IPixApiGeeRequestHandler {
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static int IsEnabledMessageCompanion = 0;
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApi = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final IPixApiGeeService FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final ICoroutineNetworkHelper ColorUtils;
        private final CoroutineDispatcher IsEnabledMessage;

        public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
            int i7 = ~i2;
            int i8 = ~(i7 | i);
            int i9 = (~(i6 | i2)) | i8;
            int i10 = (~(i2 | (~i))) | (~((~i6) | i7)) | i8;
            int i11 = i7 | i6 | i;
            int i12 = i6 + i + i4 + (1050315579 * i5) + (2086215248 * i3);
            int i13 = i12 * i12;
            int i14 = (i6 * (-1156115713)) + 1671168000 + ((-1156115713) * i) + ((-1856302338) * i9) + (i10 * 1856302338) + (1856302338 * i11) + (700186624 * i4) + ((-1303117824) * i5) + (314572800 * i3) + (431423488 * i13);
            int i15 = ((i6 * (-961373039)) - 1316831794) + (i * (-961373039)) + (i9 * (-990)) + (i10 * 990) + (i11 * 990) + (i4 * (-961372049)) + (i5 * 755842709) + (i3 * (-1858722640)) + (i13 * (-2040987648));
            int i16 = i14 + (i15 * i15 * 1361641472);
            return i16 != 1 ? i16 != 2 ? i16 != 3 ? IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
        }

        @Inject
        public PixApiGeeRequestHandler(IPixApiGeeService iPixApiGeeService, ICoroutineNetworkHelper iCoroutineNetworkHelper, CoroutineDispatcher coroutineDispatcher) {
            Intrinsics.checkNotNullParameter(iPixApiGeeService, "");
            Intrinsics.checkNotNullParameter(iCoroutineNetworkHelper, "");
            Intrinsics.checkNotNullParameter(coroutineDispatcher, "");
            this.FlutterError = iPixApiGeeService;
            this.ColorUtils = iCoroutineNetworkHelper;
            this.IsEnabledMessage = coroutineDispatcher;
        }

        private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
            PixApiGeeRequestHandler pixApiGeeRequestHandler = (PixApiGeeRequestHandler) objArr[0];
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 17;
            int i3 = i2 % 128;
            WakelockPlusApi = i3;
            int i4 = i2 % 2;
            IPixApiGeeService iPixApiGeeService = pixApiGeeRequestHandler.FlutterError;
            if (i4 == 0) {
                throw null;
            }
            int i5 = i3 + 81;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return iPixApiGeeService;
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/IPixApiGeeRequestHandler$PixApiGeeRequestHandler$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object WakelockPlusApiCodec(kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.pix_service.model.KeyOption>> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 7
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getRegistryKeyOptions$1
                if (r1 == 0) goto L32
                int r2 = r2 + 49
                int r1 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r1
                int r2 = r2 % r0
                if (r2 == 0) goto L29
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getRegistryKeyOptions$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getRegistryKeyOptions$1) r1
                int r2 = r1.ColorUtilsCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L32
                int r6 = r1.ColorUtilsCompanion
                int r6 = r6 + r3
                r1.ColorUtilsCompanion = r6
                goto L40
            L29:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getRegistryKeyOptions$1 r6 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getRegistryKeyOptions$1) r6
                int r6 = r6.ColorUtilsCompanion
                r6 = 0
                r6.hashCode()
                throw r6
            L32:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getRegistryKeyOptions$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getRegistryKeyOptions$1
                r1.<init>(r5, r6)
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r6 = r6 + 65
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r6 = r6 % r0
            L40:
                java.lang.Object r6 = r1.IsEnabledMessageCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtilsCompanion
                r4 = 1
                if (r3 == 0) goto L59
                if (r3 != r4) goto L51
                kotlin.ResultKt.throwOnFailure(r6)
                goto L70
            L51:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L59:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r5.FlutterError
                r1.ColorUtilsCompanion = r4
                java.lang.Object r6 = r6.ToggleMessageCompanion(r1)
                if (r6 != r2) goto L70
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 121
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r6 = r6 % r0
                return r2
            L70:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApiCodec(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ToggleMessage(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ActionResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 85
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L17
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$deletePixKey$1
                r3 = 12
                int r3 = r3 / 0
                if (r1 == 0) goto L3b
                goto L1b
            L17:
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$deletePixKey$1
                if (r1 == 0) goto L3b
            L1b:
                int r2 = r2 + 123
                int r1 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r2 = r2 % r0
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$deletePixKey$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$deletePixKey$1) r1
                int r2 = r1.ColorUtils
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L3b
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 35
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r6 = r6 % r0
                int r6 = r1.ColorUtils
                int r6 = r6 + r3
                r1.ColorUtils = r6
                goto L40
            L3b:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$deletePixKey$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$deletePixKey$1
                r1.<init>(r5, r6)
            L40:
                java.lang.Object r6 = r1.IsEnabledMessage
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtils
                r4 = 1
                if (r3 == 0) goto L62
                if (r3 != r4) goto L5a
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 25
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                kotlin.ResultKt.throwOnFailure(r6)
                goto L7a
            L5a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L62:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r5.FlutterError
                r1.ColorUtils = r4
                r3 = 0
                java.lang.Object r6 = r6.FlutterError(r3, r1)
                if (r6 != r2) goto L7a
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 29
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r6 = r6 % r0
                return r2
            L7a:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessage(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object Messages_gKt(kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.pix_service.model.PixKeyResponse>> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 15
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L76
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getMyPixKeys$1
                if (r1 == 0) goto L2b
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getMyPixKeys$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getMyPixKeys$1) r1
                int r2 = r1.IsEnabledMessageCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L2b
                int r6 = r1.IsEnabledMessageCompanion
                int r6 = r6 + r3
                r1.IsEnabledMessageCompanion = r6
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r6 = r6 + 41
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r6 = r6 % r0
                goto L30
            L2b:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getMyPixKeys$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getMyPixKeys$1
                r1.<init>(r5, r6)
            L30:
                java.lang.Object r6 = r1.ColorUtilsCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.IsEnabledMessageCompanion
                r4 = 1
                if (r3 == 0) goto L49
                if (r3 != r4) goto L41
                kotlin.ResultKt.throwOnFailure(r6)
                goto L66
            L41:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L49:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r5.FlutterError
                r1.IsEnabledMessageCompanion = r4
                java.lang.Object r6 = r6.FlutterError(r1)
                if (r6 != r2) goto L66
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 9
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 == 0) goto L65
                r6 = 68
                int r6 = r6 / 0
            L65:
                return r2
            L66:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 35
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                return r6
            L76:
                boolean r6 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getMyPixKeys$1
                r6 = 0
                r6.hashCode()
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.Messages_gKt(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r6) throws java.lang.Exception {
            /*
                r0 = 0
                r0 = r6[r0]
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler r0 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler) r0
                r1 = 1
                r6 = r6[r1]
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r2 = 2
                int r3 = r2 % r2
                boolean r3 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestTwoFactorAuth$1
                if (r3 == 0) goto L2a
                r3 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestTwoFactorAuth$1 r3 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestTwoFactorAuth$1) r3
                int r4 = r3.ColorUtils
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r4 & r5
                if (r4 == 0) goto L2a
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 53
                int r4 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r4
                int r6 = r6 % r2
                int r6 = r3.ColorUtils
                int r6 = r6 + r5
                r3.ColorUtils = r6
                goto L2f
            L2a:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestTwoFactorAuth$1 r3 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestTwoFactorAuth$1
                r3.<init>(r0, r6)
            L2f:
                java.lang.Object r6 = r3.ColorUtilsCompanion
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r5 = r3.ColorUtils
                if (r5 == 0) goto L50
                if (r5 != r1) goto L48
                int r0 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r0 = r0 + 41
                int r1 = r0 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r1
                int r0 = r0 % r2
                kotlin.ResultKt.throwOnFailure(r6)
                goto L72
            L48:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L50:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r0.FlutterError
                r3.ColorUtils = r1
                r0 = 0
                java.lang.Object r6 = r6.FlutterError(r0, r3)
                if (r6 != r4) goto L72
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r6 + 95
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r3
                int r1 = r1 % r2
                int r6 = r6 + 15
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r1
                int r6 = r6 % r2
                if (r6 == 0) goto L71
                return r4
            L71:
                throw r0
            L72:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.FlutterError(java.lang.Object[]):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object CoroutineDebuggingKt(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.TwoFactorCodeValidationResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validateTwoFactorCode$1
                if (r1 == 0) goto L17
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validateTwoFactorCode$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validateTwoFactorCode$1) r1
                int r2 = r1.ColorUtils
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L17
                int r6 = r1.ColorUtils
                int r6 = r6 + r3
                r1.ColorUtils = r6
                goto L1c
            L17:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validateTwoFactorCode$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validateTwoFactorCode$1
                r1.<init>(r5, r6)
            L1c:
                java.lang.Object r6 = r1.IsEnabledMessage
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtils
                r4 = 1
                if (r3 == 0) goto L47
                if (r3 != r4) goto L3f
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 7
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                kotlin.ResultKt.throwOnFailure(r6)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 11
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                goto L65
            L3f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L47:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r5.FlutterError
                r1.ColorUtils = r4
                r3 = 0
                java.lang.Object r6 = r6.ColorUtils(r3, r1)
                if (r6 != r2) goto L65
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 49
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 != 0) goto L61
                return r2
            L61:
                r3.hashCode()
                throw r3
            L65:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.CoroutineDebuggingKt(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ActionResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 21
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$claimPixKey$1
                if (r1 == 0) goto L20
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$claimPixKey$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$claimPixKey$1) r1
                int r2 = r1.IsEnabledMessageCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r6 = r1.IsEnabledMessageCompanion
                int r6 = r6 + r3
                r1.IsEnabledMessageCompanion = r6
                goto L2e
            L20:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$claimPixKey$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$claimPixKey$1
                r1.<init>(r5, r6)
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 13
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r6 = r6 % r0
            L2e:
                java.lang.Object r6 = r1.FlutterError
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.IsEnabledMessageCompanion
                r4 = 1
                if (r3 == 0) goto L47
                if (r3 != r4) goto L3f
                kotlin.ResultKt.throwOnFailure(r6)
                goto L65
            L3f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L47:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r5.FlutterError
                r1.IsEnabledMessageCompanion = r4
                r3 = 0
                java.lang.Object r6 = r6.ColorUtils(r3, r1)
                if (r6 != r2) goto L65
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r6 = r6 + 63
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r1
                int r6 = r6 % r0
                if (r6 == 0) goto L61
                return r2
            L61:
                r3.hashCode()
                throw r3
            L65:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ColorUtilsCompanion(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ActionResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$cancelKeyClaim$1
                if (r1 == 0) goto L20
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$cancelKeyClaim$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$cancelKeyClaim$1) r1
                int r2 = r1.ColorUtilsCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r6 = r6 + 33
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r6 = r6 % r0
                int r6 = r1.ColorUtilsCompanion
                int r6 = r6 + r3
                r1.ColorUtilsCompanion = r6
                goto L25
            L20:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$cancelKeyClaim$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$cancelKeyClaim$1
                r1.<init>(r5, r6)
            L25:
                java.lang.Object r6 = r1.IsEnabledMessageCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtilsCompanion
                r4 = 1
                if (r3 == 0) goto L47
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 91
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r3 != r4) goto L3f
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5b
            L3f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L47:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r5.FlutterError
                br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest r0 = new br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest
                r3 = 0
                r0.<init>(r3, r3)
                r1.ColorUtilsCompanion = r4
                java.lang.Object r6 = r6.FlutterError(r0, r1)
                if (r6 != r2) goto L5b
                return r2
            L5b:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ColorUtilsCompanion(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[PHI: r1
          0x0030: PHI (r1v14 br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1) = 
          (r1v13 br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1)
          (r1v16 br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1)
         binds: [B:10:0x002e, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object WakelockPlusApiCompanion(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ActionResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r2 = r1 + 115
                int r3 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r3
                int r2 = r2 % r0
                boolean r2 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1
                if (r2 == 0) goto L36
                int r1 = r1 + 105
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r1 != 0) goto L28
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1) r1
                int r3 = r1.FlutterError
                r3 = r3 & r2
                r4 = 25
                int r4 = r4 / 0
                if (r3 == 0) goto L36
                goto L30
            L28:
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1) r1
                int r3 = r1.FlutterError
                r3 = r3 & r2
                if (r3 == 0) goto L36
            L30:
                int r6 = r1.FlutterError
                int r6 = r6 + r2
                r1.FlutterError = r6
                goto L3b
            L36:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$confirmKeyClaim$1
                r1.<init>(r5, r6)
            L3b:
                java.lang.Object r6 = r1.IsEnabledMessage
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.FlutterError
                r4 = 1
                if (r3 == 0) goto L6b
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 109
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L54
                if (r3 != 0) goto L63
                goto L56
            L54:
                if (r3 != r4) goto L63
            L56:
                kotlin.ResultKt.throwOnFailure(r6)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 5
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                goto L7f
            L63:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L6b:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r5.FlutterError
                br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest r0 = new br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest
                r3 = 0
                r0.<init>(r3)
                r1.FlutterError = r4
                java.lang.Object r6 = r6.ColorUtils(r0, r1)
                if (r6 != r2) goto L7f
                return r2
            L7f:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApiCompanion(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[PHI: r4
          0x0034: PHI (r4v10 br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1) = 
          (r4v9 br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1)
          (r4v12 br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1)
         binds: [B:11:0x0032, B:8:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r8) throws java.lang.Exception {
            /*
                r0 = 0
                r1 = r8[r0]
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler) r1
                r2 = 1
                r8 = r8[r2]
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r3 = 2
                int r4 = r3 % r3
                boolean r4 = r8 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1
                r4 = r4 ^ r2
                if (r4 == 0) goto L13
                goto L3a
            L13:
                int r4 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r4 = r4 + 25
                int r5 = r4 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r5
                int r4 = r4 % r3
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r4 == 0) goto L2c
                r4 = r8
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1 r4 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1) r4
                int r6 = r4.FlutterError
                r6 = r6 & r5
                r7 = 34
                int r7 = r7 / r0
                if (r6 == 0) goto L3a
                goto L34
            L2c:
                r4 = r8
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1 r4 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1) r4
                int r0 = r4.FlutterError
                r0 = r0 & r5
                if (r0 == 0) goto L3a
            L34:
                int r8 = r4.FlutterError
                int r8 = r8 + r5
                r4.FlutterError = r8
                goto L3f
            L3a:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1 r4 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$completeKeyClaim$1
                r4.<init>(r1, r8)
            L3f:
                java.lang.Object r8 = r4.IsEnabledMessage
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r5 = r4.FlutterError
                if (r5 == 0) goto L60
                if (r5 != r2) goto L58
                int r0 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r0 = r0 + 77
                int r1 = r0 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r1
                int r0 = r0 % r3
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7d
            L58:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L60:
                kotlin.ResultKt.throwOnFailure(r8)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r8 = r1.FlutterError
                br.com.xpinc.pix.pix_service.model.CompleteKeyClaimRequest r1 = new br.com.xpinc.pix.pix_service.model.CompleteKeyClaimRequest
                r5 = 0
                r1.<init>(r5, r5)
                r4.FlutterError = r2
                java.lang.Object r8 = r8.ColorUtils(r1, r4)
                if (r8 != r0) goto L7d
                int r8 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r8 = r8 + 49
                int r1 = r8 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r1
                int r8 = r8 % r3
                return r0
            L7d:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r8 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r8
                java.lang.Object r8 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r8)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r7) throws java.lang.Exception {
            /*
                r0 = 0
                r1 = r7[r0]
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler) r1
                r2 = 1
                r7 = r7[r2]
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r3 = 2
                int r4 = r3 % r3
                boolean r4 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV3Limits$1
                if (r4 == 0) goto L21
                r4 = r7
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV3Limits$1 r4 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV3Limits$1) r4
                int r5 = r4.FlutterError
                r6 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r5 & r6
                if (r5 == 0) goto L21
                int r7 = r4.FlutterError
                int r7 = r7 + r6
                r4.FlutterError = r7
                goto L2f
            L21:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV3Limits$1 r4 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV3Limits$1
                r4.<init>(r1, r7)
                int r7 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r7 = r7 + 37
                int r5 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r5
                int r7 = r7 % r3
            L2f:
                java.lang.Object r7 = r4.IsEnabledMessage
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r6 = r4.FlutterError
                if (r6 == 0) goto L55
                int r0 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r0 = r0 + 81
                int r1 = r0 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r1
                int r0 = r0 % r3
                if (r0 != 0) goto L47
                if (r6 != 0) goto L4d
                goto L49
            L47:
                if (r6 != r2) goto L4d
            L49:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L71
            L4d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L55:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r7 = r1.FlutterError
                r4.FlutterError = r2
                java.lang.Object r7 = r7.IsEnabledMessageCompanion(r4)
                if (r7 != r5) goto L71
                int r7 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r7 = r7 + 85
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r7 = r7 % r3
                if (r7 == 0) goto L70
                r7 = 55
                int r7 = r7 / r0
            L70:
                return r5
            L71:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ColorUtils(java.lang.Object[]):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ArtificialStackFrames(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.limits.PixLimitTabsResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 65
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV4Limits$1
                if (r1 == 0) goto L20
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV4Limits$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV4Limits$1) r1
                int r2 = r1.ColorUtils
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r6 = r1.ColorUtils
                int r6 = r6 + r3
                r1.ColorUtils = r6
                goto L25
            L20:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV4Limits$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixV4Limits$1
                r1.<init>(r5, r6)
            L25:
                java.lang.Object r6 = r1.IsEnabledMessage
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtils
                r4 = 1
                if (r3 == 0) goto L4c
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 21
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L3e
                if (r3 != 0) goto L44
                goto L40
            L3e:
                if (r3 != r4) goto L44
            L40:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L6a
            L44:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L4c:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r5.FlutterError
                r1.ColorUtils = r4
                java.lang.Object r6 = r6.IsEnabledMessage(r1)
                if (r6 != r2) goto L6a
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 11
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 != 0) goto L65
                return r2
            L65:
                r6 = 0
                r6.hashCode()
                throw r6
            L6a:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ArtificialStackFrames(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object FlutterError(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.LimitValidationResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 43
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimits$1
                if (r1 == 0) goto L20
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimits$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimits$1) r1
                int r2 = r1.IsEnabledMessage
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r7 = r1.IsEnabledMessage
                int r7 = r7 + r3
                r1.IsEnabledMessage = r7
                goto L25
            L20:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimits$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimits$1
                r1.<init>(r6, r7)
            L25:
                java.lang.Object r7 = r1.IsEnabledMessageCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.IsEnabledMessage
                r4 = 1
                r5 = 0
                if (r3 == 0) goto L51
                if (r3 != r4) goto L49
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 15
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L42
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5f
            L42:
                kotlin.ResultKt.throwOnFailure(r7)
                r5.hashCode()
                throw r5
            L49:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L51:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r7 = r6.FlutterError
                r1.IsEnabledMessage = r4
                java.lang.Object r7 = r7.FlutterError(r5, r1)
                if (r7 != r2) goto L5f
                return r2
            L5f:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.FlutterError(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object WakelockPlusApiCompanioncodec2(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1
                if (r1 == 0) goto L39
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 107
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L33
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1) r1
                int r2 = r1.IsEnabledMessageCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L39
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 33
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r6 = r6 % r0
                if (r6 == 0) goto L2d
                int r6 = r1.IsEnabledMessageCompanion
                int r6 = r6 % r3
                r1.IsEnabledMessageCompanion = r6
                goto L47
            L2d:
                int r6 = r1.IsEnabledMessageCompanion
                int r6 = r6 + r3
                r1.IsEnabledMessageCompanion = r6
                goto L47
            L33:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1 r6 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1) r6
                int r6 = r6.IsEnabledMessageCompanion
                r6 = 0
                throw r6
            L39:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixUserLimitOperationWindows$1
                r1.<init>(r5, r6)
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r6 = r6 + 19
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r6 = r6 % r0
            L47:
                java.lang.Object r6 = r1.IsEnabledMessage
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.IsEnabledMessageCompanion
                r4 = 1
                if (r3 == 0) goto L77
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 59
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L60
                if (r3 != 0) goto L6f
                goto L62
            L60:
                if (r3 != r4) goto L6f
            L62:
                kotlin.ResultKt.throwOnFailure(r6)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 101
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                goto L85
            L6f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L77:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r5.FlutterError
                r1.IsEnabledMessageCompanion = r4
                java.lang.Object r6 = r6.ColorUtilsCompanion(r1)
                if (r6 != r2) goto L85
                return r2
            L85:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApiCompanioncodec2(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ColorUtils(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.limits.ChangePixLimitOperationWindowResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 59
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                r2 = 0
                if (r1 == 0) goto L86
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimitOperationWindow$1
                if (r1 == 0) goto L23
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimitOperationWindow$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimitOperationWindow$1) r1
                int r3 = r1.ColorUtilsCompanion
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 & r4
                if (r3 == 0) goto L23
                int r7 = r1.ColorUtilsCompanion
                int r7 = r7 + r4
                r1.ColorUtilsCompanion = r7
                goto L35
            L23:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimitOperationWindow$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimitOperationWindow$1
                r1.<init>(r6, r7)
                int r7 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r7 = r7 + 111
                int r3 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r3
                int r7 = r7 % r0
                if (r7 != 0) goto L35
                int r7 = r0 / 5
            L35:
                java.lang.Object r7 = r1.IsEnabledMessage
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r1.ColorUtilsCompanion
                r5 = 1
                if (r4 == 0) goto L5c
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 55
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r3
                int r1 = r1 % r0
                if (r1 == 0) goto L4e
                if (r4 != 0) goto L54
                goto L50
            L4e:
                if (r4 != r5) goto L54
            L50:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L73
            L54:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L5c:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r7 = r6.FlutterError
                r1.ColorUtilsCompanion = r5
                java.lang.Object r7 = r7.FlutterError(r2, r1)
                if (r7 != r3) goto L73
                int r7 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r7 = r7 + 93
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r7 = r7 % r0
                return r3
            L73:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 105
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r3
                int r1 = r1 % r0
                if (r1 != 0) goto L85
                return r7
            L85:
                throw r2
            L86:
                boolean r7 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$changePixLimitOperationWindow$1
                r2.hashCode()
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ColorUtils(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object _BOUNDARY(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.TransferPixKeyResponse> r7) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 203
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler._BOUNDARY(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ICustomTabsCallback(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ValidationResponseV2> r9) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 204
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ICustomTabsCallback(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ICustomTabsCallbackStub(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ValidationResponseV2> r7) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 213
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ICustomTabsCallbackStub(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object WakelockPlusApiCompanionExternalSyntheticLambda1(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.PixStatusResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixStatus$1
                r2 = 1
                r1 = r1 ^ r2
                if (r1 == 0) goto La
                goto L2c
            La:
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 45
                int r3 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r3
                int r1 = r1 % r0
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixStatus$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixStatus$1) r1
                int r3 = r1.IsEnabledMessage
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 & r4
                if (r3 == 0) goto L2c
                int r7 = r1.IsEnabledMessage
                int r7 = r7 + r4
                r1.IsEnabledMessage = r7
                int r7 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r7 = r7 + 57
                int r3 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r3
                int r7 = r7 % r0
                goto L31
            L2c:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixStatus$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$getPixStatus$1
                r1.<init>(r6, r7)
            L31:
                java.lang.Object r7 = r1.ColorUtilsCompanion
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r1.IsEnabledMessage
                r5 = 0
                if (r4 == 0) goto L5c
                if (r4 != r2) goto L54
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 101
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L4d
                kotlin.ResultKt.throwOnFailure(r7)
                goto L73
            L4d:
                kotlin.ResultKt.throwOnFailure(r7)
                r5.hashCode()
                throw r5
            L54:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L5c:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r7 = r6.FlutterError
                r1.IsEnabledMessage = r2
                java.lang.Object r7 = r7.IsEnabledMessageCompanion(r5, r1)
                if (r7 != r3) goto L73
                int r7 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r7 = r7 + 89
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r1
                int r7 = r7 % r0
                return r3
            L73:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApiCompanionExternalSyntheticLambda1(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object WakelockPlusApi(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.QrCodeDecodedDataResponse> r6) throws java.lang.Exception {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$decodeQrCode$1
                if (r1 == 0) goto L20
                r1 = r6
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$decodeQrCode$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$decodeQrCode$1) r1
                int r2 = r1.ColorUtilsCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r6 = r1.ColorUtilsCompanion
                int r6 = r6 + r3
                r1.ColorUtilsCompanion = r6
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 57
                int r2 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r6 = r6 % r0
                goto L25
            L20:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$decodeQrCode$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$decodeQrCode$1
                r1.<init>(r5, r6)
            L25:
                java.lang.Object r6 = r1.FlutterError
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.ColorUtilsCompanion
                r4 = 1
                if (r3 == 0) goto L55
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 29
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L3e
                if (r3 != 0) goto L4d
                goto L40
            L3e:
                if (r3 != r4) goto L4d
            L40:
                kotlin.ResultKt.throwOnFailure(r6)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 115
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                goto L73
            L4d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L55:
                kotlin.ResultKt.throwOnFailure(r6)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r6 = r5.FlutterError
                r1.ColorUtilsCompanion = r4
                r3 = 0
                java.lang.Object r6 = r6.IsEnabledMessage(r3, r1)
                if (r6 != r2) goto L73
                int r6 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r6 = r6 + 5
                int r1 = r6 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 == 0) goto L72
                r6 = 8
                int r6 = r6 / 0
            L72:
                return r2
            L73:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r6 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r6
                java.lang.Object r6 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r6)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ToggleMessageCompanion(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.PixDevolutionDataResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 37
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                r3 = 0
                if (r1 != 0) goto L72
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixDevolution$1
                if (r1 == 0) goto L2a
                int r2 = r2 + 51
                int r1 = r2 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r1
                int r2 = r2 % r0
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixDevolution$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixDevolution$1) r1
                int r2 = r1.ColorUtils
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r4
                if (r2 == 0) goto L2a
                int r7 = r1.ColorUtils
                int r7 = r7 + r4
                r1.ColorUtils = r7
                goto L2f
            L2a:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixDevolution$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixDevolution$1
                r1.<init>(r6, r7)
            L2f:
                java.lang.Object r7 = r1.ColorUtilsCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r1.ColorUtils
                r5 = 1
                if (r4 == 0) goto L51
                if (r4 != r5) goto L49
                kotlin.ResultKt.throwOnFailure(r7)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 113
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                goto L6b
            L49:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L51:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r7 = r6.FlutterError
                r1.ColorUtils = r5
                java.lang.Object r7 = r7.FlutterError(r3, r1)
                if (r7 != r2) goto L6b
                int r7 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r7 = r7 + 55
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r7 = r7 % r0
                if (r7 != 0) goto L6a
                return r2
            L6a:
                throw r3
            L6b:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                return r7
            L72:
                boolean r7 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$createPixDevolution$1
                r3.hashCode()
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ICustomTabsCallbackDefault(kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_service.model.ConfirmationResponse> r7) throws java.lang.Exception {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion
                int r1 = r1 + 21
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi = r2
                int r1 = r1 % r0
                boolean r1 = r7 instanceof br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestDevolutionTransaction$1
                if (r1 == 0) goto L20
                r1 = r7
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestDevolutionTransaction$1 r1 = (br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestDevolutionTransaction$1) r1
                int r2 = r1.IsEnabledMessageCompanion
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L20
                int r7 = r1.IsEnabledMessageCompanion
                int r7 = r7 + r3
                r1.IsEnabledMessageCompanion = r7
                goto L25
            L20:
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestDevolutionTransaction$1 r1 = new br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler$requestDevolutionTransaction$1
                r1.<init>(r6, r7)
            L25:
                java.lang.Object r7 = r1.ColorUtilsCompanion
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.IsEnabledMessageCompanion
                r4 = 0
                r5 = 1
                if (r3 == 0) goto L4e
                if (r3 != r5) goto L46
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 53
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L42
                kotlin.ResultKt.throwOnFailure(r7)
                goto L65
            L42:
                kotlin.ResultKt.throwOnFailure(r7)
                throw r4
            L46:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L4e:
                kotlin.ResultKt.throwOnFailure(r7)
                br.com.xpinc.pix.pix_service.api.IPixApiGeeService r7 = r6.FlutterError
                r1.IsEnabledMessageCompanion = r5
                java.lang.Object r7 = r7.FlutterError(r4, r1)
                if (r7 != r2) goto L65
                int r7 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r7 = r7 + 27
                int r1 = r7 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r1
                int r7 = r7 % r0
                return r2
            L65:
                br.com.xpinc.pix.pix_service.model.base.PixResponse r7 = (br.com.xpinc.pix.pix_service.model.base.PixResponse) r7
                java.lang.Object r7 = br.com.xpinc.pix.pix_service.model.base.PixResponseKt.ColorUtilsCompanion(r7)
                int r1 = br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.WakelockPlusApi
                int r1 = r1 + 45
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler.PixApiGeeRequestHandler.ICustomTabsCallbackDefault(kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final Object _CREATION(Continuation<? super ActionResponse> p0) {
            return ColorUtils(-698729443, FinanceStringExtKt.IsEnabledMessage(), new Object[]{this, p0}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 698729446);
        }

        public final Object WakelockPlusApiCompanionExternalSyntheticLambda0(Continuation<? super PixLimitTabsResponse> continuation) {
            return ColorUtils(2032152544, FinanceStringExtKt.IsEnabledMessage(), new Object[]{this, continuation}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -2032152542);
        }

        public final Object IsEnabledMessage(Continuation<? super ActionResponse> continuation) {
            return ColorUtils(-1100741374, FinanceStringExtKt.IsEnabledMessage(), new Object[]{this, continuation}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1100741374);
        }

        public static final /* synthetic */ IPixApiGeeService FlutterError(PixApiGeeRequestHandler pixApiGeeRequestHandler) {
            return (IPixApiGeeService) ColorUtils(235220709, FinanceStringExtKt.IsEnabledMessage(), new Object[]{pixApiGeeRequestHandler}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -235220708);
        }

        static {
            int i = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 59 / 0;
            }
        }
    }
}
