package br.com.xpinc.finance.transference.ted.presentation.di;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.ViewModel;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.DigitalAccountFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import br.com.xpinc.finance.financecomponents.otp.IOtpCommand;
import br.com.xpinc.finance.financecomponents.otp.OtpCommand;
import br.com.xpinc.finance.navigations.model.transference.ToTEDNavDirection;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.data.repository.ITransferenceUsingAgencyAndAccountRepository;
import br.com.xpinc.finance.transference.ted.data.repository.TransferenceUsingAgencyAndAccountRepository;
import br.com.xpinc.finance.transference.ted.domain.interactor.ITransferenceUsingAgencyAndAccountInteractor;
import br.com.xpinc.finance.transference.ted.domain.interactor.TransferenceUsingAgencyAndAccountInteractor;
import br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper;
import br.com.xpinc.finance.transference.ted.domain.mapper.ToTransferenceUsingAgencyAndAccountRequestMapper;
import br.com.xpinc.finance.transference.ted.domain.model.ContactBankData;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.domain.pattern.TransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.presentation.ITransferenceUsingAgencyAndAccountUIModel;
import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountUIModel;
import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel;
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
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000f\u0010\u0015J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00122\u0006\u0010\u0005\u001a\u00020\u0016H'¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001aH'¢\u0006\u0004\b\u0018\u0010\u001cJ\u0017\u0010\u000f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001dH'¢\u0006\u0004\b\u000f\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020 H'¢\u0006\u0004\b\"\u0010#J\u0017\u0010\u0018\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020$H'¢\u0006\u0004\b\u0018\u0010&"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/di/TransferenceUsingAgencyAndAccountModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/ted/domain/interactor/TransferenceUsingAgencyAndAccountInteractor;", "Lbr/com/xpinc/finance/transference/ted/domain/interactor/ITransferenceUsingAgencyAndAccountInteractor;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ted/domain/interactor/TransferenceUsingAgencyAndAccountInteractor;)Lbr/com/xpinc/finance/transference/ted/domain/interactor/ITransferenceUsingAgencyAndAccountInteractor;", "Lbr/com/xpinc/finance/transference/ted/data/repository/TransferenceUsingAgencyAndAccountRepository;", "Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/ted/data/repository/TransferenceUsingAgencyAndAccountRepository;)Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;", "Lbr/com/xpinc/finance/transference/ted/domain/mapper/ReceiptMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "(Lbr/com/xpinc/finance/transference/ted/domain/mapper/ReceiptMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/ted/domain/mapper/ToTransferenceUsingAgencyAndAccountRequestMapper;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "FlutterError", "(Lbr/com/xpinc/finance/transference/ted/domain/mapper/ToTransferenceUsingAgencyAndAccountRequestMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountUIModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/ITransferenceUsingAgencyAndAccountUIModel;", "(Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountUIModel;)Lbr/com/xpinc/finance/transference/ted/presentation/ITransferenceUsingAgencyAndAccountUIModel;", "Lbr/com/xpinc/finance/financecomponents/otp/OtpCommand;", "Lbr/com/xpinc/finance/financecomponents/otp/IOtpCommand;", "(Lbr/com/xpinc/finance/financecomponents/otp/OtpCommand;)Lbr/com/xpinc/finance/financecomponents/otp/IOtpCommand;", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;)Landroidx/appcompat/app/AppCompatActivity;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/DigitalAccountFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "(Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/DigitalAccountFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class TransferenceUsingAgencyAndAccountModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract ITransferenceUsingAgencyAndAccountInteractor ColorUtils(TransferenceUsingAgencyAndAccountInteractor p0);

    @Binds
    public abstract IOtpCommand ColorUtilsCompanion(OtpCommand p0);

    @Binds
    public abstract ITransferenceUsingAgencyAndAccountRepository ColorUtilsCompanion(TransferenceUsingAgencyAndAccountRepository p0);

    @Binds
    public abstract IMapper<TransferenceUsingAgencyAndAccountV2Response, ReceiptVO> ColorUtilsCompanion(ReceiptMapper p0);

    @Binds
    public abstract IDigitalAccountFeatureToggle FlutterError(DigitalAccountFeatureToggle p0);

    @Binds
    public abstract ITransferenceUsingAgencyAndAccountUIModel FlutterError(TransferenceUsingAgencyAndAccountUIModel p0);

    @Binds
    public abstract IMapper<TransferenceUsingAgencyAndAccountV2Request, TransferenceUsingAgencyAndAccountV2Request> FlutterError(ToTransferenceUsingAgencyAndAccountRequestMapper p0);

    @Binds
    public abstract AppCompatActivity IsEnabledMessage(TransferenceUsingAgencyAndAccountActivity p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountViewModel p0);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0005\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/di/TransferenceUsingAgencyAndAccountModule$Companion;", "", "<init>", "()V", "", "ColorUtils", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;)Z", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "(Ljava/lang/String;)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "Lbr/com/xpinc/finance/transference/ted/domain/model/ContactBankData;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;)Lbr/com/xpinc/finance/transference/ted/domain/model/ContactBankData;", "Landroid/content/res/Resources;", "FlutterError", "(Landroid/content/res/Resources;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils + 107;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "");
                return string;
            }
            Intrinsics.checkNotNullExpressionValue(UUID.randomUUID().toString(), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final boolean ColorUtilsCompanion(TransferenceUsingAgencyAndAccountActivity p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent != null) {
                int i2 = ColorUtils + 53;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    return extras.getBoolean("is_to_same_ownership");
                }
            }
            int i4 = IsEnabledMessage + 5;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final ITransferenceUsingAgencyAndAccountBuilder ColorUtils(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = new TransferenceUsingAgencyAndAccountBuilder(p0);
            int i2 = IsEnabledMessage + 71;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return transferenceUsingAgencyAndAccountBuilder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final ContactBankData IsEnabledMessage(TransferenceUsingAgencyAndAccountActivity p0) {
            Bundle extras;
            int i = 2 % 2;
            int i2 = ColorUtils + 27;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.getIntent();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent == null || (extras = intent.getExtras()) == null) {
                return null;
            }
            int i3 = ColorUtils + 111;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            ToTEDNavDirection.FromBankContacts fromBankContacts = (ToTEDNavDirection.FromBankContacts) extras.getParcelable("bank_data");
            if (fromBankContacts != null) {
                return new ContactBankData(fromBankContacts.getFullName(), fromBankContacts.getTaxIdNumber(), fromBankContacts.getBankName(), fromBankContacts.getBankCode(), fromBankContacts.getIspbCode(), fromBankContacts.getAgency(), fromBankContacts.getAccountNumber(), fromBankContacts.getAccountType());
            }
            return null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final String FlutterError(Resources p0) {
            String string;
            int i = 2 % 2;
            int i2 = ColorUtils + 59;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                string = p0.getString(R.string.WakelockPlusApiCompanion);
                Intrinsics.checkNotNullExpressionValue(string, "");
                int i3 = 37 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                string = p0.getString(R.string.WakelockPlusApiCompanion);
                Intrinsics.checkNotNullExpressionValue(string, "");
            }
            int i4 = ColorUtils + 3;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return string;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final String IsEnabledMessage() {
        String strColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            strColorUtils = INSTANCE.ColorUtils();
            int i3 = 91 / 0;
        } else {
            strColorUtils = INSTANCE.ColorUtils();
        }
        int i4 = ColorUtils + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final boolean ColorUtils(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(transferenceUsingAgencyAndAccountActivity);
        if (i3 != 0) {
            int i4 = 78 / 0;
        }
        return zColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final ContactBankData FlutterError(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        ContactBankData contactBankDataIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            contactBankDataIsEnabledMessage = INSTANCE.IsEnabledMessage(transferenceUsingAgencyAndAccountActivity);
            int i3 = 37 / 0;
        } else {
            contactBankDataIsEnabledMessage = INSTANCE.IsEnabledMessage(transferenceUsingAgencyAndAccountActivity);
        }
        int i4 = ColorUtils + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return contactBankDataIsEnabledMessage;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderColorUtils = INSTANCE.ColorUtils(str);
        int i4 = ColorUtils + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iTransferenceUsingAgencyAndAccountBuilderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final String ColorUtils(Resources resources) {
        String strFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            strFlutterError = INSTANCE.FlutterError(resources);
            int i3 = 6 / 0;
        } else {
            strFlutterError = INSTANCE.FlutterError(resources);
        }
        int i4 = IsEnabledMessageCompanion + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strFlutterError;
    }

    static {
        int i = ColorUtilsCompanion + 7;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
