package br.com.xpinc.mobile.facade;

import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\n\u0010\bJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u000b\u0010\bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0012\u0010\bJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\bJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0015\u0010\bJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0016\u0010\bJ\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0017\u0010\bJ\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0018\u0010\bJ\u0011\u0010\u0019\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0019\u0010\u000eJ\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u001a\u0010\bJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u001b\u0010\u0011J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u001c\u0010\u0011J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u001d\u0010\u0011J\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u001e\u0010\bJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u001f\u0010\u0011J\u0011\u0010 \u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b \u0010\u0011J\u0011\u0010!\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b!\u0010\u0011J\u0011\u0010\"\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\"\u0010\u0011J\u0011\u0010#\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b#\u0010\u0011J\u0011\u0010$\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b$\u0010\u0011J\u0011\u0010%\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b%\u0010\bJ\u0011\u0010&\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b&\u0010\u000eJ\u0011\u0010'\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b'\u0010\bJ\u0019\u0010)\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020\u0006H&¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b+\u0010\bJ\u0011\u0010,\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b,\u0010\u000eJ\u0011\u0010-\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b-\u0010\u000eJ\u0011\u0010.\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b.\u0010\bJ'\u00101\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0006H&¢\u0006\u0004\b1\u00102"}, d2 = {"Lbr/com/xpinc/mobile/facade/CustomerChannel;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "", "disableLocalAuth", "()V", "enableLocalAuth", "", "getAccount", "()Ljava/lang/String;", "getAdvisorCode", "getAgency", "getBranch", "", "getBrand", "()Ljava/lang/Integer;", "", "getByPass", "()Ljava/lang/Boolean;", "getCellPhone", "getCellPhoneDDD", "getChannelName", "getCompanyDocument", "getCompanyName", "getCpf", "getEmail", "getEntityType", "getFullName", "getHasAbs", "getHasOffshore", "getHasToken", "getInstallationId", "getIsDigitalAccountEnabled", "getIsLocalAuthEnabled", "getIsPJ", "getIsPrivate", "getIsRPPS", "getIsUnique", "getName", "getOfficeType", "getProfileType", "cpfAccount", "getSeed", "(Ljava/lang/String;)Ljava/lang/String;", "getSuitabilityDescription", "getSuitabilityType", "getType", "getUniqueId", SpaySdk.DEVICE_ID, "seed", "saveSeed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface CustomerChannel extends BaseChannel {
    void disableLocalAuth();

    void enableLocalAuth();

    String getAccount();

    String getAdvisorCode();

    String getAgency();

    String getBranch();

    Integer getBrand();

    Boolean getByPass();

    String getCellPhone();

    String getCellPhoneDDD();

    @Override // br.com.xpinc.mobile.facade.BaseChannel
    String getChannelName();

    String getCompanyDocument();

    String getCompanyName();

    String getCpf();

    String getEmail();

    Integer getEntityType();

    String getFullName();

    Boolean getHasAbs();

    Boolean getHasOffshore();

    Boolean getHasToken();

    String getInstallationId();

    Boolean getIsDigitalAccountEnabled();

    Boolean getIsLocalAuthEnabled();

    Boolean getIsPJ();

    Boolean getIsPrivate();

    Boolean getIsRPPS();

    Boolean getIsUnique();

    String getName();

    Integer getOfficeType();

    String getProfileType();

    String getSeed(String cpfAccount);

    String getSuitabilityDescription();

    Integer getSuitabilityType();

    Integer getType();

    String getUniqueId();

    boolean saveSeed(String cpfAccount, String deviceId, String seed);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int FlutterError;

        public static String getChannelName(CustomerChannel customerChannel) {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return "xpinc.flutter.facade/customer";
            }
            int i3 = 53 / 0;
            return "xpinc.flutter.facade/customer";
        }
    }
}
