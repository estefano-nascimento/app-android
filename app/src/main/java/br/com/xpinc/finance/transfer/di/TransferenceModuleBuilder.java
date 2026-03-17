package br.com.xpinc.finance.transfer.di;

import br.com.xpinc.finance.transference.commons.pattern.command.GetDuplicityWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.GetLimitsWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.GetOverdraftWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetDuplicityWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetLimitsWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetOverdraftWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.TransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.TransferenceService;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/transfer/di/TransferenceModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/commons/pattern/command/GetDuplicityWarningBottomSheetCommand;", "p0", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetDuplicityWarningBottomSheetCommand;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/commons/pattern/command/GetDuplicityWarningBottomSheetCommand;)Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetDuplicityWarningBottomSheetCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/GetLimitsWarningBottomSheetCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetLimitsWarningBottomSheetCommand;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/commons/pattern/command/GetLimitsWarningBottomSheetCommand;)Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetLimitsWarningBottomSheetCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/GetOverdraftWarningBottomSheetCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetOverdraftWarningBottomSheetCommand;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/commons/pattern/command/GetOverdraftWarningBottomSheetCommand;)Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetOverdraftWarningBottomSheetCommand;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class TransferenceModuleBuilder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Binds
    public abstract IGetDuplicityWarningBottomSheetCommand ColorUtilsCompanion(GetDuplicityWarningBottomSheetCommand p0);

    @Binds
    public abstract IGetLimitsWarningBottomSheetCommand IsEnabledMessage(GetLimitsWarningBottomSheetCommand p0);

    @Binds
    public abstract IGetOverdraftWarningBottomSheetCommand IsEnabledMessageCompanion(GetOverdraftWarningBottomSheetCommand p0);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transfer/di/TransferenceModuleBuilder$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p1", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;)Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ITransferenceRequestHandler IsEnabledMessageCompanion(Retrofit p0, UserSessionManager p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(TransferenceService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            TransferenceRequestHandler transferenceRequestHandler = new TransferenceRequestHandler((TransferenceService) objIsEnabledMessage, p1.ColorUtilsCompanion());
            int i2 = IsEnabledMessage + 73;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 6 / 0;
            }
            return transferenceRequestHandler;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ITransferenceRequestHandler IsEnabledMessageCompanion(Retrofit retrofit, UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ITransferenceRequestHandler iTransferenceRequestHandlerIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit, userSessionManager);
        int i4 = FlutterError + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
        return iTransferenceRequestHandlerIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtils + 107;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 51 / 0;
        }
    }
}
