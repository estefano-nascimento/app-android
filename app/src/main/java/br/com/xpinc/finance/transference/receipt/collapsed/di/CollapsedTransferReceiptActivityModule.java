package br.com.xpinc.finance.transference.receipt.collapsed.di;

import android.content.Intent;
import android.os.Bundle;
import androidx.view.ViewModel;
import br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.CollapsedTransferReceiptAnalytics;
import br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.ICollapsedTransferReceiptAnalytics;
import br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity;
import br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptViewModel;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/collapsed/di/CollapsedTransferReceiptActivityModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/receipt/collapsed/domain/analytics/CollapsedTransferReceiptAnalytics;", "Lbr/com/xpinc/finance/transference/receipt/collapsed/domain/analytics/ICollapsedTransferReceiptAnalytics;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/receipt/collapsed/domain/analytics/CollapsedTransferReceiptAnalytics;)Lbr/com/xpinc/finance/transference/receipt/collapsed/domain/analytics/ICollapsedTransferReceiptAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CollapsedTransferReceiptActivityModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract ICollapsedTransferReceiptAnalytics ColorUtils(CollapsedTransferReceiptAnalytics p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(CollapsedTransferReceiptViewModel p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/collapsed/di/CollapsedTransferReceiptActivityModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptActivity;", "p0", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "FlutterError", "(Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptActivity;)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ReceiptVO FlutterError(CollapsedTransferReceiptActivity p0) {
            Bundle extras;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 13;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.getIntent();
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent == null || (extras = intent.getExtras()) == null) {
                return null;
            }
            int i3 = ColorUtilsCompanion + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            ReceiptVO receiptVO = (ReceiptVO) extras.getParcelable("billet_information");
            if (i4 != 0) {
                int i5 = 69 / 0;
            }
            int i6 = ColorUtilsCompanion + 43;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return receiptVO;
        }

        @Provides
        @JvmStatic
        public final String ColorUtilsCompanion(ReceiptVO p0) {
            int i = 2 % 2;
            if (p0 != null) {
                int i2 = ColorUtilsCompanion + 39;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    p0.getScreenView();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                String screenView = p0.getScreenView();
                if (screenView != null) {
                    return screenView;
                }
            }
            int i3 = FlutterError + 19;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return "ContaDigital_transferir_entre_meus_saldos_sucesso";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final String ColorUtilsCompanion(ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(receiptVO);
        int i4 = FlutterError + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final ReceiptVO ColorUtils(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVO receiptVOFlutterError = INSTANCE.FlutterError(collapsedTransferReceiptActivity);
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return receiptVOFlutterError;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 125;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
