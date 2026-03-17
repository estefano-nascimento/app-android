package br.com.xpinc.financeui.bankcontacts.contacts.domain;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financecomponenents.patterns.IListMapper;
import br.com.xpinc.financeui.bankcontacts.contacts.data.IBankContactsRepository;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.UserBankContacts;
import br.com.xpinc.financeui.bankcontacts.service.model.BankAccountResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.BankContactResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.TransactionOptionsResponse;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/BankContactsInteractor;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/IBankContactsInteractor;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/data/IBankContactsRepository;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IListMapper;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactResponse;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "p1", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "p2", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/data/IBankContactsRepository;Lbr/com/xpinc/financecomponenents/patterns/IListMapper;Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/UserBankContacts;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "ColorUtilsCompanion", "(Ljava/util/List;)Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/UserBankContacts;", "IsEnabledMessage", "Lbr/com/xpinc/financeui/bankcontacts/contacts/data/IBankContactsRepository;", "Lbr/com/xpinc/financecomponenents/patterns/IListMapper;", "FlutterError", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactsInteractor implements IBankContactsInteractor {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final BankTransferContactsLobbyType ColorUtilsCompanion;
    private final IBankContactsRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IListMapper<BankContactResponse, BankContact> FlutterError;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i);
        int i9 = ~i;
        int i10 = i8 | (~(i9 | i6));
        int i11 = ~(i9 | i4);
        int i12 = i10 | i11;
        int i13 = ~i6;
        int i14 = i11 | (~(i13 | i4));
        int i15 = (~(i | i7 | i13)) | (~(i13 | i9 | i4));
        int i16 = i6 + i4 + i5 + ((-1369571145) * i2) + ((-720088171) * i3);
        int i17 = i16 * i16;
        int i18 = (((-954023988) * i6) - 252706816) + ((-260227018) * i4) + ((-346898485) * i12) + (i14 * 346898485) + (346898485 * i15) + ((-607125504) * i5) + (565182464 * i2) + (1611661312 * i3) + ((-409206784) * i17);
        int i19 = ((i6 * (-1931095572)) - 2087550970) + (i4 * (-1931094842)) + (i12 * (-365)) + (i14 * 365) + (i15 * 365) + (i5 * (-1931095207)) + (i2 * (-789048161)) + (i3 * 356376013) + (i17 * 423362560);
        return i18 + ((i19 * i19) * (-1901854720)) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public BankContactsInteractor(IBankContactsRepository iBankContactsRepository, IListMapper<BankContactResponse, BankContact> iListMapper, BankTransferContactsLobbyType bankTransferContactsLobbyType) {
        Intrinsics.checkNotNullParameter(iBankContactsRepository, "");
        Intrinsics.checkNotNullParameter(iListMapper, "");
        Intrinsics.checkNotNullParameter(bankTransferContactsLobbyType, "");
        this.IsEnabledMessage = iBankContactsRepository;
        this.FlutterError = iListMapper;
        this.ColorUtilsCompanion = bankTransferContactsLobbyType;
    }

    public static final /* synthetic */ UserBankContacts ColorUtils(BankContactsInteractor bankContactsInteractor, List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion((List<BankContact>) list);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UserBankContacts userBankContactsColorUtilsCompanion = ColorUtilsCompanion((List<BankContact>) list);
        int i3 = FlutterError + 21;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 16 / 0;
        }
        return userBankContactsColorUtilsCompanion;
    }

    private static final List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = ColorUtils + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final List ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = FlutterError + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final UserBankContacts Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        UserBankContacts userBankContacts = (UserBankContacts) function1.invoke(obj);
        int i4 = FlutterError + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return userBankContacts;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.contacts.domain.IBankContactsInteractor
    public final Single<UserBankContacts> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<List<BankContactResponse>> singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.domain.BankContactsInteractor$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                BankContactsInteractor bankContactsInteractor = this.IsEnabledMessage;
                List list = (List) obj;
                if (i4 == 0) {
                    return BankContactsInteractor.IsEnabledMessageCompanion(bankContactsInteractor, list);
                }
                BankContactsInteractor.IsEnabledMessageCompanion(bankContactsInteractor, list);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<R> map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.domain.BankContactsInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List list = (List) BankContactsInteractor.FlutterError(new Object[]{function1, obj}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 548413518, PdfViewerRepositoryImpl.FlutterError(), -548413517);
                int i5 = ColorUtilsCompanion + 125;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return list;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final BankContactsInteractor$getBankContacts$2 bankContactsInteractor$getBankContacts$2 = new BankContactsInteractor$getBankContacts$2(this.FlutterError);
        Single map2 = map.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.domain.BankContactsInteractor$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                List list;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    list = (List) BankContactsInteractor.FlutterError(new Object[]{bankContactsInteractor$getBankContacts$2, obj}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -697324836, PdfViewerRepositoryImpl.FlutterError(), 697324836);
                    int i4 = 42 / 0;
                } else {
                    list = (List) BankContactsInteractor.FlutterError(new Object[]{bankContactsInteractor$getBankContacts$2, obj}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -697324836, PdfViewerRepositoryImpl.FlutterError(), 697324836);
                }
                int i5 = IsEnabledMessage + 53;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 36 / 0;
                }
                return list;
            }
        });
        final BankContactsInteractor$getBankContacts$3 bankContactsInteractor$getBankContacts$3 = new BankContactsInteractor$getBankContacts$3(this);
        Single<UserBankContacts> map3 = map2.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.domain.BankContactsInteractor$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                UserBankContacts userBankContactsFlutterError = BankContactsInteractor.FlutterError(bankContactsInteractor$getBankContacts$3, obj);
                int i5 = ColorUtils + 107;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return userBankContactsFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map3, "");
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return map3;
        }
        throw null;
    }

    private static UserBankContacts ColorUtilsCompanion(List<BankContact> p0) {
        int i = 2 % 2;
        List<BankContact> list = p0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            BankContact bankContact = (BankContact) obj;
            if (!(!bankContact.getPixKeys().isEmpty())) {
                int i2 = FlutterError + 87;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    if (bankContact.getAccounts().isEmpty()) {
                    }
                } else if (true ^ bankContact.getAccounts().isEmpty()) {
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        int i3 = ColorUtils + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        for (Object obj2 : list) {
            if (((BankContact) obj2).getHasTypeError()) {
                arrayList3.add(obj2);
            }
        }
        return new UserBankContacts(arrayList2, arrayList3);
    }

    private static final List ColorUtilsCompanion(BankContactsInteractor bankContactsInteractor, List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankContactsInteractor, "");
            Intrinsics.checkNotNullParameter(list, "");
            int i3 = 72 / 0;
            if (!(bankContactsInteractor.ColorUtilsCompanion instanceof BankTransferContactsLobbyType.Pix)) {
                return list;
            }
        } else {
            Intrinsics.checkNotNullParameter(bankContactsInteractor, "");
            Intrinsics.checkNotNullParameter(list, "");
            if (!(bankContactsInteractor.ColorUtilsCompanion instanceof BankTransferContactsLobbyType.Pix)) {
                return list;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            BankContactResponse bankContactResponse = (BankContactResponse) obj;
            if (!(!bankContactResponse.getPixKeys().isEmpty())) {
                List<BankAccountResponse> accounts = bankContactResponse.getAccounts();
                if (!(accounts instanceof Collection) || !accounts.isEmpty()) {
                    Iterator<T> it = accounts.iterator();
                    int i4 = FlutterError + 81;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 5 / 5;
                    }
                    while (it.hasNext()) {
                        List<TransactionOptionsResponse> transactionOptions = ((BankAccountResponse) it.next()).getTransactionOptions();
                        Object obj2 = null;
                        if (transactionOptions instanceof Collection) {
                            int i6 = FlutterError + 69;
                            ColorUtils = i6 % 128;
                            if (i6 % 2 != 0) {
                                transactionOptions.isEmpty();
                                throw null;
                            }
                            if (transactionOptions.isEmpty()) {
                                continue;
                            }
                        }
                        Iterator<T> it2 = transactionOptions.iterator();
                        while (it2.hasNext()) {
                            int i7 = ColorUtils + 43;
                            FlutterError = i7 % 128;
                            if (i7 % 2 == 0) {
                                TransactionOptionsResponse transactionOptionsResponse = TransactionOptionsResponse.PIX;
                                obj2.hashCode();
                                throw null;
                            }
                            if (((TransactionOptionsResponse) it2.next()) == TransactionOptionsResponse.PIX) {
                            }
                        }
                    }
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(function1, obj);
            obj2.hashCode();
            throw null;
        }
        List listIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = ColorUtils + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return listIsEnabledMessage;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = FlutterError + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return listColorUtilsCompanion;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (List) FlutterError(new Object[]{function1, obj}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -697324836, PdfViewerRepositoryImpl.FlutterError(), 697324836);
    }

    public static /* synthetic */ UserBankContacts FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return Messages_gKt(function1, obj);
        }
        Messages_gKt(function1, obj);
        throw null;
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        return (List) FlutterError(new Object[]{function1, obj}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 548413518, PdfViewerRepositoryImpl.FlutterError(), -548413517);
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(BankContactsInteractor bankContactsInteractor, List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(bankContactsInteractor, list);
            throw null;
        }
        List listColorUtilsCompanion = ColorUtilsCompanion(bankContactsInteractor, list);
        int i3 = ColorUtils + 117;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 64 / 0;
        }
        return listColorUtilsCompanion;
    }
}
