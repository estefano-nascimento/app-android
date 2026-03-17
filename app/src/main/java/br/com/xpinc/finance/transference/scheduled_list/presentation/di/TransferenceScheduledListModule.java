package br.com.xpinc.finance.transference.scheduled_list.presentation.di;

import android.os.Bundle;
import androidx.view.ViewModel;
import br.com.xpinc.finance.transference.scheduled_list.data.repository.ITransferenceScheduledListRepository;
import br.com.xpinc.finance.transference.scheduled_list.data.repository.TransferenceScheduledListRepository;
import br.com.xpinc.finance.transference.scheduled_list.domain.interactor.ITransferenceScheduledListInteractor;
import br.com.xpinc.finance.transference.scheduled_list.domain.interactor.TransferenceScheduledListInteractor;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.finance.transference.scheduled_list.presentation.ITransferenceScheduledListUIModel;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListUIModel;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0007\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/di/TransferenceScheduledListModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/interactor/TransferenceScheduledListInteractor;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/interactor/ITransferenceScheduledListInteractor;", "FlutterError", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/interactor/TransferenceScheduledListInteractor;)Lbr/com/xpinc/finance/transference/scheduled_list/domain/interactor/ITransferenceScheduledListInteractor;", "Lbr/com/xpinc/finance/transference/scheduled_list/data/repository/TransferenceScheduledListRepository;", "Lbr/com/xpinc/finance/transference/scheduled_list/data/repository/ITransferenceScheduledListRepository;", "(Lbr/com/xpinc/finance/transference/scheduled_list/data/repository/TransferenceScheduledListRepository;)Lbr/com/xpinc/finance/transference/scheduled_list/data/repository/ITransferenceScheduledListRepository;", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListUIModel;", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/ITransferenceScheduledListUIModel;", "(Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListUIModel;)Lbr/com/xpinc/finance/transference/scheduled_list/presentation/ITransferenceScheduledListUIModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class TransferenceScheduledListModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(TransferenceScheduledListViewModel p0);

    @Binds
    public abstract ITransferenceScheduledListUIModel ColorUtils(TransferenceScheduledListUIModel p0);

    @Binds
    public abstract ITransferenceScheduledListRepository FlutterError(TransferenceScheduledListRepository p0);

    @Binds
    public abstract ITransferenceScheduledListInteractor FlutterError(TransferenceScheduledListInteractor p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/di/TransferenceScheduledListModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListActivity;", "p0", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "FlutterError", "(Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListActivity;)Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final FutureWithdrawalVO FlutterError(TransferenceScheduledListActivity p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.getIntent().getExtras();
                futureWithdrawalVO.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Bundle extras = p0.getIntent().getExtras();
            futureWithdrawalVO = extras != null ? (FutureWithdrawalVO) extras.getParcelable("bundle_withdrawal_items") : null;
            int i3 = ColorUtilsCompanion + 93;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return futureWithdrawalVO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final FutureWithdrawalVO IsEnabledMessageCompanion(TransferenceScheduledListActivity transferenceScheduledListActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FutureWithdrawalVO futureWithdrawalVOFlutterError = INSTANCE.FlutterError(transferenceScheduledListActivity);
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return futureWithdrawalVOFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
