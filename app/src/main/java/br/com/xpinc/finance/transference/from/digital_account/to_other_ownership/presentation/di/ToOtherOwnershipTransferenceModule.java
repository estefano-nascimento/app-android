package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.di;

import android.content.Intent;
import android.net.Uri;
import androidx.view.ViewModel;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.commons.model.TransferType;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.data.IToThirdPartyTransferenceRepository;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.data.ToThirdPartyTransferenceRepository;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor.IToOtherOwnershipTransferenceInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor.ToOtherOwnershipTransferenceInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.ToOtherXPAccountMapper;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.UsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.IToOtherOwnershipTransferenceUIModel;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceUIModel;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountResponse;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000b\u0010\u0013J)\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u00180\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0007\u0010\u0019J#\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00152\u0006\u0010\u0005\u001a\u00020\u001aH'¢\u0006\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/di/ToOtherOwnershipTransferenceModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/interactor/ToOtherOwnershipTransferenceInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/interactor/IToOtherOwnershipTransferenceInteractor;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/interactor/ToOtherOwnershipTransferenceInteractor;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/interactor/IToOtherOwnershipTransferenceInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/data/ToThirdPartyTransferenceRepository;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/data/IToThirdPartyTransferenceRepository;", "FlutterError", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/data/ToThirdPartyTransferenceRepository;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/data/IToThirdPartyTransferenceRepository;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceUIModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/IToOtherOwnershipTransferenceUIModel;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceUIModel;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/IToOtherOwnershipTransferenceUIModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/mapper/TransferReceiptVOMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountResponse;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/mapper/TransferReceiptVOMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/mapper/ToOtherXPAccountMapper;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/mapper/ToOtherXPAccountMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ToOtherOwnershipTransferenceModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract IToOtherOwnershipTransferenceInteractor ColorUtilsCompanion(ToOtherOwnershipTransferenceInteractor p0);

    @Binds
    public abstract IToOtherOwnershipTransferenceUIModel ColorUtilsCompanion(ToOtherOwnershipTransferenceUIModel p0);

    @Binds
    public abstract IToThirdPartyTransferenceRepository FlutterError(ToThirdPartyTransferenceRepository p0);

    @Binds
    public abstract IMapper<UsingAnXPAccount, TransferenceToOtherXPAccountRequest> IsEnabledMessage(ToOtherXPAccountMapper p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel IsEnabledMessageCompanion(ToOtherOwnershipTransferenceViewModel p0);

    @Binds
    public abstract IMapper<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>, ReceiptVO> IsEnabledMessageCompanion(TransferReceiptVOMapper p0);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/di/ToOtherOwnershipTransferenceModule$Companion;", "", "<init>", "()V", "Ljava/util/UUID;", "FlutterError", "()Ljava/util/UUID;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;", "p0", "Lbr/com/xpinc/finance/transference/commons/model/TransferType;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;)Lbr/com/xpinc/finance/transference/commons/model/TransferType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final UUID FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "");
            int i4 = IsEnabledMessageCompanion + 33;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return uuidRandomUUID;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final IUsingXPAccountTransferenceBuilder IsEnabledMessageCompanion() {
            int i = 2 % 2;
            UsingXPAccountTransferenceBuilder usingXPAccountTransferenceBuilder = new UsingXPAccountTransferenceBuilder();
            int i2 = ColorUtils + 1;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return usingXPAccountTransferenceBuilder;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final TransferType ColorUtils(ToOtherOwnershipTransferenceActivity p0) {
            String queryParameter;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent != null) {
                int i2 = IsEnabledMessageCompanion + 37;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Uri data = intent.getData();
                if (data != null && (queryParameter = data.getQueryParameter("transfer_type")) != null) {
                    int i4 = IsEnabledMessageCompanion + 43;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i5 = Integer.parseInt(queryParameter);
                        TransferType.Companion companion = TransferType.INSTANCE;
                        TransferType.Companion.IsEnabledMessage(i5);
                        throw null;
                    }
                    int i6 = Integer.parseInt(queryParameter);
                    TransferType.Companion companion2 = TransferType.INSTANCE;
                    TransferType transferTypeIsEnabledMessage = TransferType.Companion.IsEnabledMessage(i6);
                    if (transferTypeIsEnabledMessage != null) {
                        return transferTypeIsEnabledMessage;
                    }
                }
            }
            TransferType transferType = TransferType.THIRD_PERSON;
            int i7 = IsEnabledMessageCompanion + 53;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return transferType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final UUID FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.FlutterError();
        }
        companion.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final TransferType ColorUtils(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferType transferTypeColorUtils = INSTANCE.ColorUtils(toOtherOwnershipTransferenceActivity);
        if (i3 == 0) {
            int i4 = 82 / 0;
        }
        return transferTypeColorUtils;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final IUsingXPAccountTransferenceBuilder IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilderIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion();
        int i3 = ColorUtils + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iUsingXPAccountTransferenceBuilderIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtilsCompanion + 107;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
