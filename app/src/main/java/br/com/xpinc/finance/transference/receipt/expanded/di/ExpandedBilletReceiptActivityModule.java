package br.com.xpinc.finance.transference.receipt.expanded.di;

import android.content.Intent;
import android.os.Bundle;
import androidx.view.ViewModel;
import br.com.xpinc.finance.transference.receipt.expanded.domain.analytics.ExpandedTransferReceiptAnalytics;
import br.com.xpinc.finance.transference.receipt.expanded.domain.analytics.IExpandedTransferReceiptAnalytics;
import br.com.xpinc.finance.transference.receipt.expanded.domain.model.TransferReceiptInformation;
import br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity;
import br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptViewModel;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/expanded/di/ExpandedBilletReceiptActivityModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/receipt/expanded/domain/analytics/ExpandedTransferReceiptAnalytics;", "Lbr/com/xpinc/finance/transference/receipt/expanded/domain/analytics/IExpandedTransferReceiptAnalytics;", "FlutterError", "(Lbr/com/xpinc/finance/transference/receipt/expanded/domain/analytics/ExpandedTransferReceiptAnalytics;)Lbr/com/xpinc/finance/transference/receipt/expanded/domain/analytics/IExpandedTransferReceiptAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ExpandedBilletReceiptActivityModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract IExpandedTransferReceiptAnalytics FlutterError(ExpandedTransferReceiptAnalytics p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(ExpandedTransferReceiptViewModel p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/expanded/di/ExpandedBilletReceiptActivityModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptActivity;", "p0", "Lbr/com/xpinc/finance/transference/receipt/expanded/domain/model/TransferReceiptInformation;", "FlutterError", "(Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptActivity;)Lbr/com/xpinc/finance/transference/receipt/expanded/domain/model/TransferReceiptInformation;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/receipt/expanded/domain/model/TransferReceiptInformation;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final TransferReceiptInformation FlutterError(ExpandedTransferReceiptActivity p0) {
            TransferReceiptInformation transferReceiptInformation;
            Bundle extras;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent == null || (extras = intent.getExtras()) == null) {
                transferReceiptInformation = null;
            } else {
                transferReceiptInformation = (TransferReceiptInformation) extras.getParcelable("billet_information");
                int i2 = IsEnabledMessage + 125;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
            }
            int i4 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return transferReceiptInformation;
        }

        @Provides
        @JvmStatic
        public final String ColorUtilsCompanion(TransferReceiptInformation p0) {
            String screenView;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                screenView = p0.getReceiptVO().getScreenView();
                int i3 = 12 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                screenView = p0.getReceiptVO().getScreenView();
            }
            int i4 = IsEnabledMessage + 101;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return screenView;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final TransferReceiptInformation IsEnabledMessage(ExpandedTransferReceiptActivity expandedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TransferReceiptInformation transferReceiptInformationFlutterError = INSTANCE.FlutterError(expandedTransferReceiptActivity);
        int i4 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return transferReceiptInformationFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessage(TransferReceiptInformation transferReceiptInformation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(transferReceiptInformation);
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return strColorUtilsCompanion;
    }

    static {
        int i = FlutterError + 15;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
