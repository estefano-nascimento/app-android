package br.com.xpinc.financeui.bankcontacts.di;

import br.com.xpinc.financeui.bankcontacts.service.BankContactsService;
import br.com.xpinc.financeui.bankcontacts.service.IBankContactsService;
import br.com.xpinc.financeui.bankcontacts.service.api.BankContactsAPIService;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/di/BankContactsModuleBuilder;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class BankContactsModuleBuilder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessage;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/di/BankContactsModuleBuilder$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/financeui/bankcontacts/service/IBankContactsService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/financeui/bankcontacts/service/IBankContactsService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final IBankContactsService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(BankContactsAPIService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            BankContactsService bankContactsService = new BankContactsService((BankContactsAPIService) objIsEnabledMessage);
            int i2 = FlutterError + 117;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return bankContactsService;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final IBankContactsService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IBankContactsService iBankContactsServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iBankContactsServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 93;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 15 / 0;
        }
    }
}
