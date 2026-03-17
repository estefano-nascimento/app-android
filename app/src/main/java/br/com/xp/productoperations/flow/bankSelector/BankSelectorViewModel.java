package br.com.xp.productoperations.flow.bankSelector;

import androidx.view.MutableLiveData;
import br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative;
import br.com.xp.productoperations.flow.bankSelector.data.BankSelectorRepository;
import br.com.xp.productoperations.redemption.data.model.BankAccount;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00158\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017R&\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00180\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\r\u0010\u0017R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/BankSelectorViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xp/productoperations/flow/bankSelector/data/BankSelectorRepository;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "<init>", "(Lbr/com/xp/productoperations/flow/bankSelector/data/BankSelectorRepository;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "FlutterError", "()V", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "ColorUtils", "(Lbr/com/xp/productoperations/redemption/data/model/BankAccount;)V", "WakelockPlusApiCompanion", "Lbr/com/xp/productoperations/flow/bankSelector/data/BankSelectorRepository;", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankSelectorViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Unit> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<RedemptionInformative> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<List<BankAccount>> ColorUtils;
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final BankSelectorRepository IsEnabledMessage;

    @Inject
    public BankSelectorViewModel(BankSelectorRepository bankSelectorRepository, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(bankSelectorRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = bankSelectorRepository;
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.FlutterError = new MutableLiveData<>();
        this.ColorUtils = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>();
    }

    public final void FlutterError() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<BankAccount>> singleObserveOn = this.IsEnabledMessage.IsEnabledMessageCompanion().subscribeOn(this.ColorUtilsCompanion).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.flow.bankSelector.BankSelectorViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    BankSelectorViewModel.$r8$lambda$muT72iYki2vCWa3CzproKw7GBao(this.IsEnabledMessageCompanion, (List) obj);
                    throw null;
                }
                Unit unit$r8$lambda$muT72iYki2vCWa3CzproKw7GBao = BankSelectorViewModel.$r8$lambda$muT72iYki2vCWa3CzproKw7GBao(this.IsEnabledMessageCompanion, (List) obj);
                int i4 = IsEnabledMessage + 57;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return unit$r8$lambda$muT72iYki2vCWa3CzproKw7GBao;
                }
                throw null;
            }
        };
        Consumer<? super List<BankAccount>> consumer = new Consumer() { // from class: br.com.xp.productoperations.flow.bankSelector.BankSelectorViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BankSelectorViewModel.$r8$lambda$8zFTJn3cDqO95xuCITtVfUXP13w(function1, obj);
                int i5 = ColorUtilsCompanion + 25;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.flow.bankSelector.BankSelectorViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                BankSelectorViewModel bankSelectorViewModel = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return BankSelectorViewModel.$r8$lambda$r8QCeRfV1pVaqFK91UHNUOIheMY(bankSelectorViewModel, th);
                }
                Unit unit$r8$lambda$r8QCeRfV1pVaqFK91UHNUOIheMY = BankSelectorViewModel.$r8$lambda$r8QCeRfV1pVaqFK91UHNUOIheMY(bankSelectorViewModel, th);
                int i5 = 20 / 0;
                return unit$r8$lambda$r8QCeRfV1pVaqFK91UHNUOIheMY;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.flow.bankSelector.BankSelectorViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                BankSelectorViewModel.$r8$lambda$TaSclQ5kZjGTYtfZ5W84QM3UEHg(function12, obj);
                int i5 = ColorUtils + 17;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = ToggleMessage + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 68 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ToggleMessage + 53;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessage + 29;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 8 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(BankSelectorViewModel bankSelectorViewModel, List list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankSelectorViewModel, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bankSelectorViewModel, "");
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            bankSelectorViewModel.FlutterError.setValue(Unit.INSTANCE);
        } else {
            int i3 = ToggleMessage + 47;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            bankSelectorViewModel.ColorUtils.setValue(list);
            int i5 = Messages_gKt + 125;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(BankSelectorViewModel bankSelectorViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankSelectorViewModel, "");
            bankSelectorViewModel.FlutterError.setValue(Unit.INSTANCE);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bankSelectorViewModel, "");
        bankSelectorViewModel.FlutterError.setValue(Unit.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 55;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(BankAccount p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RedemptionInformative bankAccountInformation = p0.getBankAccountInformation();
        if (bankAccountInformation != null) {
            int i4 = Messages_gKt + 43;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            this.Messages_gKt.setValue(bankAccountInformation);
        }
        int i6 = ToggleMessage + 85;
        Messages_gKt = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<RedemptionInformative> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 93;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<RedemptionInformative> mutableLiveData = this.Messages_gKt;
        int i4 = i2 + 77;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Unit> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<List<BankAccount>> ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        MutableLiveData<List<BankAccount>> mutableLiveData = this.ColorUtils;
        int i5 = i3 + 97;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public static /* synthetic */ Unit $r8$lambda$r8QCeRfV1pVaqFK91UHNUOIheMY(BankSelectorViewModel bankSelectorViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(bankSelectorViewModel);
            throw null;
        }
        Unit unitFlutterError = FlutterError(bankSelectorViewModel);
        int i3 = Messages_gKt + 21;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unitFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$muT72iYki2vCWa3CzproKw7GBao(BankSelectorViewModel bankSelectorViewModel, List list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(bankSelectorViewModel, list);
        int i4 = Messages_gKt + 99;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$TaSclQ5kZjGTYtfZ5W84QM3UEHg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$8zFTJn3cDqO95xuCITtVfUXP13w(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = Messages_gKt + 75;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
