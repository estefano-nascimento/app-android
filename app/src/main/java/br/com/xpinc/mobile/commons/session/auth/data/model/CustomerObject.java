package br.com.xpinc.mobile.commons.session.auth.data.model;

import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "We should stop using this store customer data and only use CustomerCache")
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/auth/data/model/CustomerObject;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "instance", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "getInstance", "()Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "setInstance", "(Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomerObject {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    public static final CustomerObject INSTANCE = new CustomerObject();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private static Customer instance;

    private CustomerObject() {
    }

    public final void setInstance(Customer customer) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        instance = customer;
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final Customer getInstance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Customer customer = instance;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return customer;
    }

    static {
        int i = FlutterError + 69;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
