package br.com.xpinc.mobile.commons.flutter.facade.customer;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.mobile.commons.session.customer.data.model.LoginProfileType;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import br.com.xpinc.mobile.facade.CustomerChannel;
import com.dynatrace.android.agent.Global;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0011\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u0011\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0013J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u0013J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u0013J\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u0013J\u0011\u0010 \u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b \u0010\nJ\u0011\u0010!\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b!\u0010\nJ\u0011\u0010\"\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\"\u0010\nJ\u0011\u0010#\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b#\u0010\nJ\u0011\u0010$\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b$\u0010\u0010J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010'J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010'J\u0011\u0010,\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b,\u0010\nJ\u0011\u0010-\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b-\u0010\u0010J\u0011\u0010.\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b.\u0010\u0010J\u0011\u0010/\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b/\u0010\u0013J\u0011\u00100\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b0\u0010\nJ'\u00103\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\b2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\b2\u0006\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u00106J'\u00107\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\b2\u0006\u00102\u001a\u00020\b2\u0006\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u00104J\u0011\u00108\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b8\u0010\nJ\u0011\u00109\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b9\u0010\u0013J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020:H\u0016¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/customer/CustomerChannelImpl;", "Lbr/com/xpinc/mobile/facade/CustomerChannel;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "customerCache", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "<init>", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "getAccount", "()Ljava/lang/String;", "getAdvisorCode", "getAgency", "getBranch", "", "getBrand", "()Ljava/lang/Integer;", "", "getByPass", "()Ljava/lang/Boolean;", "getCellPhone", "getCellPhoneDDD", "getCpf", "getEmail", "getEntityType", "getHasAbs", "getHasOffshore", "getHasToken", "getIsDigitalAccountEnabled", "getIsPrivate", "getIsUnique", "getIsRPPS", "getName", "getFullName", "getCompanyName", "getCompanyDocument", "getOfficeType", "cpfAccount", "getSeed", "(Ljava/lang/String;)Ljava/lang/String;", "cpf", "getSeedCpf", "account", "getSeedAccount", "getSuitabilityDescription", "getSuitabilityType", "getType", "getIsPJ", "getUniqueId", SpaySdk.DEVICE_ID, "seed", "saveSeed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "saveCpfSeed", "(Ljava/lang/String;Ljava/lang/String;)Z", "saveAccountSeed", "getProfileType", "getIsLocalAuthEnabled", "", "enableLocalAuth", "()V", "disableLocalAuth", "getInstallationId", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomerChannelImpl implements CustomerChannel {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final CustomerCache customerCache;
    private final IReporter reporter;

    @Inject
    public CustomerChannelImpl(CustomerCache customerCache, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.customerCache = customerCache;
        this.reporter = iReporter;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel, br.com.xpinc.mobile.facade.BaseChannel
    public final String getChannelName() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String channelName = CustomerChannel.DefaultImpls.getChannelName(this);
        int i4 = IsEnabledMessage + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return channelName;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getAccount() {
        String account;
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null) {
            int i2 = IsEnabledMessage + 43;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            account = customerColorUtils.getAccount();
        } else {
            account = null;
        }
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return account;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getAdvisorCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null) {
            return customerColorUtils.getAdvisorCode();
        }
        int i4 = IsEnabledMessage + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getAgency() {
        String agency;
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null) {
            int i2 = IsEnabledMessage + 61;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            agency = customerColorUtils.getAgency();
        } else {
            agency = null;
        }
        int i4 = FlutterError + 111;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return agency;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getBranch() {
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils == null) {
            int i2 = IsEnabledMessage + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        String branch = customerColorUtils.getBranch();
        int i4 = FlutterError + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return branch;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Integer getBrand() {
        Integer numValueOf;
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        Object obj = null;
        if (customerColorUtils != null) {
            numValueOf = Integer.valueOf(customerColorUtils.getBrand());
            int i2 = FlutterError + 37;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        } else {
            numValueOf = null;
        }
        int i4 = IsEnabledMessage + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return numValueOf;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Boolean getByPass() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils == null) {
            return null;
        }
        int i4 = FlutterError + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return Boolean.valueOf(customerColorUtils.getByPass());
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getCellPhone() {
        String cellPhone;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.customerCache.ColorUtils();
            throw null;
        }
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null) {
            int i3 = IsEnabledMessage + 9;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            cellPhone = customerColorUtils.getCellPhone();
        } else {
            cellPhone = null;
        }
        int i5 = IsEnabledMessage + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return cellPhone;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getCellPhoneDDD() {
        String cellPhoneDDD;
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null) {
            cellPhoneDDD = customerColorUtils.getCellPhoneDDD();
        } else {
            int i4 = IsEnabledMessage + 33;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            cellPhoneDDD = null;
        }
        int i6 = FlutterError + 39;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return cellPhoneDDD;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a A[PHI: r1
      0x005a: PHI (r1v15 br.com.xpinc.mobile.commons.session.customer.data.model.Customer) = 
      (r1v14 br.com.xpinc.mobile.commons.session.customer.data.model.Customer)
      (r1v22 br.com.xpinc.mobile.commons.session.customer.data.model.Customer)
     binds: [B:19:0x0058, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getCpf() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r5.customerCache
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            r2 = 0
            if (r1 == 0) goto L21
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer$CompanyUser r1 = r1.getCompanyUser()
            if (r1 == 0) goto L21
            java.lang.String r1 = r1.getCpf()
            if (r1 != 0) goto L69
        L21:
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r5.customerCache
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            if (r1 == 0) goto L37
            int r3 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage
            int r3 = r3 + 113
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError = r4
            int r3 = r3 % r0
            java.lang.String r1 = r1.getCpf()
            goto L38
        L37:
            r1 = r2
        L38:
            if (r1 != 0) goto L69
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError
            int r1 = r1 + 85
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L52
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r5.customerCache
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            r3 = 79
            int r3 = r3 / 0
            if (r1 == 0) goto L5f
            goto L5a
        L52:
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r5.customerCache
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            if (r1 == 0) goto L5f
        L5a:
            java.lang.String r1 = r1.getAccount()
            goto L69
        L5f:
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage
            int r1 = r1 + 73
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError = r3
            int r1 = r1 % r0
            r1 = r2
        L69:
            int r3 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError
            int r3 = r3 + 123
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L75
            return r1
        L75:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.getCpf():java.lang.String");
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getEmail() {
        String email;
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        Object obj = null;
        if (customerColorUtils != null) {
            int i2 = IsEnabledMessage + 81;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                customerColorUtils.getCompanyUser();
                obj.hashCode();
                throw null;
            }
            Customer.CompanyUser companyUser = customerColorUtils.getCompanyUser();
            if (companyUser != null && (email = companyUser.getEmail()) != null) {
                return email;
            }
        }
        Customer customerColorUtils2 = this.customerCache.ColorUtils();
        if (customerColorUtils2 != null) {
            return customerColorUtils2.getEmail();
        }
        int i3 = FlutterError + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Integer getEntityType() {
        Integer numValueOf;
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null) {
            numValueOf = Integer.valueOf(customerColorUtils.getEntityType());
            int i4 = IsEnabledMessage + 3;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            numValueOf = null;
        }
        int i6 = FlutterError + 117;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return numValueOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        r1 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage + 119;
        br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return java.lang.Boolean.valueOf(r1.getHasAbs());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r1 != null) goto L9;
     */
    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean getHasAbs() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1b
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r3.customerCache
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            r2 = 17
            int r2 = r2 / 0
            if (r1 == 0) goto L2c
            goto L23
        L1b:
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r3.customerCache
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            if (r1 == 0) goto L2c
        L23:
            boolean r0 = r1.getHasAbs()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L36
        L2c:
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError = r2
            int r1 = r1 % r0
            r0 = 0
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.getHasAbs():java.lang.Boolean");
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Boolean getHasOffshore() {
        Boolean boolValueOf;
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        Object obj = null;
        if (customerColorUtils != null) {
            int i2 = FlutterError + 61;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Boolean.valueOf(customerColorUtils.getHasOffshore());
                throw null;
            }
            boolValueOf = Boolean.valueOf(customerColorUtils.getHasOffshore());
        } else {
            boolValueOf = null;
        }
        int i3 = FlutterError + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return boolValueOf;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Boolean getHasToken() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.customerCache.ColorUtils();
            throw null;
        }
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils == null) {
            return null;
        }
        int i3 = IsEnabledMessage + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean hasToken = customerColorUtils.getHasToken();
        if (i4 == 0) {
            return Boolean.valueOf(hasToken);
        }
        Boolean boolValueOf = Boolean.valueOf(hasToken);
        int i5 = 55 / 0;
        return boolValueOf;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Boolean getIsDigitalAccountEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = Boolean.TRUE;
        int i4 = IsEnabledMessage + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Boolean getIsPrivate() {
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        Boolean boolIsPrivate = null;
        if (customerColorUtils != null) {
            int i2 = IsEnabledMessage + 37;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                customerColorUtils.isPrivate();
                boolIsPrivate.hashCode();
                throw null;
            }
            boolIsPrivate = customerColorUtils.isPrivate();
        }
        int i3 = IsEnabledMessage + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return boolIsPrivate;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Boolean getIsUnique() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.customerCache.ColorUtils();
            throw null;
        }
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils == null) {
            return null;
        }
        int i3 = IsEnabledMessage + 73;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return customerColorUtils.isUnique();
        }
        int i4 = 0 / 0;
        return customerColorUtils.isUnique();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        r1 = r1.isRPPS();
        r2 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError + 37;
        br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean getIsRPPS() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1b
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r4.customerCache
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            r2 = 96
            int r2 = r2 / 0
            if (r1 == 0) goto L31
            goto L23
        L1b:
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r4.customerCache
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            if (r1 == 0) goto L31
        L23:
            java.lang.Boolean r1 = r1.isRPPS()
            int r2 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError
            int r2 = r2 + 37
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage = r3
            int r2 = r2 % r0
            goto L32
        L31:
            r1 = 0
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.getIsRPPS():java.lang.Boolean");
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        String name = customerColorUtils != null ? customerColorUtils.getName() : null;
        int i4 = IsEnabledMessage + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return name;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getFullName() {
        String fullName;
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null) {
            int i2 = FlutterError + 61;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                customerColorUtils.getCompanyUser();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Customer.CompanyUser companyUser = customerColorUtils.getCompanyUser();
            if (companyUser != null && (fullName = companyUser.getFullName()) != null) {
                return fullName;
            }
        }
        String strIsEnabledMessageCompanion = this.customerCache.IsEnabledMessageCompanion();
        int i3 = FlutterError + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getCompanyName() {
        Customer.CompanyUser companyUser;
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null) {
            companyUser = customerColorUtils.getCompanyUser();
            int i4 = IsEnabledMessage + 11;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = FlutterError + 39;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            companyUser = null;
        }
        if (companyUser != null) {
            return this.customerCache.IsEnabledMessageCompanion();
        }
        return null;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getCompanyDocument() {
        Customer.CompanyUser companyUser;
        Customer customerColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils2 = this.customerCache.ColorUtils();
        if (customerColorUtils2 != null) {
            companyUser = customerColorUtils2.getCompanyUser();
            int i4 = IsEnabledMessage + 59;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 2;
            }
        } else {
            companyUser = null;
        }
        if (companyUser == null || (customerColorUtils = this.customerCache.ColorUtils()) == null) {
            return null;
        }
        return customerColorUtils.getCpf();
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Integer getOfficeType() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.customerCache.ColorUtils();
            throw null;
        }
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null) {
            return Integer.valueOf(customerColorUtils.getOfficeType());
        }
        int i3 = IsEnabledMessage + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getSeed(String cpfAccount) {
        String seedAccount;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cpfAccount, "");
        if (cpfAccount.length() == 11) {
            int i4 = IsEnabledMessage + 19;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                seedAccount = getSeedCpf(cpfAccount);
                int i5 = 62 / 0;
            } else {
                seedAccount = getSeedCpf(cpfAccount);
            }
        } else {
            seedAccount = getSeedAccount(cpfAccount);
        }
        int i6 = FlutterError + 15;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return seedAccount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getSuitabilityDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strToggleMessage = this.customerCache.ToggleMessage();
        int i4 = IsEnabledMessage + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strToggleMessage;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Integer getSuitabilityType() {
        Integer numValueOf;
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityTypeIsEnabledMessage = this.customerCache.IsEnabledMessage();
        if (suitabilityTypeIsEnabledMessage != null) {
            int i4 = FlutterError + 57;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            numValueOf = Integer.valueOf(suitabilityTypeIsEnabledMessage.getType());
        } else {
            numValueOf = null;
        }
        int i6 = FlutterError + 5;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return numValueOf;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Integer getType() {
        Integer numValueOf;
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null) {
            int i2 = IsEnabledMessage + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            numValueOf = Integer.valueOf(customerColorUtils.getType());
        } else {
            int i4 = FlutterError + 91;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            numValueOf = null;
        }
        int i6 = IsEnabledMessage + 75;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return numValueOf;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Boolean getIsPJ() {
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        Boolean boolValueOf = null;
        if (customerColorUtils != null) {
            int i2 = FlutterError + 15;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Boolean.valueOf(customerColorUtils.isPJ());
                boolValueOf.hashCode();
                throw null;
            }
            boolValueOf = Boolean.valueOf(customerColorUtils.isPJ());
        }
        int i3 = FlutterError + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return boolValueOf;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getUniqueId() {
        String hashIdentifier;
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        Object obj = null;
        if (customerColorUtils != null) {
            int i4 = IsEnabledMessage + 43;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                customerColorUtils.getCompanyUser();
                obj.hashCode();
                throw null;
            }
            Customer.CompanyUser companyUser = customerColorUtils.getCompanyUser();
            if (companyUser != null && (hashIdentifier = companyUser.getHashIdentifier()) != null) {
                return hashIdentifier;
            }
        }
        Customer customerColorUtils2 = this.customerCache.ColorUtils();
        if (customerColorUtils2 != null) {
            return customerColorUtils2.getUniqueId();
        }
        int i5 = FlutterError + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean saveSeed(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            int r1 = r4.length()
            r2 = 124(0x7c, float:1.74E-43)
            if (r1 != r2) goto L38
            goto L33
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            int r1 = r4.length()
            r2 = 11
            if (r1 != r2) goto L38
        L33:
            boolean r4 = r3.saveCpfSeed(r4, r6)
            goto L3c
        L38:
            boolean r4 = r3.saveAccountSeed(r4, r6, r5)
        L3c:
            int r5 = br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.FlutterError
            int r5 = r5 + 89
            int r6 = r5 % 128
            br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.IsEnabledMessage = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L4b
            r5 = 54
            int r5 = r5 / 0
        L4b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.facade.customer.CustomerChannelImpl.saveSeed(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getProfileType() {
        LoginProfileType loginProfileType;
        String strName;
        String strReplace$default;
        Customer.CompanyUser companyUser;
        int i = 2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils != null && (companyUser = customerColorUtils.getCompanyUser()) != null) {
            int i2 = IsEnabledMessage + 5;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                String profileName = companyUser.getProfileName();
                int i3 = 34 / 0;
                if (profileName != null) {
                    return profileName;
                }
            } else {
                String profileName2 = companyUser.getProfileName();
                if (profileName2 != null) {
                    return profileName2;
                }
            }
        }
        Customer customerColorUtils2 = this.customerCache.ColorUtils();
        if (customerColorUtils2 == null || (loginProfileType = customerColorUtils2.getLoginProfileType()) == null || (strName = loginProfileType.name()) == null || (strReplace$default = StringsKt.replace$default(strName, Global.UNDERSCORE, "", false, 4, (Object) null)) == null) {
            return null;
        }
        String lowerCase = strReplace$default.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        int i4 = IsEnabledMessage + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return lowerCase;
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final Boolean getIsLocalAuthEnabled() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils = this.customerCache.ColorUtils();
        if (customerColorUtils == null) {
            return null;
        }
        int i4 = IsEnabledMessage + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return customerColorUtils.getHasBiometry();
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final String getInstallationId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 3 / 0;
        }
        int i5 = i2 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return "";
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final void enableLocalAuth() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.facade.CustomerChannel
    public final void disableLocalAuth() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
    }

    private final boolean saveCpfSeed(String cpf, String seed) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final boolean saveAccountSeed(String account, String seed, String deviceId) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    private final String getSeedCpf(String cpf) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return "";
    }

    private final String getSeedAccount(String account) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = i2 + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return "";
    }
}
