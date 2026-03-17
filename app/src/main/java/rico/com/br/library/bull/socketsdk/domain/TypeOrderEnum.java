package rico.com.br.library.bull.socketsdk.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TypeOrderEnum {
    public static final TypeOrderEnum ColorUtils;
    private static final /* synthetic */ EnumEntries FlutterError;
    public static final TypeOrderEnum IsEnabledMessage;
    public static final TypeOrderEnum IsEnabledMessageCompanion;
    private static final /* synthetic */ TypeOrderEnum[] WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final String IsEnabledMessage;

    private TypeOrderEnum(String str, int i, String str2) {
        this.IsEnabledMessage = str2;
    }

    static {
        TypeOrderEnum typeOrderEnum = new TypeOrderEnum("TURBO", 0, "TRB");
        IsEnabledMessage = typeOrderEnum;
        TypeOrderEnum typeOrderEnum2 = new TypeOrderEnum("SIMPLES", 1, "BLT");
        ColorUtils = typeOrderEnum2;
        TypeOrderEnum typeOrderEnum3 = new TypeOrderEnum("HISTORY", 2, "HIS");
        IsEnabledMessageCompanion = typeOrderEnum3;
        TypeOrderEnum[] typeOrderEnumArr = {typeOrderEnum, typeOrderEnum2, typeOrderEnum3};
        WakelockPlusApi = typeOrderEnumArr;
        FlutterError = EnumEntriesKt.enumEntries(typeOrderEnumArr);
    }

    public static TypeOrderEnum valueOf(String str) {
        return (TypeOrderEnum) Enum.valueOf(TypeOrderEnum.class, str);
    }

    public static TypeOrderEnum[] values() {
        return (TypeOrderEnum[]) WakelockPlusApi.clone();
    }
}
