package br.com.xpinc.financecomponenents.biometric.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/model/AntiFraudEventSource;", "", "", "eventName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "DigitalAccountActivation", "Pix", "TransferenceUsingAgencyAndAccount", "PaymentBillet"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntiFraudEventSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AntiFraudEventSource[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String eventName;
    public static final AntiFraudEventSource DigitalAccountActivation = new AntiFraudEventSource("DigitalAccountActivation", 0, "ativacao_conta_digital");
    public static final AntiFraudEventSource Pix = new AntiFraudEventSource("Pix", 1, "pix");
    public static final AntiFraudEventSource TransferenceUsingAgencyAndAccount = new AntiFraudEventSource("TransferenceUsingAgencyAndAccount", 2, "ted_terceiro");
    public static final AntiFraudEventSource PaymentBillet = new AntiFraudEventSource("PaymentBillet", 3, "pagamento_boleto");

    private AntiFraudEventSource(String str, int i, String str2) {
        this.eventName = str2;
    }

    static {
        AntiFraudEventSource[] antiFraudEventSourceArr$values = $values();
        $VALUES = antiFraudEventSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(antiFraudEventSourceArr$values);
        int i = IsEnabledMessageCompanion + 57;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static AntiFraudEventSource valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return (AntiFraudEventSource) Enum.valueOf(AntiFraudEventSource.class, str);
        }
        int i3 = 11 / 0;
        return (AntiFraudEventSource) Enum.valueOf(AntiFraudEventSource.class, str);
    }

    public static AntiFraudEventSource[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (AntiFraudEventSource[]) $VALUES.clone();
        }
        throw null;
    }

    public final String getEventName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.eventName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<AntiFraudEventSource> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<AntiFraudEventSource> enumEntries = $ENTRIES;
        int i5 = i3 + 95;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ AntiFraudEventSource[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AntiFraudEventSource[] antiFraudEventSourceArr = {DigitalAccountActivation, Pix, TransferenceUsingAgencyAndAccount, PaymentBillet};
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return antiFraudEventSourceArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
